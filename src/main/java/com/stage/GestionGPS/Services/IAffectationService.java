package com.stage.GestionGPS.Services;

import com.stage.GestionGPS.Entities.*;

import java.util.Date;
import java.util.List;

public interface IAffectationService {

    public Affectation saveAffectation(Affectation affectation , MaterielGPS materielGPS, Direction direction) ;
    public List<Affectation> getAllAffectations();
//    public Affectation changeStatus(Affectation affectation);
    public List<Affectation> getAffectationByDirection(String code);
    public List<Affectation> search(String materielNumSerie,
                             String directionCode,
                             String responsableCode,
                             Date dateFrom,
                             Date dateTo,
                             Status status);
    // mark affectation "terminé"
    public boolean TerminateAffectation(String AffectationId, int etatMateriel);


}
