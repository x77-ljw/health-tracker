package com.healthtracker.service;

import com.healthtracker.dto.AICoachRequestDTO;
import com.healthtracker.dto.AICoachResponseDTO;
import com.healthtracker.entity.TrainingPlan;
import com.healthtracker.repository.TrainingPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlanGenerationService {
    
    private final AICoachService aiCoachService;
    private final TrainingPlanRepository repository;
    
    @Transactional
    public TrainingPlan generateTrainingPlan(String planType) {
        String prompt = "请为我生成一份个性化的" + planType + "。" +
                "计划应该详细、可执行，包含具体的训练内容、频率和强度建议。";
        
        AICoachRequestDTO request = new AICoachRequestDTO(prompt, null);
        AICoachResponseDTO response = aiCoachService.chat(request);
        
        TrainingPlan plan = new TrainingPlan();
        plan.setPlanName(planType + " - " + java.time.LocalDateTime.now().toLocalDate());
        plan.setPlanType(planType);
        plan.setContent(response.getResponse());
        plan.setAiGenerated(true);
        
        return repository.save(plan);
    }
    
    public List<TrainingPlan> getAllPlans() {
        return repository.findAll();
    }
    
    public List<TrainingPlan> getPlansByType(String planType) {
        return repository.findByPlanType(planType);
    }
    
    public List<TrainingPlan> getRecentPlans() {
        return repository.findTop5ByOrderByCreatedDateDesc();
    }
    
    public TrainingPlan getPlanById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("训练计划未找到"));
    }
    
    @Transactional
    public void deletePlan(Long id) {
        repository.deleteById(id);
    }
}

