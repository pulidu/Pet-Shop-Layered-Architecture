package com.example.pet_shop_01.dto;

public class SupplierDTOAdd {
    private String supplierId;
    private String category;
    private String supplierName;
    private String contactPerson;
    private String phoneNumber;
    private String email;
    private String address;

    // Constructor with ID
    public SupplierDTOAdd(String supplierId, String category, String supplierName, String contactPerson,
                          String phoneNumber, String email, String address) {
        this.supplierId = supplierId;
        this.category = category;
        this.supplierName = supplierName;
        this.contactPerson = contactPerson;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
    }

    // Constructor without ID (for adding, ID will be generated)
    public SupplierDTOAdd(String category, String supplierName, String contactPerson,
                          String phoneNumber, String email, String address) {
        this.category = category;
        this.supplierName = supplierName;
        this.contactPerson = contactPerson;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
    }

    // Getters and setters
    public String getSupplierId() {
        return supplierId;
    }
    public void setSupplierId(String supplierId) {
        this.supplierId = supplierId;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public String getSupplierName() {
        return supplierName;
    }
    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }
    public String getContactPerson() {
        return contactPerson;
    }
    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
}
