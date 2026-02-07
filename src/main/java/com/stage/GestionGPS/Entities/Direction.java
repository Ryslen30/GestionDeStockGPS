package com.stage.GestionGPS.Entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Direction {

    @Id
    private String code;

    @Column(nullable = false)
    private String libelle;

    @OneToMany(mappedBy = "directionActuelle", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MaterielGPS> materiels = new ArrayList<>();


    public Direction( String code, String libelle) {
        this.code = code;
        this.libelle = libelle;
    }

    public Direction() {
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    @Override
    public String toString() {
        return "Direction{" +
                "code='" + code + '\'' +
                ", libelle='" + libelle + '\'' +
                ", materiels=" + materiels +
                '}';
    }

    public void addMateriel(MaterielGPS materiel) {
        if (!materiels.contains(materiel)) {
            materiels.add(materiel);
            materiel.setDirection(this);
        }
    }

    public void removeMateriel(MaterielGPS materiel) {
        materiels.remove(materiel);
        materiel.setDirection(null);
    }
}
