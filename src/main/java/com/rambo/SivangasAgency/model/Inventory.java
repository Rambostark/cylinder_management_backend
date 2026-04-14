package com.rambo.SivangasAgency.model;

import java.util.List;

public class Inventory {
    private int full_cylinder;
    private int empty_cylinder;
    private List<CustomerStockDetails> stockDetailsList;

    public int getFull_cylinder() {
        return full_cylinder;
    }

    public void setFull_cylinder(int full_cylinder) {
        this.full_cylinder = full_cylinder;
    }

    public int getEmpty_cylinder() {
        return empty_cylinder;
    }

    public void setEmpty_cylinder(int empty_cylinder) {
        this.empty_cylinder = empty_cylinder;
    }

    public List<CustomerStockDetails> getStockDetailsList() {
        return stockDetailsList;
    }

    public void setStockDetailsList(List<CustomerStockDetails> stockDetailsList) {
        this.stockDetailsList = stockDetailsList;
    }
}
