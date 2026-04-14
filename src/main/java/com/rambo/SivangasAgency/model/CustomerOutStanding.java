package com.rambo.SivangasAgency.model;

import jakarta.persistence.*;

@Entity
public class CustomerOutStanding {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;
    private long received_amount;
    private long outStanding_amount;

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public long getReceived_amount() {
        return received_amount;
    }

    public void setReceived_amount(long received_amount) {
        this.received_amount = received_amount;
    }

    public long getOutStanding_amount() {
        return outStanding_amount;
    }

    public void setOutStanding_amount(long outStanding_amount) {
        this.outStanding_amount = outStanding_amount;
    }
}
