package com.rambo.SivangasAgency.model;

import jakarta.persistence.*;

@Entity
@Table(name="purchase")
public class AddStock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    Integer cylinder_quantity;
    Integer empty_cylinder;
    String date;


    public Integer getEmpty_cylinder() {
        return empty_cylinder;
    }

    public void setEmpty_cylinder(Integer empty_cylinder) {
        this.empty_cylinder = empty_cylinder;
    }

    public Integer getCylinder_quantity() {
        return cylinder_quantity;
    }

    public void setCylinder_quantity(Integer cylinder_quantity) {
        this.cylinder_quantity = cylinder_quantity;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
