package com.purohitdarpan.ai.controller;

import com.purohitdarpan.ai.dto.AiRequest;
import com.purohitdarpan.ai.dto.AiResponse;
import com.purohitdarpan.ai.service.AiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiController {
    private final AiService aiService;

    // USER + ADMIN can use AI
    @PostMapping("/ask")
    public ResponseEntity<AiResponse> askAI(
            @RequestBody AiRequest request) {

        return ResponseEntity.ok(
                aiService.askQuestion(request)
        );
    }
}
