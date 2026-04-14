package com.rambo.SivangasAgency.model;

import java.util.List;

public class CustomerDetails {
    Integer id;
    String storeName;
    private String area;
    private String city;
    String outstandingAmount;
    String receivedAmount;
    String lastPurchaseDate;
    List<CustomerCollection> customerCollectionList;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public String getOutstandingAmount() {
        return outstandingAmount;
    }

    public void setOutstandingAmount(String outstandingAmount) {
        this.outstandingAmount = outstandingAmount;
    }

    public String getLastPurchaseDate() {
        return lastPurchaseDate;
    }

    public void setLastPurchaseDate(String lastPurchaseDate) {
        this.lastPurchaseDate = lastPurchaseDate;
    }
    public static class CustomerCollection{
        String collectionTime;
        String receivedAmount;
        String outStandingAmount;

        public void setCollectionTime(String collectionTime) {
            this.collectionTime = collectionTime;
        }

        public void setReceivedAmount(String receivedAmount) {
            this.receivedAmount = receivedAmount;
        }

        public String getCollectionTime() {
            return collectionTime;
        }

        public String getReceivedAmount() {
            return receivedAmount;
        }

        public String getOutStandingAmount() {
            return outStandingAmount;
        }

        public void setOutStandingAmount(String outStandingAmount) {
            this.outStandingAmount = outStandingAmount;
        }
    }

    public List<CustomerCollection> getCustomerCollectionList() {
        return customerCollectionList;
    }

    public void setCustomerCollectionList(List<CustomerCollection> customerCollectionList) {
        this.customerCollectionList = customerCollectionList;
    }

    public String getReceivedAmount() {
        return receivedAmount;
    }

    public void setReceivedAmount(String receivedAmount) {
        this.receivedAmount = receivedAmount;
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
}
