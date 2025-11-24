package com.healthtracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExerciseRecordDTO {
    private Long id;
    private String exerciseType;
    private Integer durationMinutes;
    private String intensity;
    private Integer caloriesBurned;
    private LocalDate recordDate;
}

