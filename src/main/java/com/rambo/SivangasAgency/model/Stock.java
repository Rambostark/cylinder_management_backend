package com.rambo.SivangasAgency.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Stock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private  Integer fullCylinder;
    private  Integer emptyCylinder;

    public Integer getFullCylinder() {
        return fullCylinder;
    }

    public void setFullCylinder(Integer fullCylinder) {
        this.fullCylinder = fullCylinder;
    }

    public Integer getEmptyCylinder() {
        return emptyCylinder;
    }

    public void setEmptyCylinder(Integer emptyCylinder) {
        this.emptyCylinder = emptyCylinder;
    }
}
