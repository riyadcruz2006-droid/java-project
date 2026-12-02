package com.javaproject.controller;

import com.javaproject.model.Interaction;
import com.javaproject.model.InteractionId;
import com.javaproject.repository.InteractionRepository;

import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

@RestController
@RequestMapping("/api/interactions")
public class InteractionController {

    private final InteractionRepository repository;

    public InteractionController(InteractionRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/medicines")
    public List<String> getMedicineNames() {
        return repository.findAll().stream()
            .flatMap(interaction -> Stream.of(
                interaction.getMedicine1(),
                interaction.getMedicine2()))
            .filter(Objects::nonNull)
            .map(name -> name.trim())
            .filter(name -> !name.isEmpty())
            .distinct()
            .sorted(String.CASE_INSENSITIVE_ORDER)
            .toList();
    }

    @PostMapping("/check")
    public Map<String, Object> checkInteraction(
            @RequestBody Map<String, String> request) {

        String medicine1 = normalize(request.get("medicine1"));
        String medicine2 = normalize(request.get("medicine2"));

        if (medicine1.isEmpty() || medicine2.isEmpty()) {
            return Map.of(
                "risk", "invalid",
                "combinedToxicityLevel", "unknown",
                "sourceWarning", "Please enter both medicine names.",
                "interaction", "Please enter both medicine names.",
                "sideEffects", List.of(),
                "recommendation", "Both fields are required."
            );
        }

        Optional<Interaction> match =
            repository.findFirstByMedicine1IgnoreCaseAndMedicine2IgnoreCase(medicine1, medicine2);

        if (match.isEmpty()) {
            match = repository.findFirstByMedicine2IgnoreCaseAndMedicine1IgnoreCase(
                medicine1, medicine2);
        }

        Map<InteractionId, Interaction> partialMatches = new LinkedHashMap<>();
        if (match.isEmpty()) {
            addPartialMatches(partialMatches, medicine1, medicine2);
            addPartialMatches(partialMatches, medicine2, medicine1);

            if (partialMatches.size() == 1) {
                match = Optional.of(partialMatches.values().iterator().next());
            } else if (partialMatches.size() > 1) {
                String warning = "More than one database entry matches these names. " +
                    "Use the full medicine names to avoid an ambiguous result.";
                return Map.of(
                    "risk", "unknown",
                    "combinedToxicityLevel", "unknown",
                    "sourceWarning", warning,
                    "interaction", warning,
                    "sideEffects", List.of(),
                    "recommendation", "Please use the full medicine names or consult a doctor or pharmacist."
                );
            }
        }

        if (match.isEmpty()) {
            String warning = "No verified interaction information is available for " +
                medicine1 + " and " + medicine2 + ".";
            return Map.of(
                "risk", "unknown",
                "combinedToxicityLevel", "unknown",
                "sourceWarning", warning,
                "interaction", warning,
                "sideEffects", List.of(),
                "recommendation", "Please consult a doctor or pharmacist."
            );
        }

        Interaction interaction = match.get();
        String toxicityLevel = interaction.getCombinedToxicityLevel();
        if (toxicityLevel == null || toxicityLevel.isBlank()) {
            toxicityLevel = "unknown";
        } else {
            toxicityLevel = toxicityLevel.trim();
        }
        String risk = classifyRisk(toxicityLevel);
        String sourceWarning = interaction.getSourceWarning() == null
            ? "No source warning is available."
            : interaction.getSourceWarning().trim();
        List<String> sideEffects = interaction.getSideEffects() == null
            ? List.of()
            : Arrays.stream(interaction.getSideEffects().split(","))
                .map(value -> value.trim())
                .filter(value -> !value.isEmpty())
                .toList();

        return Map.of(
            "risk", risk,
            "medicine1", interaction.getMedicine1(),
            "medicine2", interaction.getMedicine2(),
            "combinedToxicityLevel", toxicityLevel,
            "sourceWarning", sourceWarning,
            "interaction", sourceWarning,
            "sideEffects", sideEffects,
            "recommendation", "Avoid this combination without specialist approval. Consult a doctor or pharmacist."
        );
    }

    private void addPartialMatches(
            Map<InteractionId, Interaction> matches,
            String medicine1,
            String medicine2) {
        repository.findByMedicine1ContainingIgnoreCaseAndMedicine2ContainingIgnoreCase(
                medicine1, medicine2)
            .forEach(interaction -> matches.put(
                new InteractionId(interaction.getMedicine1(), interaction.getMedicine2()),
                interaction));
    }

    private String classifyRisk(String level) {
        if (level == null) {
            return "unknown";
        }

        String normalized = level.trim().toLowerCase();
        if (normalized.contains("high")) {
            return "dangerous";
        }
        if (normalized.contains("moderate") || normalized.contains("medium")) {
            return "moderate";
        }
        if (normalized.contains("low") || normalized.contains("safe")) {
            return "safe";
        }
        return "unknown";
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim();
    }
}