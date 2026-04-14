package com.rambo.SivangasAgency.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Amount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private long received_amount;
    private long outStanding_amount;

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
