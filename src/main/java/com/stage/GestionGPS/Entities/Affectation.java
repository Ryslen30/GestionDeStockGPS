package com.stage.GestionGPS.Entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.Date;

@Entity
public class Affectation {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;


    @ManyToOne
    @JoinColumn(name = "direction_code")
    private Direction direction;

    private Date dateAffectation;
    private Date dateRetour;
    private Status status;

    @ManyToOne
    @JoinColumn(name = "responsable_id" , nullable = false)
    @JsonIgnoreProperties({"affectationList"})
    private Responsable responsable;

    @ManyToOne
    @JoinColumn(name = "materiel_id" , nullable = false)
    @JsonIgnoreProperties({"affectationList"})
    private MaterielGPS materiel;




    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public Date getDateAffectation() {
        return dateAffectation;
    }

    public void setDateAffectation(Date dateAffectation) {
        this.dateAffectation = dateAffectation;
    }

    public Date getDateRetour() {
        return dateRetour;
    }

    public void setDateRetour(Date dateRetour) {
        this.dateRetour = dateRetour;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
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
                "Id='" + id + '\'' +
                ", Direction='" + direction + '\'' +
                ", DateAffectation=" + dateAffectation +
                ", DateRetour=" + dateRetour +
                ", Status=" + status +
                '}';
    }
}
