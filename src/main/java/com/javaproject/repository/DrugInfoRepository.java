package com.javaproject.repository;

import com.javaproject.model.DrugInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DrugInfoRepository extends JpaRepository<DrugInfo, Long> {

    Optional<DrugInfo> findByDrugNameIgnoreCase(String drugName);

}