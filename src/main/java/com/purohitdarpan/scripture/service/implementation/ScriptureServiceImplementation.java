package com.purohitdarpan.scripture.service.implementation;

import com.purohitdarpan.puja.service.FileStorageService;
import com.purohitdarpan.scripture.dto.ScriptureRequest;
import com.purohitdarpan.scripture.dto.ScriptureResponse;
import com.purohitdarpan.scripture.entity.Scripture;
import com.purohitdarpan.scripture.repository.ScriptureRepository;
import com.purohitdarpan.scripture.service.ScriptureService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ScriptureServiceImplementation implements ScriptureService {
    private final ScriptureRepository scriptureRepository;
    private final FileStorageService fileStorageService;
    @Override
    public ScriptureResponse createScripture(ScriptureRequest request, MultipartFile file) throws IOException {
        String filePath = null;
        if (file != null && !file.isEmpty()) {
            filePath = fileStorageService.saveFile(file); // Saves the PDF part
        }

        Scripture parent = null;
        if (request.getParentId() != null) {
            parent = scriptureRepository.findById(request.getParentId())
                    .orElseThrow(() -> new RuntimeException("Main Scripture not found"));
        }

        Scripture scripture = Scripture.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .description(request.getDescription())
                .contentPath(filePath)
                .parentScripture(parent) // Links the PDF part to the main Book
                .build();

        Scripture saved = scriptureRepository.save(scripture);
        return mapToResponse(saved);
    }

    private ScriptureResponse mapToResponse(Scripture scripture) {
        return ScriptureResponse.builder()
                .id(scripture.getId())
                .title(scripture.getTitle())
                .author(scripture.getAuthor())
                .description(scripture.getDescription())
                .contentPath(scripture.getContentPath())
                .parentId(scripture.getParentScripture() != null ? scripture.getParentScripture().getId() : null)
                .build();
    }
    @Override
    public List<ScriptureResponse> getAllScriptures() {
        return scriptureRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ScriptureResponse getById(Long id) {
        Scripture scripture = scriptureRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Scripture not found"));
        return mapToResponse(scripture);
    }

    @Override
    public void deleteScripture(Long id) {
        scriptureRepository.deleteById(id);
    }


}
