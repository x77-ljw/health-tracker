package com.healthtracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HealthDataDTO {
    private Long id;
    private Double weight;
    private Double height;
    private Double bmi;
    private Integer age;
    private LocalDate recordDate;
}

