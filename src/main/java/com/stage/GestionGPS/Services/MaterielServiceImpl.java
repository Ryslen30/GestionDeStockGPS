package com.stage.GestionGPS.Services;

import com.stage.GestionGPS.Entities.EtatMateriel;
import com.stage.GestionGPS.Entities.MaterielGPS;
import com.stage.GestionGPS.Entities.TypeMateriel;
import com.stage.GestionGPS.Repositories.MaterielGPSRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MaterielServiceImpl implements IMaterielService{

    @Autowired
    MaterielGPSRepository materielGPSRepository;


    @Override
    public boolean createMateriel(MaterielGPS materielGPS) {
        if(materielGPS==null){
            return false;
        }
        materielGPSRepository.save(materielGPS);
        return true;
    }

    @Override
    public boolean deleteMateriel(String NumSerie) {
        if(materielGPSRepository.findByNumSerie(NumSerie)==null){
            return false;
        }
        Optional<MaterielGPS> materielGps = materielGPSRepository.findByNumSerie(NumSerie);
        materielGPSRepository.deleteById(NumSerie);
        return true;
    }
    @Override
    public boolean ChangeEtatMateriel(int etatMateriel, String NumSerie) {
        System.out.println("Received etatMateriel: " + etatMateriel);
        System.out.println("Received NumSerie: " + NumSerie);

        Optional<MaterielGPS> existingMateriel = materielGPSRepository.findById(NumSerie);

        if (existingMateriel.isPresent()) {
            MaterielGPS materiel = existingMateriel.get();
            System.out.println("Before update: " + materiel.getEtatMateriel());
            materiel.setEtatMateriel(etatMateriel);
            materielGPSRepository.save(materiel);
            System.out.println("After update: " + materiel.getEtatMateriel());
            return true;
        }

        return false;
    }





    @Override
    public List<MaterielGPS> findAllMateriel() {
        return materielGPSRepository.findAll();
    }



    @Override
    public List<MaterielGPS> findMaterielByEtatMateriel(int etatMateriel) {
        return materielGPSRepository.findByEtatMateriel(etatMateriel);
    }

    @Override
    public Optional<MaterielGPS> findMaterielByNumSerie(String NumSerie) {
        return materielGPSRepository.findByNumSerie(NumSerie);
    }

    @Override
    public List<MaterielGPS> findMaerielByDirectionActuelle(String directionActuelle) {
        return materielGPSRepository.findMaterielByDirectionActuelle(directionActuelle);
    }

    @Override
    public List<MaterielGPS> findMaterielByType(int type) {
        return materielGPSRepository.findByType(type);
    }


}
