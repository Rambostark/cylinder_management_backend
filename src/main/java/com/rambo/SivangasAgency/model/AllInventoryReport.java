package com.rambo.SivangasAgency.model;

public class AllInventoryReport {
    String CustomerName;
    String date;
    int fullCylinder;
    int emptyCylinder;
    int inHandCylinder;

    public String getCustomerName() {
        return CustomerName;
    }

    public void setCustomerName(String customerName) {
        CustomerName = customerName;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getFullCylinder() {
        return fullCylinder;
    }

    public void setFullCylinder(int fullCylinder) {
        this.fullCylinder = fullCylinder;
    }

    public int getEmptyCylinder() {
        return emptyCylinder;
    }

    public void setEmptyCylinder(int emptyCylinder) {
        this.emptyCylinder = emptyCylinder;
    }

    public int getInHandCylinder() {
        return inHandCylinder;
    }

    public void setInHandCylinder(int inHandCylinder) {
        this.inHandCylinder = inHandCylinder;
    }
}
