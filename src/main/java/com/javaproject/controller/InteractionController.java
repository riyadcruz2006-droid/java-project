package com.javaproject.controller;

import com.javaproject.model.Interaction;
import com.javaproject.repository.InteractionRepository;

import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/interactions")
public class InteractionController {

    private final InteractionRepository repository;

    public InteractionController(InteractionRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/check")
    public Map<String, Object> checkInteraction(
            @RequestBody Map<String, String> request) {

        String medicine1 = request.get("medicine1");
        String medicine2 = request.get("medicine2");

        return Map.of(
            "risk", "unknown",
            "interaction", "No verified interaction information is available yet.",
            "sideEffects", List.of(),
            "recommendation", "Please consult a doctor or pharmacist."
        );
    }
}