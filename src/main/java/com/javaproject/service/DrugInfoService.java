
package com.javaproject.service;

import com.javaproject.model.DrugInfo;
import com.javaproject.repository.DrugInfoRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DrugInfoService {

    private final DrugInfoRepository repository;

    public DrugInfoService(DrugInfoRepository repository) {
        this.repository = repository;
    }

    public Optional<DrugInfo> getDrugInfo(String drugName) {
        return repository.findByDrugNameIgnoreCase(drugName);
    }
}
