package com.rambo.SivangasAgency.repository;

import com.rambo.SivangasAgency.model.CustomerOutStanding;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerOutStandingRepo extends JpaRepository<CustomerOutStanding,Integer> {

    Optional<CustomerOutStanding> findByCustomer_id(Integer integer);
}
