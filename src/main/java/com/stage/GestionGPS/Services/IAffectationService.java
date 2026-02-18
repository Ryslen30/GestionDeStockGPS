package com.stage.GestionGPS.Services;

import com.stage.GestionGPS.Entities.Affectation;
import com.stage.GestionGPS.Entities.Direction;
import com.stage.GestionGPS.Entities.MaterielGPS;
import com.stage.GestionGPS.Entities.Status;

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

}
