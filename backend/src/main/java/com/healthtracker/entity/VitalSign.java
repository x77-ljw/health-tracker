package com.healthtracker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "vital_signs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VitalSign {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "heart_rate")
    private Integer heartRate; // 心率 (bpm)
    
    @Column(name = "blood_pressure_systolic")
    private Integer bloodPressureSystolic; // 收缩压 (mmHg)
    
    @Column(name = "blood_pressure_diastolic")
    private Integer bloodPressureDiastolic; // 舒张压 (mmHg)
    
    @Column(name = "blood_sugar")
    private Double bloodSugar; // 血糖 (mmol/L)
    
    @Column(nullable = false, name = "record_date")
    private LocalDateTime recordDate; // 记录时间
}

