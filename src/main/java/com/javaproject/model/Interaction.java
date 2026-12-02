package com.javaproject.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@Table(name = "drug_interaction_table")
@IdClass(InteractionId.class)
public class Interaction {

    @Id
    @Column(name = "Medicine 1", columnDefinition = "TEXT")
    private String medicine1;

    @Id
    @Column(name = "Medicine 2", columnDefinition = "TEXT")
    private String medicine2;

    @Column(name = "Combined toxicity level", columnDefinition = "TEXT")
    private String combinedToxicityLevel;

    @Column(name = "Source warning", columnDefinition = "TEXT")
    private String sourceWarning;

    @Column(name = "Side effects when combined", columnDefinition = "TEXT")
    private String sideEffects;

    public Interaction() {
    }

    // Getters and Setters

    public String getMedicine1() {
        return medicine1;
    }

    public void setMedicine1(String medicine1) {
        this.medicine1 = medicine1;
    }

    public String getMedicine2() {
        return medicine2;
    }

    public void setMedicine2(String medicine2) {
        this.medicine2 = medicine2;
    }

    public String getCombinedToxicityLevel() {
        return combinedToxicityLevel;
    }

    public void setCombinedToxicityLevel(String combinedToxicityLevel) {
        this.combinedToxicityLevel = combinedToxicityLevel;
    }

    public String getSourceWarning() {
        return sourceWarning;
    }

    public void setSourceWarning(String sourceWarning) {
        this.sourceWarning = sourceWarning;
    }


    public String getSideEffects() {
        return sideEffects;
    }

    public void setSideEffects(String sideEffects) {
        this.sideEffects = sideEffects;
    }
}