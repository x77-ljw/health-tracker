package com.healthtracker.controller;

import com.healthtracker.dto.AICoachRequestDTO;
import com.healthtracker.dto.AICoachResponseDTO;
import com.healthtracker.service.AICoachService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai-coach")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AICoachController {
    
    private final AICoachService service;
    
    @PostMapping("/chat")
    public ResponseEntity<AICoachResponseDTO> chat(@RequestBody AICoachRequestDTO request) {
        return ResponseEntity.ok(service.chat(request));
    }
}

