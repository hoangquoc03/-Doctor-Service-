package org.example.doctorservice.controller;


import org.example.doctorservice.dto.DoctorResponse;
import org.example.doctorservice.service.DoctorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {

    private final DoctorService service;

    public DoctorController(DoctorService service) {
        this.service = service;
    }

    @GetMapping
    public List<DoctorResponse> getDoctors() {
        return service.getAllDoctors();
    }
}