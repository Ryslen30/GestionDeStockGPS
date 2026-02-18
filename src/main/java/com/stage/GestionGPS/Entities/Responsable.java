package com.stage.GestionGPS.Entities;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Responsable {

    @Id
    private String codeBureau;

    @Column(nullable = false)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    @OneToMany(
            mappedBy = "responsable"
    )
    @JsonIgnore
    private List<Affectation> affectationList = new ArrayList<>();


    public Responsable() {
    }

    public Responsable(String codeBureau, String password, List<Affectation> affectationList) {
        this.codeBureau = codeBureau;
        this.password = password;
        this.affectationList = affectationList;
    }

    public String getCodeBureau() {
        return codeBureau;
    }

    public void setCodeBureau(String codeBureau) {
        this.codeBureau = codeBureau;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Affectation> getAffectationList() {
        return affectationList;
    }

    public void setAffectationList(List<Affectation> affectationList) {
        this.affectationList = affectationList;
    }

    @Override
    public String toString() {
        return "Responsable{" +
                "codeBureau='" + codeBureau + '\'' +
                ", password='" + password + '\'' +
                ", affectationList=" + affectationList +
                '}';
    }
    public void addAffectation(Affectation affectation) {
        if (affectationList == null) {
            affectationList = new ArrayList<>();
        }
        affectationList.add(affectation);
        affectation.setResponsable(this);  // keeps bidirectional link consistent
    }
}
