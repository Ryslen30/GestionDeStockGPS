package com.stage.GestionGPS.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Date;

@Entity
public class Affectation {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String Id;
    private String Direction;
    private Date DateAffectation;
    private Date DateRetour;
    private Status Status;
}
