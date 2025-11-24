package com.healthtracker.service;

import com.healthtracker.dto.ExerciseRecordDTO;
import com.healthtracker.entity.ExerciseRecord;
import com.healthtracker.repository.ExerciseRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExerciseService {
    
    private final ExerciseRecordRepository repository;
    
    public List<ExerciseRecordDTO> getAllExercises() {
        return repository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public ExerciseRecordDTO getExerciseById(Long id) {
        return repository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("运动记录未找到"));
    }
    
    @Transactional
    public ExerciseRecordDTO createExercise(ExerciseRecordDTO dto) {
        ExerciseRecord entity = toEntity(dto);
        entity = repository.save(entity);
        return toDTO(entity);
    }
    
    @Transactional
    public ExerciseRecordDTO updateExercise(Long id, ExerciseRecordDTO dto) {
        ExerciseRecord entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("运动记录未找到"));
        
        entity.setExerciseType(dto.getExerciseType());
        entity.setDurationMinutes(dto.getDurationMinutes());
        entity.setIntensity(dto.getIntensity());
        entity.setCaloriesBurned(dto.getCaloriesBurned());
        entity.setRecordDate(dto.getRecordDate());
        
        entity = repository.save(entity);
        return toDTO(entity);
    }
    
    @Transactional
    public void deleteExercise(Long id) {
        repository.deleteById(id);
    }
    
    public List<ExerciseRecordDTO> getRecentExercises() {
        return repository.findTop10ByOrderByRecordDateDesc().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public Map<String, Object> getExerciseSummary(LocalDate startDate) {
        Map<String, Object> summary = new HashMap<>();
        Integer totalCalories = repository.findTotalCaloriesBurnedSince(startDate);
        Integer totalDuration = repository.findTotalDurationSince(startDate);
        
        summary.put("totalCaloriesBurned", totalCalories != null ? totalCalories : 0);
        summary.put("totalDurationMinutes", totalDuration != null ? totalDuration : 0);
        summary.put("startDate", startDate);
        
        return summary;
    }
    
    private ExerciseRecordDTO toDTO(ExerciseRecord entity) {
        return new ExerciseRecordDTO(
                entity.getId(),
                entity.getExerciseType(),
                entity.getDurationMinutes(),
                entity.getIntensity(),
                entity.getCaloriesBurned(),
                entity.getRecordDate()
        );
    }
    
    private ExerciseRecord toEntity(ExerciseRecordDTO dto) {
        ExerciseRecord entity = new ExerciseRecord();
        entity.setExerciseType(dto.getExerciseType());
        entity.setDurationMinutes(dto.getDurationMinutes());
        entity.setIntensity(dto.getIntensity());
        entity.setCaloriesBurned(dto.getCaloriesBurned());
        entity.setRecordDate(dto.getRecordDate() != null ? dto.getRecordDate() : LocalDate.now());
        return entity;
    }
}

