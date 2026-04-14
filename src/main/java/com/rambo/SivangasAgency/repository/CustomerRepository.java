package com.rambo.SivangasAgency.repository;

import com.rambo.SivangasAgency.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Integer> {
}
