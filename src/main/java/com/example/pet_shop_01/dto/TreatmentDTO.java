package com.example.pet_shop_01.dto;

import java.sql.Timestamp;

public class TreatmentDTO {
    private String treatmentId;
    private String petId;
    private String treatmentType;
    private String description;
    private String veterinarianName;
    private Timestamp dateCreated;

    public TreatmentDTO() {}

    public TreatmentDTO(String treatmentId, String petId, String treatmentType, String description, String veterinarianName, Timestamp dateCreated) {
        this.treatmentId = treatmentId;
        this.petId = petId;
        this.treatmentType = treatmentType;
        this.description = description;
        this.veterinarianName = veterinarianName;
        this.dateCreated = dateCreated;
    }

    // Getters and setters
    public String getTreatmentId() { return treatmentId; }
    public void setTreatmentId(String treatmentId) { this.treatmentId = treatmentId; }

    public String getPetId() { return petId; }
    public void setPetId(String petId) { this.petId = petId; }

    public String getTreatmentType() { return treatmentType; }
    public void setTreatmentType(String treatmentType) { this.treatmentType = treatmentType; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getVeterinarianName() { return veterinarianName; }
    public void setVeterinarianName(String veterinarianName) { this.veterinarianName = veterinarianName; }

    public Timestamp getDateCreated() { return dateCreated; }
    public void setDateCreated(Timestamp dateCreated) { this.dateCreated = dateCreated; }
}
