package com.healthtracker.controller;

import com.healthtracker.dto.ExerciseRecordDTO;
import com.healthtracker.service.ExerciseService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/exercises")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ExerciseController {
    
    private final ExerciseService service;
    
    @GetMapping
    public ResponseEntity<List<ExerciseRecordDTO>> getAllExercises() {
        return ResponseEntity.ok(service.getAllExercises());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ExerciseRecordDTO> getExerciseById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.getExerciseById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/recent")
    public ResponseEntity<List<ExerciseRecordDTO>> getRecentExercises() {
        return ResponseEntity.ok(service.getRecentExercises());
    }
    
    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> getExerciseSummary(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate) {
        if (startDate == null) {
            startDate = LocalDate.now().minusDays(30); // 默认最近30天
        }
        return ResponseEntity.ok(service.getExerciseSummary(startDate));
    }
    
    @PostMapping
    public ResponseEntity<ExerciseRecordDTO> createExercise(@RequestBody ExerciseRecordDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createExercise(dto));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ExerciseRecordDTO> updateExercise(
            @PathVariable Long id,
            @RequestBody ExerciseRecordDTO dto) {
        try {
            return ResponseEntity.ok(service.updateExercise(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExercise(@PathVariable Long id) {
        try {
            service.deleteExercise(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

