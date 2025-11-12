package com.example.pet_shop_01.dto;

public class AppointmentDTO {
    private String appointmentId;
    private String customerId;
    private String petId;
    private String category;
    private String time;
    private String date;

    public AppointmentDTO() {
    }

    public AppointmentDTO(String appointmentId, String customerId, String petId, String category, String time, String date) {
        this.appointmentId = appointmentId;
        this.customerId = customerId;
        this.petId = petId;
        this.category = category;
        this.time = time;
        this.date = date;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getPetId() {
        return petId;
    }

    public void setPetId(String petId) {
        this.petId = petId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
