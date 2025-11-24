package com.healthtracker.repository;

import com.healthtracker.entity.HealthData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface HealthDataRepository extends JpaRepository<HealthData, Long> {
    
    List<HealthData> findByRecordDateBetween(LocalDate startDate, LocalDate endDate);
    
    Optional<HealthData> findFirstByOrderByRecordDateDesc();
    
    @Query("SELECT AVG(h.weight) FROM HealthData h WHERE h.recordDate >= :startDate")
    Double findAverageWeightSince(LocalDate startDate);
}

