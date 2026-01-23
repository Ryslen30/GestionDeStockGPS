package com.stage.GestionGPS.Entities;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class Responsable {

    @Id
    private String CodeBureau;

    private String Password;

    @OneToMany
    private List<Affectation> affectationList;



    public Responsable(String codeBureau, String password) {
        CodeBureau = codeBureau;
        Password = password;
    }

    public Responsable() {

    }
    public String getCodeBureau() {
        return this.CodeBureau;
    }
    public String getPassword() {
        return this.Password;
    }
    public void setCodeBureau(String codeBureau) {
        CodeBureau = codeBureau;
    }
    public void setPassword(String password) {
        Password = password;
    }

    @Override
    public String toString() {
        return "Responsable{" +
                "CodeBureau='" + CodeBureau + '\'' +
                ", Password='" + Password + '\'' +
                '}';
    }
}
