package com.rambo.SivangasAgency.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Sales")
public class NewOrder extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "customer_id",nullable = false)
    private Customer customer;
    private Integer cylinder_you_gave;
    private Integer cylinder_you_got;
    private Integer cylinder_in_hand;
    private  String date;

    @Transient
    private Integer customer_id;

    public Integer getCustomer_id() {
        return customer_id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Integer getCylinder_you_gave() {
        return cylinder_you_gave;
    }

    public void setCylinder_you_gave(Integer cylinder_you_gave) {
        this.cylinder_you_gave = cylinder_you_gave;
    }

    public Integer getCylinder_you_got() {
        return cylinder_you_got;
    }

    public void setCylinder_you_got(Integer cylinder_you_got) {
        this.cylinder_you_got = cylinder_you_got;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
    public String getCreate(){
        return  super.getCreatedAt().toString();
    }

    public Integer getCylinder_in_hand() {
        return cylinder_in_hand;
    }

    public void setCylinder_in_hand(Integer cylinder_in_hand) {
        this.cylinder_in_hand = cylinder_in_hand;
    }
}
