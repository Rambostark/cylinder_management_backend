package com.rambo.SivangasAgency.repository;

import com.rambo.SivangasAgency.model.NewOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface NewOrderRepo extends JpaRepository<NewOrder,Integer> {
    NewOrder findFirstByCustomer_idOrderByCreatedAtDesc(Integer id);
    List<NewOrder> findAllByCustomerId(Integer id);
    @Query("SELECT e FROM NewOrder e WHERE e.createdAt BETWEEN :startDate AND :endDate")
    List<NewOrder> date(LocalDateTime startDate, LocalDateTime endDate);
}
