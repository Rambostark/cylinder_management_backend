package com.rambo.SivangasAgency.model;

public class CustomerSalesDetails {
    private String salesTime;
    private int cylinder_gave;
    private int cylinder_got;
    private int cylinder_inHand;

    public String getSalesTime() {
        return salesTime;
    }

    public void setSalesTime(String salesTime) {
        this.salesTime = salesTime;
    }

    public int getCylinder_gave() {
        return cylinder_gave;
    }

    public void setCylinder_gave(int cylinder_gave) {
        this.cylinder_gave = cylinder_gave;
    }

    public int getCylinder_got() {
        return cylinder_got;
    }

    public void setCylinder_got(int cylinder_got) {
        this.cylinder_got = cylinder_got;
    }

    public int getCylinder_inHand() {
        return cylinder_inHand;
    }

    public void setCylinder_inHand(int cylinder_inHand) {
        this.cylinder_inHand = cylinder_inHand;
    }
}
