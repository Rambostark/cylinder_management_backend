package com.rambo.SivangasAgency.repository;

import com.rambo.SivangasAgency.model.AddStock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseRepo extends JpaRepository<AddStock,Integer> {

}
