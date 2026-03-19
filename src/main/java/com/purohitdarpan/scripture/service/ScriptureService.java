package com.purohitdarpan.scripture.service;

import com.purohitdarpan.scripture.dto.ScriptureRequest;
import com.purohitdarpan.scripture.dto.ScriptureResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ScriptureService {
    ScriptureResponse createScripture(ScriptureRequest request, MultipartFile file);

    List<ScriptureResponse> getAllScriptures();

    ScriptureResponse getById(Long id);

    void deleteScripture(Long id);
}
