package com.healthtracker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "exercise_records")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExerciseRecord {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, name = "exercise_type")
    private String exerciseType; // 运动类型 (跑步、游泳、健身等)
    
    @Column(nullable = false, name = "duration_minutes")
    private Integer durationMinutes; // 运动时长 (分钟)
    
    @Column(nullable = false)
    private String intensity; // 强度 (低、中、高)
    
    @Column(name = "calories_burned")
    private Integer caloriesBurned; // 消耗卡路里
    
    @Column(nullable = false, name = "record_date")
    private LocalDate recordDate; // 记录日期
}

