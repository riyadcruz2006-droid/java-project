package com.javaproject.repository;

import com.javaproject.model.Interaction;
import com.javaproject.model.InteractionId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InteractionRepository extends JpaRepository<Interaction, InteractionId> {

    Optional<Interaction> findFirstByMedicine1IgnoreCaseAndMedicine2IgnoreCase(
        String medicine1, String medicine2);

    Optional<Interaction> findFirstByMedicine2IgnoreCaseAndMedicine1IgnoreCase(
        String medicine1, String medicine2);

    List<Interaction> findByMedicine1ContainingIgnoreCaseAndMedicine2ContainingIgnoreCase(
        String medicine1, String medicine2);
}