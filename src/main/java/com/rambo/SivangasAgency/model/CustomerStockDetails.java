package com.rambo.SivangasAgency.model;

import java.util.List;

public class CustomerStockDetails {
    private int id;
    private String customer_name;
    private String area;
    private String city;
    private int cylinder_gave;
    private int cylinder_got;
    private int cylinder_inHand;
    private String lastPurchaseDate;
    private List<CustomerSalesDetails> customerSalesDetailsList;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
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

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getLastPurchaseDate() {
        return lastPurchaseDate;
    }

    public void setLastPurchaseDate(String lastPurchaseDate) {
        this.lastPurchaseDate = lastPurchaseDate;
    }

    public List<CustomerSalesDetails> getCustomerSalesDetailsList() {
        return customerSalesDetailsList;
    }

    public void setCustomerSalesDetailsList(List<CustomerSalesDetails> customerSalesDetailsList) {
        this.customerSalesDetailsList = customerSalesDetailsList;
    }
}
