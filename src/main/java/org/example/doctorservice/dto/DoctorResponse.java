package org.example.doctorservice.dto;

public class DoctorResponse {

    private Long id;
    private String name;
    private String specialization;

    public DoctorResponse(Long id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }
}