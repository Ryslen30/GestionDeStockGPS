package com.stage.GestionGPS.Entities;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum EtatMateriel {

    EN_STOCK(0),
    AFFECTEE(1),
    PERDU_T(2),
    PERDU_E(3),
    EN_PANNE(4),
    EN_MAINTENANCE(5),
    HORS_SERVICE(6);

    private final int code;

    EtatMateriel(int code) {
        this.code = code;
    }

    @JsonValue
    public int getCode() {
        return code;
    }

    @JsonCreator
    public static EtatMateriel fromCode(int code) {
        for (EtatMateriel etat : EtatMateriel.values()) {
            if (etat.code == code) {
                return etat;
            }
        }
        throw new IllegalArgumentException("Invalid EtatMateriel code: " + code);
    }
}

