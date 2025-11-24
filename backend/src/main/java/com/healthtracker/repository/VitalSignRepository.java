package com.healthtracker.repository;

import com.healthtracker.entity.VitalSign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface VitalSignRepository extends JpaRepository<VitalSign, Long> {
    
    List<VitalSign> findByRecordDateBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    List<VitalSign> findTop10ByOrderByRecordDateDesc();
}

