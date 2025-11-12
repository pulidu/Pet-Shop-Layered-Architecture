package com.example.pet_shop_01.dto;

import java.sql.Timestamp;

public class EmployeeDTOAdd {
    private String employeeId;
    private String nic;
    private String email;
    private String address;
    private String jobRole;
    private String name;
    private String contact;
    private String gender;
    private Timestamp hireDate;

    public EmployeeDTOAdd(String employeeId, String nic, String email, String address, String jobRole,
                          String name, String contact, String gender, Timestamp hireDate) {
        this.employeeId = employeeId;
        this.nic = nic;
        this.email = email;
        this.address = address;
        this.jobRole = jobRole;
        this.name = name;
        this.contact = contact;
        this.gender = gender;
        this.hireDate = hireDate;
    }

    public EmployeeDTOAdd(String employeeId, String nic, String email, String address, String jobRole,
                          String name, String contact, String gender) {
        this(employeeId, nic, email, address, jobRole, name, contact, gender, null);
    }

    // Getters and setters
    public String getEmployeeId() { return employeeId; }
    public String getNic() { return nic; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
    public String getJobRole() { return jobRole; }
    public String getName() { return name; }
    public String getContact() { return contact; }
    public String getGender() { return gender; }
    public Timestamp getHireDate() { return hireDate; }

    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    public void setNic(String nic) { this.nic = nic; }
    public void setEmail(String email) { this.email = email; }
    public void setAddress(String address) { this.address = address; }
    public void setJobRole(String jobRole) { this.jobRole = jobRole; }
    public void setName(String name) { this.name = name; }
    public void setContact(String contact) { this.contact = contact; }
    public void setGender(String gender) { this.gender = gender; }
    public void setHireDate(Timestamp hireDate) { this.hireDate = hireDate; }
}
