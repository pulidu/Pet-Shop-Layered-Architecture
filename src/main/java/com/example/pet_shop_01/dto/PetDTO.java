package com.example.pet_shop_01.dto;

public class PetDTO {
    private String petId;  // formatted as P001, P002, etc.
    private String name;
    private String breed;
    private int age;
    private String customerId;

    public PetDTO() {}

    // Constructor without petId (for insert)
    public PetDTO(String name, String breed, int age, String customerId) {
        this.name = name;
        this.breed = breed;
        this.age = age;
        this.customerId = customerId;
    }

    // Constructor with petId (for fetch/update)
    public PetDTO(String petId, String name, String breed, int age, String customerId) {
        this.petId = petId;
        this.name = name;
        this.breed = breed;
        this.age = age;
        this.customerId = customerId;
    }

    public String getPetId() { return petId; }
    public void setPetId(String petId) { this.petId = petId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
}
