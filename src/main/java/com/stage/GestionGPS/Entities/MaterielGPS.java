package com.stage.GestionGPS.Entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity
public class MaterielGPS {
    @Id
    private String numSerie;

    private EtatMateriel etatMateriel;

    private String directionActuelle;

    private TypeMateriel type;

    @OneToMany(
    mappedBy = "materiel",
    cascade = CascadeType.ALL,
    orphanRemoval = true)
    @JsonManagedReference
    private List<Affectation> affectationList = new ArrayList<>();

    public MaterielGPS() {
    }

    public MaterielGPS(String numSerie, EtatMateriel etatMateriel, String directionActuelle, TypeMateriel type, List<Affectation> affectationList) {
        this.numSerie = numSerie;
        this.etatMateriel = etatMateriel;
        this.directionActuelle = directionActuelle;
        this.type = type;
        this.affectationList = affectationList;
    }

    public String getNumSerie() {
        return numSerie;
    }

    public void setNumSerie(String numSerie) {
        this.numSerie = numSerie;
    }

    public EtatMateriel getEtatMateriel() {
        return etatMateriel;
    }

    public void setEtatMateriel(EtatMateriel etatMateriel) {
        this.etatMateriel = etatMateriel;
    }

    public String getDirectionActuelle() {
        return directionActuelle;
    }

    public void setDirectionActuelle(String directionActuelle) {
        this.directionActuelle = directionActuelle;
    }

    public TypeMateriel getType() {
        return type;
    }

    public void setType(TypeMateriel type) {
        this.type = type;
    }

    public List<Affectation> getAffectationList() {
        return affectationList;
    }

    public void setAffectationList(List<Affectation> affectationList) {
        this.affectationList = affectationList;
    }

    @Override
    public String toString() {
        return "MaterielGPS{" +
                "numSerie='" + numSerie + '\'' +
                ", etatMateriel=" + etatMateriel +
                ", directionActuelle='" + directionActuelle + '\'' +
                ", type=" + type +
                ", affectationList=" + affectationList +
                '}';
    }
    public void addAffectation(Affectation affectation) {
        if (affectationList == null) {
            affectationList = new ArrayList<>();
        }
        affectationList.add(affectation);
        affectation.setMateriel(this);  // keeps the bidirectional link consistent
    }
}
