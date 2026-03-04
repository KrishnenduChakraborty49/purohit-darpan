package com.purohitdarpan.puja.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class FileStorageService {
    private final String uploadDir = "uploads/puja-books/";

    public String saveFile(MultipartFile file) throws IOException {

        // 1️⃣ Create folder if not exists
        File directory = new File(uploadDir);
        if (!directory.exists()) {
            directory.mkdirs();
        }

        // 2️⃣ Create unique filename
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

        // 3️⃣ Create full path
        Path filePath = Paths.get(uploadDir, fileName);

        // 4️⃣ Copy file to folder
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // 5️⃣ Return saved path
        return filePath.toString();
    }
}
