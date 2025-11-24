package com.healthtracker.service;

import com.healthtracker.config.DeepSeekConfig;
import com.healthtracker.dto.AICoachRequestDTO;
import com.healthtracker.dto.AICoachResponseDTO;
import com.healthtracker.entity.HealthData;
import com.healthtracker.entity.ExerciseRecord;
import com.healthtracker.repository.HealthDataRepository;
import com.healthtracker.repository.ExerciseRecordRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class AICoachService {
    
    private final DeepSeekConfig deepSeekConfig;
    private final HealthDataRepository healthDataRepository;
    private final ExerciseRecordRepository exerciseRecordRepository;
    private WebClient webClient;
    
    private WebClient getWebClient() {
        if (webClient == null) {
            webClient = WebClient.builder()
                    .baseUrl(deepSeekConfig.getUrl())
                    .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + deepSeekConfig.getKey())
                    .build();
        }
        return webClient;
    }
    
    public AICoachResponseDTO chat(AICoachRequestDTO request) {
        try {
            String context = buildHealthContext();
            String systemPrompt = buildSystemPrompt();
            String userMessage = context + "\n\n用户问题：" + request.getMessage();
            
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", deepSeekConfig.getModel());
            
            List<Map<String, String>> messages = List.of(
                    Map.of("role", "system", "content", systemPrompt),
                    Map.of("role", "user", "content", userMessage)
            );
            requestBody.put("messages", messages);
            requestBody.put("temperature", 0.7);
            requestBody.put("max_tokens", 2000);
            
            Map<String, Object> response = getWebClient()
                    .post()
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .timeout(Duration.ofMillis(deepSeekConfig.getTimeout()))
                    .block();
            
            if (response != null && response.containsKey("choices")) {
                List<Map<String, Object>> choices = (List<Map<String, Object>>) response.get("choices");
                if (!choices.isEmpty()) {
                    Map<String, Object> choice = choices.get(0);
                    Map<String, Object> message = (Map<String, Object>) choice.get("message");
                    String content = (String) message.get("content");
                    
                    return parseAIResponse(content);
                }
            }
            
            return new AICoachResponseDTO("抱歉，AI教练暂时无法响应，请稍后再试。", null, null);
            
        } catch (Exception e) {
            log.error("调用DeepSeek API失败", e);
            return new AICoachResponseDTO("抱歉，AI教练服务出现错误：" + e.getMessage(), null, null);
        }
    }
    
    private String buildHealthContext() {
        StringBuilder context = new StringBuilder();
        context.append("用户健康数据概览：\n");
        
        // 获取最新健康数据
        HealthData latestHealth = healthDataRepository.findFirstByOrderByRecordDateDesc().orElse(null);
        if (latestHealth != null) {
            context.append(String.format("- 体重：%.1f kg\n", latestHealth.getWeight()));
            context.append(String.format("- 身高：%.1f cm\n", latestHealth.getHeight()));
            context.append(String.format("- BMI：%.2f\n", latestHealth.getBmi()));
            context.append(String.format("- 年龄：%d 岁\n", latestHealth.getAge()));
        }
        
        // 获取最近7天的运动记录
        List<ExerciseRecord> recentExercises = exerciseRecordRepository
                .findTop10ByOrderByRecordDateDesc();
        if (!recentExercises.isEmpty()) {
            context.append("\n最近运动记录：\n");
            for (ExerciseRecord exercise : recentExercises) {
                context.append(String.format("- %s：%d分钟，强度：%s，消耗：%d卡路里\n",
                        exercise.getExerciseType(),
                        exercise.getDurationMinutes(),
                        exercise.getIntensity(),
                        exercise.getCaloriesBurned() != null ? exercise.getCaloriesBurned() : 0));
            }
        }
        
        return context.toString();
    }
    
    private String buildSystemPrompt() {
        return "你是一位专业的个人健康教练和营养师。你的任务是：\n" +
                "1. 根据用户的健康数据提供个性化的训练计划建议\n" +
                "2. 提供科学的饮食建议和营养搭配\n" +
                "3. 回答用户关于健康和运动的问题\n" +
                "4. 鼓励用户坚持健康的生活方式\n\n" +
                "请用中文回答，回答要专业、友好、实用。";
    }
    
    private AICoachResponseDTO parseAIResponse(String content) {
        // 简单解析，如果内容包含"训练计划"或"饮食计划"关键词，尝试提取
        AICoachResponseDTO response = new AICoachResponseDTO();
        response.setResponse(content);
        
        // 这里可以添加更复杂的解析逻辑来识别计划类型和内容
        if (content.contains("训练计划") || content.contains("运动计划")) {
            response.setPlanType("训练计划");
            response.setPlanContent(content);
        } else if (content.contains("饮食计划") || content.contains("营养计划")) {
            response.setPlanType("饮食计划");
            response.setPlanContent(content);
        }
        
        return response;
    }
}

