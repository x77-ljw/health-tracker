package com.healthtracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AICoachRequestDTO {
    private String message;
    private String context; // 可选：提供健康数据上下文
}

