package com.rambo.SivangasAgency.repository;

import com.rambo.SivangasAgency.model.Collection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface CollectionRepo extends JpaRepository<Collection, Integer> {
    Collection findFirstByCustomer_idOrderByCreatedAtDesc(Integer id);
    List<Collection> findAllByCustomerId(Integer id);
    @Query("SELECT e FROM Collection e WHERE e.createdAt BETWEEN :startDate AND :endDate")
    List<Collection> date(LocalDateTime startDate, LocalDateTime endDate);
}
