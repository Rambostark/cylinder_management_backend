package com.rambo.SivangasAgency.model;

import jakarta.persistence.*;

@Entity
public class CustomerStock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "customer_id",nullable = false)
    private Customer customer;
    private int cylinder_gave;
    private int cylinder_got;
    private int cylinder_inHand;

    public Integer getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getCylinder_gave() {
        return cylinder_gave;
    }

    public int getCylinder_got() {
        return cylinder_got;
    }

    public int getCylinder_inHand() {
        return cylinder_inHand;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setCylinder_gave(int cylinder_gave) {
        this.cylinder_gave = cylinder_gave;
    }

    public void setCylinder_got(int cylinder_got) {
        this.cylinder_got = cylinder_got;
    }

    public void setCylinder_inHand(int cylinder_inHand) {
        this.cylinder_inHand = cylinder_inHand;
    }
}
