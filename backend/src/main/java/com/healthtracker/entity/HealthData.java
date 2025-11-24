package com.healthtracker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "health_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HealthData {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private Double weight; // 体重 (kg)
    
    @Column(nullable = false)
    private Double height; // 身高 (cm)
    
    @Column(nullable = false)
    private Double bmi; // BMI指数
    
    @Column(nullable = false)
    private Integer age; // 年龄
    
    @Column(nullable = false)
    private LocalDate recordDate; // 记录日期
    
    @PrePersist
    @PreUpdate
    private void calculateBMI() {
        if (weight != null && height != null && height > 0) {
            double heightInMeters = height / 100.0;
            this.bmi = weight / (heightInMeters * heightInMeters);
        }
    }
}

