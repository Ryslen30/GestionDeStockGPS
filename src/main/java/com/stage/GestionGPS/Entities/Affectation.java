package com.stage.GestionGPS.Entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.Date;

@Entity
public class Affectation {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String Id;


    @ManyToOne
    @JoinColumn(name = "direction_code")
    private Direction Direction;

    private Date DateAffectation;
    private Date DateRetour;
    private Status Status;

    @ManyToOne
    @JoinColumn(name = "responsable_id" , nullable = false)
    @JsonIgnore
    private Responsable responsable;

    @ManyToOne
    @JoinColumn(name = "materiel_id" , nullable = false)
    @JsonIgnore
    private MaterielGPS materiel;




    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public Direction getDirection() {
        return Direction;
    }

    public void setDirection(Direction direction) {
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

    public Responsable getResponsable() {
        return responsable;
    }

    public void setResponsable(Responsable responsable) {
        this.responsable = responsable;
    }

    public MaterielGPS getMateriel() {
        return materiel;
    }

    public void setMateriel(MaterielGPS materiel) {
        this.materiel = materiel;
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
