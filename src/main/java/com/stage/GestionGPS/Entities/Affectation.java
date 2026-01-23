package com.stage.GestionGPS.Entities;

import jakarta.persistence.*;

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

    @ManyToOne
    @JoinColumn(name = "responsable_id" , nullable = false)
    private Responsable responsable;

    @ManyToOne
    @JoinColumn(name = "materiel_id" , nullable = false)
    private MaterielGPS materiel;

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public String getDirection() {
        return Direction;
    }

    public void setDirection(String direction) {
        Direction = direction;
    }

    public Date getDateAffectation() {
        return DateAffectation;
    }

    public void setDateAffectation(Date dateAffectation) {
        DateAffectation = dateAffectation;
    }

    public Date getDateRetour() {
        return DateRetour;
    }

    public void setDateRetour(Date dateRetour) {
        DateRetour = dateRetour;
    }

    public Status getStatus() {
        return Status;
    }

    public void setStatus(Status status) {
        Status = status;
    }

    @Override
    public String toString() {
        return "Affectation{" +
                "Id='" + Id + '\'' +
                ", Direction='" + Direction + '\'' +
                ", DateAffectation=" + DateAffectation +
                ", DateRetour=" + DateRetour +
                ", Status=" + Status +
                '}';
    }
}
