package com.purohitdarpan.puja.controller;

import com.purohitdarpan.puja.dto.PujaRequest;
import com.purohitdarpan.puja.dto.PujaResponse;
import com.purohitdarpan.puja.entity.Puja;
import com.purohitdarpan.puja.repository.PujaRepository;
import com.purohitdarpan.puja.service.FileStorageService;
import com.purohitdarpan.puja.service.PujaService;
import org.springframework.core.io.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@RestController
@RequestMapping("/api/puja")
@RequiredArgsConstructor
public class PujaController {
    private final PujaService pujaService;
    private final FileStorageService fileStorageService;
    private final PujaRepository pujaRepository;
    @PostMapping(value = "/create-with-resources", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<PujaResponse> createPuja(
            @RequestPart("puja") PujaRequest request,
            @RequestPart("book") MultipartFile book) throws IOException {

        return ResponseEntity.ok(pujaService.createPujaWithResources(request, book));
    }

    @GetMapping
    public ResponseEntity<List<PujaResponse>> getAllPujas() {
        return ResponseEntity.ok(pujaService.getAllPujas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PujaResponse> getPujaById(
            @PathVariable Long id) {

        return ResponseEntity.ok(pujaService.getPujaById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePuja(
            @PathVariable Long id) {

        pujaService.deletePuja(id);
        return ResponseEntity.ok("Puja deleted successfully");
    }
    @PostMapping("/upload/{id}")
    public ResponseEntity<String> uploadBook(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) throws IOException {

        Puja puja = pujaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Puja not found"));

        // ✅ Use absolute path
        String uploadDir = System.getProperty("user.dir") + "/uploads/puja-books/";

        File directory = new File(uploadDir);
        if (!directory.exists()) {
            directory.mkdirs();
        }

        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        String fullPath = uploadDir + fileName;

        file.transferTo(new File(fullPath));

        // Save RELATIVE path in DB (cleaner)
        puja.setEbookPath("uploads/puja-books/" + fileName);
        pujaRepository.save(puja);

        return ResponseEntity.ok("File uploaded successfully");
    }
    @GetMapping("/download/{id}")
    public ResponseEntity<Resource> downloadBook(@PathVariable Long id) throws IOException {

        Puja puja = pujaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Puja not found"));

        if (puja.getEbookPath() == null) {
            throw new RuntimeException("No ebook available for this Puja");
        }

        Path path = Paths.get(puja.getEbookPath());
        UrlResource resource = new UrlResource(path.toUri());

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + path.getFileName().toString() + "\"")
                .body((Resource) resource);
    }
}
