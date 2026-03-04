package com.purohitdarpan.puja.service;

import com.purohitdarpan.puja.dto.PujaRequest;
import com.purohitdarpan.puja.dto.PujaResponse;

import java.util.List;

public interface PujaService {
    PujaResponse createPuja(PujaRequest request);

    List<PujaResponse> getAllPujas();

    PujaResponse getPujaById(Long id);

    void deletePuja(Long id);
}
