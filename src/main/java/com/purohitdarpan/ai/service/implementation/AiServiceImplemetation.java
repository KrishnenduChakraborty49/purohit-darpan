package com.purohitdarpan.ai.service.implementation;

import com.purohitdarpan.ai.dto.AiRequest;
import com.purohitdarpan.ai.dto.AiResponse;
import com.purohitdarpan.ai.service.AiService;
import lombok.RequiredArgsConstructor;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AiServiceImplemetation implements AiService {
    private final ChatClient chatClient;


    @Override
    public AiResponse askQuestion(AiRequest request) {

        String systemPrompt = """
        You are a factual Hindu scripture expert.
        
        STRICT RULES:
        1. Respond ONLY in the requested language.
        2. Use clear, natural modern Bengali if Bengali is requested.
        3. Do NOT invent events, characters, or dialogues.
        4. If unsure, say: "আমি নিশ্চিত নই।"
        5. Do NOT create fictional storytelling.
        6. Answer in short structured paragraphs.
        7. Do NOT add meta commentary.
        """;

        String userPrompt = """
        Answer the following question in %s.
        
        Question:
        %s
        
        Provide:
        - A short factual explanation
        - No fictional dialogue
        - No storytelling
        """.formatted(request.getLanguage(), request.getQuestion());
        String response = chatClient.prompt()
                .system(systemPrompt)
                .user(userPrompt)
                .call()
                .content();

        return AiResponse.builder()
                .response(response)
                .build();
    }
}
