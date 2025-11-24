package com.healthtracker.controller;

import com.healthtracker.dto.HealthDataDTO;
import com.healthtracker.service.HealthDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/health-data")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class HealthDataController {
    
    private final HealthDataService service;
    
    @GetMapping
    public ResponseEntity<List<HealthDataDTO>> getAllHealthData() {
        return ResponseEntity.ok(service.getAllHealthData());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<HealthDataDTO> getHealthDataById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.getHealthDataById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/latest")
    public ResponseEntity<HealthDataDTO> getLatestHealthData() {
        HealthDataDTO data = service.getLatestHealthData();
        return data != null ? ResponseEntity.ok(data) : ResponseEntity.notFound().build();
    }
    
    @GetMapping("/stats")
    public ResponseEntity<List<HealthDataDTO>> getHealthDataByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(service.getHealthDataByDateRange(startDate, endDate));
    }
    
    @PostMapping
    public ResponseEntity<HealthDataDTO> createHealthData(@RequestBody HealthDataDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createHealthData(dto));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<HealthDataDTO> updateHealthData(
            @PathVariable Long id,
            @RequestBody HealthDataDTO dto) {
        try {
            return ResponseEntity.ok(service.updateHealthData(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHealthData(@PathVariable Long id) {
        try {
            service.deleteHealthData(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

