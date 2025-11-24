package com.healthtracker.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "training_plans")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrainingPlan {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, name = "plan_name")
    private String planName; // 计划名称
    
    @Column(nullable = false, name = "plan_type")
    private String planType; // 计划类型 (训练计划、饮食计划)
    
    @Column(nullable = false, columnDefinition = "TEXT")
    private String content; // 计划内容
    
    @Column(nullable = false, name = "created_date")
    private LocalDateTime createdDate; // 创建时间
    
    @Column(name = "ai_generated")
    private Boolean aiGenerated; // 是否由AI生成
    
    @PrePersist
    private void setCreatedDate() {
        if (createdDate == null) {
            createdDate = LocalDateTime.now();
        }
    }
}

