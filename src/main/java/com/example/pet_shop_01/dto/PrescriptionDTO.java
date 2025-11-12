package com.example.pet_shop_01.dto;

import javafx.beans.property.*;

import java.sql.Timestamp;
import java.time.LocalDate;

public class PrescriptionDTO {
    private final StringProperty prescriptionId;
    private final StringProperty petId;
    private final StringProperty doctorName;
    private final ObjectProperty<LocalDate> prescriptionDate;
    private final StringProperty notes;
    private final ObjectProperty<Timestamp> createdAt;

    public PrescriptionDTO(String prescriptionId, String petId, String doctorName, LocalDate prescriptionDate, String notes, Timestamp createdAt) {
        this.prescriptionId = new SimpleStringProperty(prescriptionId);
        this.petId = new SimpleStringProperty(petId);
        this.doctorName = new SimpleStringProperty(doctorName);
        this.prescriptionDate = new SimpleObjectProperty<>(prescriptionDate);
        this.notes = new SimpleStringProperty(notes);
        this.createdAt = new SimpleObjectProperty<>(createdAt);
    }

    // Getters
    public String getPrescriptionId() { return prescriptionId.get(); }
    public String getPetId() { return petId.get(); }
    public String getDoctorName() { return doctorName.get(); }
    public LocalDate getPrescriptionDate() { return prescriptionDate.get(); }
    public String getNotes() { return notes.get(); }
    public Timestamp getCreatedAt() { return createdAt.get(); }

    // Property getters for TableView binding
    public StringProperty prescriptionIdProperty() { return prescriptionId; }
    public StringProperty petIdProperty() { return petId; }
    public StringProperty doctorNameProperty() { return doctorName; }
    public ObjectProperty<LocalDate> prescriptionDateProperty() { return prescriptionDate; }
    public StringProperty notesProperty() { return notes; }
    public ObjectProperty<Timestamp> createdAtProperty() { return createdAt; }

    // Setters if needed
    public void setPrescriptionId(String id) { this.prescriptionId.set(id); }
    public void setPetId(String id) { this.petId.set(id); }
    public void setDoctorName(String name) { this.doctorName.set(name); }
    public void setPrescriptionDate(LocalDate date) { this.prescriptionDate.set(date); }
    public void setNotes(String notes) { this.notes.set(notes); }
    public void setCreatedAt(Timestamp timestamp) { this.createdAt.set(timestamp); }
}
