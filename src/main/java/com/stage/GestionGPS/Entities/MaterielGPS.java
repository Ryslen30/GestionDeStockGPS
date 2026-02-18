package com.stage.GestionGPS.Entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class MaterielGPS {
    @Id
    private String numSerie;

    private int etatMateriel;



    private int type;

    @OneToMany(
    mappedBy = "materiel",
    cascade = CascadeType.ALL,
    orphanRemoval = true)
    @JsonIgnore
    private List<Affectation> affectationList = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "direction_id")
    private Direction directionActuelle;

    public MaterielGPS() {
    }

    public MaterielGPS(String numSerie, int etatMateriel, Direction directionActuelle, int type, List<Affectation> affectationList) {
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

    public int getEtatMateriel() {
        return etatMateriel;
    }

    public void setEtatMateriel(int etatMateriel) {
        // Validate that the code exists in EtatMateriel enum
        EtatMateriel.fromCode(etatMateriel); // Throws exception if invalid
        this.etatMateriel = etatMateriel;
    }

    public Direction getDirectionActuelle() {
        return directionActuelle;
    }

    public void setDirectionActuelle(Direction directionActuelle) {
        this.directionActuelle = directionActuelle;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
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

    public Direction getDirection() {
        return directionActuelle;
    }

    public void setDirection(Direction direction) {
        this.directionActuelle = direction;
    }
}
