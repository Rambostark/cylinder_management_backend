package com.rambo.SivangasAgency.repository;

import com.rambo.SivangasAgency.model.Customer;
import com.rambo.SivangasAgency.model.CustomerStock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerStockRepo extends JpaRepository<CustomerStock, Integer> {

    Optional<CustomerStock> findByCustomer_id(Integer integer);
}
