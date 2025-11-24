package com.healthtracker.repository;

import com.healthtracker.entity.ExerciseRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExerciseRecordRepository extends JpaRepository<ExerciseRecord, Long> {
    
    List<ExerciseRecord> findByRecordDateBetween(LocalDate startDate, LocalDate endDate);
    
    List<ExerciseRecord> findTop10ByOrderByRecordDateDesc();
    
    @Query("SELECT SUM(e.caloriesBurned) FROM ExerciseRecord e WHERE e.recordDate >= :startDate")
    Integer findTotalCaloriesBurnedSince(LocalDate startDate);
    
    @Query("SELECT SUM(e.durationMinutes) FROM ExerciseRecord e WHERE e.recordDate >= :startDate")
    Integer findTotalDurationSince(LocalDate startDate);
}

