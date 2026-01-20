package com.stage.GestionGPS.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class MaterielGPS {
    @Id
    private String NumSerie;

    private EtatMateriel EtatMateriel;

    private String DirectionActuelle;

    private TypeMateriel Type;

    public MaterielGPS(String numSerie, EtatMateriel etatMateriel, String directionActuelle, TypeMateriel type) {
        NumSerie = numSerie;
        EtatMateriel = etatMateriel;
        DirectionActuelle = directionActuelle;
        Type = type;
    }

    public MaterielGPS() {
    }
    public String getNumSerie() {
        return NumSerie;
    }
    public void setNumSerie(String numSerie) {
        NumSerie = numSerie;
    }
    public EtatMateriel getEtatMateriel() {
        return EtatMateriel;
    }
    public void setEtatMateriel(EtatMateriel etatMateriel) {
        EtatMateriel = etatMateriel;
    }
    public String getDirectionActuelle() {
        return DirectionActuelle;
    }
    public void setDirectionActuelle(String directionActuelle) {
        DirectionActuelle = directionActuelle;
    }
    public TypeMateriel getType() {
        return Type;
    }
    public void setType(TypeMateriel type) {
        Type = type;
    }

}
