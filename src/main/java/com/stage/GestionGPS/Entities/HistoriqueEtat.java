package com.stage.GestionGPS.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class HistoriqueEtat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numSerie;
    private int ancienEtat;
    private int nouvelEtat;
    private LocalDateTime dateChangement;
    private String directionCode;

    public void setNumSerie(String numSerie) {
        this.numSerie = numSerie;
    }

    public void setAncienEtat(int etatMateriel) {
        this.ancienEtat = etatMateriel;
    }

    public void setNouvelEtat(int newEtat) {
        this.nouvelEtat = newEtat;
    }

    public void setDateChangement(LocalDateTime now) {
        this.dateChangement = now;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDateChangement() {
        return dateChangement;
    }

    public String getNumSerie() {
        return numSerie;
    }

    public int getAncienEtat() {
        return ancienEtat;
    }

    public int getNouvelEtat() {
        return nouvelEtat;
    }

    public String getDirectionCode() {
        return directionCode;
    }

    public void setDirectionCode(String directionCode) {
        this.directionCode = directionCode;
    }
}