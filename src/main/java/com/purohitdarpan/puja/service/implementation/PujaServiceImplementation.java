package com.purohitdarpan.puja.service.implementation;

import com.purohitdarpan.puja.dto.PujaRequest;
import com.purohitdarpan.puja.dto.PujaResponse;
import com.purohitdarpan.puja.entity.Puja;
import com.purohitdarpan.puja.repository.PujaRepository;
import com.purohitdarpan.puja.service.FileStorageService;
import com.purohitdarpan.puja.service.PujaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PujaServiceImplementation implements PujaService {
    private final PujaRepository pujaRepository;

    private final FileStorageService fileStorageService; // Inject your storage service

    @Override
    public PujaResponse createPujaWithResources(PujaRequest request, MultipartFile book) throws IOException {
        String bookPath = null;
        if (book != null && !book.isEmpty()) {
            bookPath = fileStorageService.saveFile(book);
        }

        Puja puja = Puja.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .category(request.getCategory())
                .ebookPath(bookPath)
                .videoUrls(request.getVideoUrls())
                .createdAt(LocalDateTime.now())
                .build();

        Puja saved = pujaRepository.save(puja);
        return mapToResponse(saved);
    }

    @Override
    public List<PujaResponse> getAllPujas() {
        return pujaRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PujaResponse getPujaById(Long id) {
        Puja puja = pujaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Puja not found"));
        return mapToResponse(puja);
    }

    @Override
    public void deletePuja(Long id) {
        pujaRepository.deleteById(id);
    }

    private PujaResponse mapToResponse(Puja puja) {
        return PujaResponse.builder()
                .id(puja.getId())
                .name(puja.getName())
                .description(puja.getDescription())
                .price(puja.getPrice())
                .category(puja.getCategory())
                .videoUrls(puja.getVideoUrls()) // Return list of links
                .build();
    }
}
