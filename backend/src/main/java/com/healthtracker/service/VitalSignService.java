package com.healthtracker.service;

import com.healthtracker.dto.VitalSignDTO;
import com.healthtracker.entity.VitalSign;
import com.healthtracker.repository.VitalSignRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VitalSignService {
    
    private final VitalSignRepository repository;
    
    public List<VitalSignDTO> getAllVitalSigns() {
        return repository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public VitalSignDTO getVitalSignById(Long id) {
        return repository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("生命体征数据未找到"));
    }
    
    @Transactional
    public VitalSignDTO createVitalSign(VitalSignDTO dto) {
        VitalSign entity = toEntity(dto);
        entity = repository.save(entity);
        return toDTO(entity);
    }
    
    @Transactional
    public VitalSignDTO updateVitalSign(Long id, VitalSignDTO dto) {
        VitalSign entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("生命体征数据未找到"));
        
        entity.setHeartRate(dto.getHeartRate());
        entity.setBloodPressureSystolic(dto.getBloodPressureSystolic());
        entity.setBloodPressureDiastolic(dto.getBloodPressureDiastolic());
        entity.setBloodSugar(dto.getBloodSugar());
        entity.setRecordDate(dto.getRecordDate());
        
        entity = repository.save(entity);
        return toDTO(entity);
    }
    
    @Transactional
    public void deleteVitalSign(Long id) {
        repository.deleteById(id);
    }
    
    public List<VitalSignDTO> getRecentVitalSigns() {
        return repository.findTop10ByOrderByRecordDateDesc().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    private VitalSignDTO toDTO(VitalSign entity) {
        return new VitalSignDTO(
                entity.getId(),
                entity.getHeartRate(),
                entity.getBloodPressureSystolic(),
                entity.getBloodPressureDiastolic(),
                entity.getBloodSugar(),
                entity.getRecordDate()
        );
    }
    
    private VitalSign toEntity(VitalSignDTO dto) {
        VitalSign entity = new VitalSign();
        entity.setHeartRate(dto.getHeartRate());
        entity.setBloodPressureSystolic(dto.getBloodPressureSystolic());
        entity.setBloodPressureDiastolic(dto.getBloodPressureDiastolic());
        entity.setBloodSugar(dto.getBloodSugar());
        entity.setRecordDate(dto.getRecordDate() != null ? dto.getRecordDate() : LocalDateTime.now());
        return entity;
    }
}

