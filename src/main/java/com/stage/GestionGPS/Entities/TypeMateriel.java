package com.stage.GestionGPS.Entities;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TypeMateriel {

    Charger(0),
    GPS(1),
    CARD(2);

    private final int code;

    TypeMateriel(int code) {
        this.code = code;
    }

    @JsonValue
    public int getCode() {
        return code;
    }

    @JsonCreator
    public static TypeMateriel fromCode(int code) {
        for (TypeMateriel type : TypeMateriel.values()) {
            if (type.code == code) {
                return type;
            }
        }
        throw new IllegalArgumentException("Invalid TypeMateriel code: " + code);
    }
}

