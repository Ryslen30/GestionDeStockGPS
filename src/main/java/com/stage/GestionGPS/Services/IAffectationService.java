package com.stage.GestionGPS.Services;

import com.stage.GestionGPS.Entities.Affectation;
import com.stage.GestionGPS.Entities.Direction;
import com.stage.GestionGPS.Entities.MaterielGPS;

import java.util.List;

public interface IAffectationService {

    public Affectation saveAffectation(Affectation affectation , MaterielGPS materielGPS, Direction direction) ;
    public List<Affectation> getAllAffectations();
//    public Affectation changeStatus(Affectation affectation);
}
