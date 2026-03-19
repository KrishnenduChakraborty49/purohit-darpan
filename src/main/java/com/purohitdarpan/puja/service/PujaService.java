package com.purohitdarpan.puja.service;

import com.purohitdarpan.puja.dto.PujaRequest;
import com.purohitdarpan.puja.dto.PujaResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface PujaService {
    PujaResponse createPujaWithResources(PujaRequest request, MultipartFile book) throws IOException;

    List<PujaResponse> getAllPujas();

    PujaResponse getPujaById(Long id);

    void deletePuja(Long id);
}
