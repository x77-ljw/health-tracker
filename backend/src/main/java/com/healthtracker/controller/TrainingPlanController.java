package com.healthtracker.controller;

import com.healthtracker.entity.TrainingPlan;
import com.healthtracker.service.PlanGenerationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/training-plans")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TrainingPlanController {
    
    private final PlanGenerationService service;
    
    @GetMapping
    public ResponseEntity<List<TrainingPlan>> getAllPlans() {
        return ResponseEntity.ok(service.getAllPlans());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TrainingPlan> getPlanById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.getPlanById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/type/{planType}")
    public ResponseEntity<List<TrainingPlan>> getPlansByType(@PathVariable String planType) {
        return ResponseEntity.ok(service.getPlansByType(planType));
    }
    
    @GetMapping("/recent")
    public ResponseEntity<List<TrainingPlan>> getRecentPlans() {
        return ResponseEntity.ok(service.getRecentPlans());
    }
    
    @PostMapping("/generate")
    public ResponseEntity<TrainingPlan> generatePlan(@RequestParam String planType) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.generateTrainingPlan(planType));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlan(@PathVariable Long id) {
        try {
            service.deletePlan(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

