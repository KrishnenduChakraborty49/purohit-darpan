package com.purohitdarpan.scripture.service.implementation;

import com.purohitdarpan.scripture.dto.ScriptureRequest;
import com.purohitdarpan.scripture.dto.ScriptureResponse;
import com.purohitdarpan.scripture.entity.Scripture;
import com.purohitdarpan.scripture.repository.ScriptureRepository;
import com.purohitdarpan.scripture.service.ScriptureService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ScriptureServiceImplementation implements ScriptureService {
    private final ScriptureRepository scriptureRepository;

    @Override
    public ScriptureResponse createScripture(ScriptureRequest request) {

        Scripture scripture = Scripture.builder()
                .title(request.getTitle())
                .chapter(request.getChapter())
                .verseNumber(request.getVerseNumber())
                .originalText(request.getOriginalText())
                .translation(request.getTranslation())
                .explanation(request.getExplanation())
                .category(request.getCategory())
                .createdAt(LocalDateTime.now())
                .build();

        return mapToResponse(scriptureRepository.save(scripture));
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

    private ScriptureResponse mapToResponse(Scripture scripture) {
        return ScriptureResponse.builder()
                .id(scripture.getId())
                .title(scripture.getTitle())
                .chapter(scripture.getChapter())
                .verseNumber(scripture.getVerseNumber())
                .originalText(scripture.getOriginalText())
                .translation(scripture.getTranslation())
                .explanation(scripture.getExplanation())
                .category(scripture.getCategory())
                .build();
    }
}
