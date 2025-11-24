package com.healthtracker.controller;

import com.healthtracker.dto.VitalSignDTO;
import com.healthtracker.service.VitalSignService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vitals")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class VitalSignController {
    
    private final VitalSignService service;
    
    @GetMapping
    public ResponseEntity<List<VitalSignDTO>> getAllVitalSigns() {
        return ResponseEntity.ok(service.getAllVitalSigns());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<VitalSignDTO> getVitalSignById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.getVitalSignById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/recent")
    public ResponseEntity<List<VitalSignDTO>> getRecentVitalSigns() {
        return ResponseEntity.ok(service.getRecentVitalSigns());
    }
    
    @PostMapping
    public ResponseEntity<VitalSignDTO> createVitalSign(@RequestBody VitalSignDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createVitalSign(dto));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<VitalSignDTO> updateVitalSign(
            @PathVariable Long id,
            @RequestBody VitalSignDTO dto) {
        try {
            return ResponseEntity.ok(service.updateVitalSign(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVitalSign(@PathVariable Long id) {
        try {
            service.deleteVitalSign(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

