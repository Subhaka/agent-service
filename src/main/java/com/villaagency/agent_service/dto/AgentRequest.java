package com.villaagency.agent_service.dto;

public class AgentRequest {
    private String name;
    private String email;
    private String contactNumber;
    private String specialization;
    private Integer assignedPropertyCount;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public Integer getAssignedPropertyCount() {
        return assignedPropertyCount;
    }

    public void setAssignedPropertyCount(Integer assignedPropertyCount) {
        this.assignedPropertyCount = assignedPropertyCount;
    }

}
