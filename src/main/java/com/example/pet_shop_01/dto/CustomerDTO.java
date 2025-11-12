package com.example.pet_shop_01.dto;

import java.time.LocalDateTime;

public class CustomerDTO {
    private String id;
    private String name;
    private String email;
    private String phone;
    private String address;
    private String nic;
    private LocalDateTime dateCreated;


    public CustomerDTO(String name, String email, String phone, String address, String nic) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.nic = nic;
    }

    public CustomerDTO(String id, String name, String email, String phone, String address, String nic, LocalDateTime dateCreated) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.nic = nic;
        this.dateCreated = dateCreated;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getNic() { return nic; }
    public void setNic(String nic) { this.nic = nic; }
    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }
}