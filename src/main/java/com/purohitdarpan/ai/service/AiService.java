package com.purohitdarpan.ai.service;

import com.purohitdarpan.ai.dto.AiRequest;
import com.purohitdarpan.ai.dto.AiResponse;

public interface AiService {
    AiResponse askQuestion(AiRequest request);
}
