package com.stage.GestionGPS.Entities;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Responsable {

    @Id
    private String CodeBureau;

    private String Password;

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

}
