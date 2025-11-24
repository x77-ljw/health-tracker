package com.healthtracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AICoachResponseDTO {
    private String response;
    private String planType; // 如果是生成计划，返回计划类型
    private String planContent; // 如果是生成计划，返回计划内容
}

