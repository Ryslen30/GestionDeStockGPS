package com.stage.GestionGPS.Services;

import com.stage.GestionGPS.Entities.EtatMateriel;
import com.stage.GestionGPS.Entities.MaterielGPS;
import com.stage.GestionGPS.Entities.TypeMateriel;

import java.util.List;
import java.util.Optional;

public interface IMaterielService {
    public boolean createMateriel(MaterielGPS materielGPS);
    public boolean deleteMateriel(String NumSerie);
    public boolean ChangeEtatMateriel(int etatMateriel , String NumSerie);
    public List<MaterielGPS> findAllMateriel();
    public List<MaterielGPS> findMaterielByEtatMateriel(int etatMateriel);
    public Optional<MaterielGPS> findMaterielByNumSerie(String NumSerie);
    public List<MaterielGPS> findMaerielByDirectionActuelle(String directionActuelle);
    public List<MaterielGPS> findMaterielByType(int type);


}
