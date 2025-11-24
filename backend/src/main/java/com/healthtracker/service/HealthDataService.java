package com.healthtracker.service;

import com.healthtracker.dto.HealthDataDTO;
import com.healthtracker.entity.HealthData;
import com.healthtracker.repository.HealthDataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HealthDataService {
    
    private final HealthDataRepository repository;
    
    public List<HealthDataDTO> getAllHealthData() {
        return repository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public HealthDataDTO getHealthDataById(Long id) {
        return repository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("健康数据未找到"));
    }
    
    @Transactional
    public HealthDataDTO createHealthData(HealthDataDTO dto) {
        HealthData entity = toEntity(dto);
        entity = repository.save(entity);
        return toDTO(entity);
    }
    
    @Transactional
    public HealthDataDTO updateHealthData(Long id, HealthDataDTO dto) {
        HealthData entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("健康数据未找到"));
        
        entity.setWeight(dto.getWeight());
        entity.setHeight(dto.getHeight());
        entity.setAge(dto.getAge());
        entity.setRecordDate(dto.getRecordDate());
        
        entity = repository.save(entity);
        return toDTO(entity);
    }
    
    @Transactional
    public void deleteHealthData(Long id) {
        repository.deleteById(id);
    }
    
    public List<HealthDataDTO> getHealthDataByDateRange(LocalDate startDate, LocalDate endDate) {
        return repository.findByRecordDateBetween(startDate, endDate).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public HealthDataDTO getLatestHealthData() {
        return repository.findFirstByOrderByRecordDateDesc()
                .map(this::toDTO)
                .orElse(null);
    }
    
    private HealthDataDTO toDTO(HealthData entity) {
        return new HealthDataDTO(
                entity.getId(),
                entity.getWeight(),
                entity.getHeight(),
                entity.getBmi(),
                entity.getAge(),
                entity.getRecordDate()
        );
    }
    
    private HealthData toEntity(HealthDataDTO dto) {
        HealthData entity = new HealthData();
        entity.setWeight(dto.getWeight());
        entity.setHeight(dto.getHeight());
        entity.setAge(dto.getAge());
        entity.setRecordDate(dto.getRecordDate() != null ? dto.getRecordDate() : LocalDate.now());
        return entity;
    }
}

