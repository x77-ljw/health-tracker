package com.healthtracker.controller;

import com.healthtracker.dto.HealthDataDTO;
import com.healthtracker.dto.ExerciseRecordDTO;
import com.healthtracker.dto.VitalSignDTO;
import com.healthtracker.entity.TrainingPlan;
import com.healthtracker.service.HealthDataService;
import com.healthtracker.service.ExerciseService;
import com.healthtracker.service.VitalSignService;
import com.healthtracker.service.PlanGenerationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DashboardController {
    
    private final HealthDataService healthDataService;
    private final ExerciseService exerciseService;
    private final VitalSignService vitalSignService;
    private final PlanGenerationService planGenerationService;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getDashboardData() {
        Map<String, Object> dashboard = new HashMap<>();
        
        // 最新健康数据
        HealthDataDTO latestHealth = healthDataService.getLatestHealthData();
        dashboard.put("latestHealthData", latestHealth);
        
        // 最近运动记录
        List<ExerciseRecordDTO> recentExercises = exerciseService.getRecentExercises();
        dashboard.put("recentExercises", recentExercises);
        
        // 最近生命体征
        List<VitalSignDTO> recentVitals = vitalSignService.getRecentVitalSigns();
        dashboard.put("recentVitalSigns", recentVitals);
        
        // 最近训练计划
        List<TrainingPlan> recentPlans = planGenerationService.getRecentPlans();
        dashboard.put("recentPlans", recentPlans);
        
        return ResponseEntity.ok(dashboard);
    }
}

