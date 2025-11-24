package com.healthtracker.repository;

import com.healthtracker.entity.TrainingPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrainingPlanRepository extends JpaRepository<TrainingPlan, Long> {
    
    List<TrainingPlan> findByPlanType(String planType);
    
    List<TrainingPlan> findByAiGeneratedTrue();
    
    List<TrainingPlan> findTop5ByOrderByCreatedDateDesc();
}

