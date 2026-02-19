package com.stage.GestionGPS.Services;

import com.stage.GestionGPS.Entities.*;
import com.stage.GestionGPS.Repositories.AffectationRepository;
import com.stage.GestionGPS.Repositories.MaterielGPSRepository;
import com.stage.GestionGPS.Repositories.ResponsableRepository;
import com.stage.GestionGPS.Repositories.historiqueEtatRepository;
import com.stage.GestionGPS.Specifications.AffectationSpecifications;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Service
public class AffectationServiceImpl implements IAffectationService{

    @Autowired
    private AffectationRepository affectationRepository;
    @Autowired
    private MaterielGPSRepository materielGPSRepository;
    @Autowired
    private ResponsableRepository responsableRepository;
    @Autowired
    private historiqueEtatRepository historiqueEtatRepository;


    @Override
    @Transactional
    public Affectation saveAffectation(Affectation affectation, MaterielGPS materielGPS, Direction direction) {

        if (materielGPS.getEtatMateriel() != EtatMateriel.EN_STOCK.getCode() && materielGPS.getEtatMateriel() != EtatMateriel.HORS_SERVICE.getCode() ) {
            throw new RuntimeException("Ce matériel n'est pas disponible");
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String codeBureau = authentication.getName();

        Responsable responsable = responsableRepository.findById(codeBureau)
                .orElseThrow(() -> new RuntimeException("Responsable not found"));

        // Set affectation properties
        affectation.setDateAffectation(new Date());
        affectation.setStatus(Status.Active);
        affectation.setDirection(direction);  // Set the direction

        // Update materiel state and direction
        materielGPS.setEtatMateriel(EtatMateriel.AFFECTEE.getCode());
        materielGPS.setDirection(direction);  // Set direction on materiel

        // 🔥 SINGLE SOURCE OF TRUTH - bidirectional relationships
        materielGPS.addAffectation(affectation);
        responsable.addAffectation(affectation);
        direction.addMateriel(materielGPS);  // Add materiel to direction

        // 🔥 SAVE ONLY PARENT (cascade persists affectation)
        materielGPSRepository.save(materielGPS);
        HistoriqueEtat historique = new HistoriqueEtat();
        historique.setNumSerie(materielGPS.getNumSerie());
        historique.setAncienEtat(materielGPS.getEtatMateriel());
        historique.setNouvelEtat(EtatMateriel.AFFECTEE.getCode());
        historique.setDirectionCode(direction.getCode());
        historique.setDateChangement(LocalDateTime.now());
        historiqueEtatRepository.save(historique);

        return affectation;
    }


    @Override
    public List<Affectation> getAllAffectations() {
        return affectationRepository.findAll();
    }

    @Override
    public List<Affectation> getAffectationByDirection(String code) {
        return affectationRepository.findByDirection_Code(code);
    }

    @Override
    public List<Affectation> search(
            String materielNumSerie,
            String directionCode,
            String responsableCode,
            Date dateFrom,
            Date dateTo,
            Status status) {

        Specification<Affectation> spec = AffectationSpecifications.filter(
                materielNumSerie,directionCode, responsableCode, dateFrom, dateTo, status
        );

        return affectationRepository.findAll(spec);
    }

    @Override
    public boolean TerminateAffectation(String affectationId, int etatMateriel) {
        // Find the Affectation by its ID
        Affectation affectation = affectationRepository.findById(affectationId)
                .orElseThrow(() -> new RuntimeException("Affectation not found"));

        // Update status to TERMINÉE
        MaterielGPS materiel =affectation.getMateriel();
        HistoriqueEtat historique = new HistoriqueEtat();
        historique.setNumSerie(materiel.getNumSerie());
        historique.setAncienEtat(materiel.getEtatMateriel());
        historique.setNouvelEtat(etatMateriel);
        historique.setDateChangement(LocalDateTime.now());
        historiqueEtatRepository.save(historique);

        affectation.setStatus(Status.Terminée);
        affectation.setDateRetour(new Date());


        affectation.getMateriel().setEtatMateriel(etatMateriel);

        affectation.getMateriel().setDirectionActuelle(null);
        materielGPSRepository.save(materiel);


        // Save the updated affectation
        affectationRepository.save(affectation);

        return true;
    }


}
