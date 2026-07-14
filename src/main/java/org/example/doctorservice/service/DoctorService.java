package org.example.doctorservice.service;


import org.example.doctorservice.dto.DoctorResponse;
import org.example.doctorservice.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository repository;

    public DoctorService(DoctorRepository repository) {
        this.repository = repository;
    }

    public List<DoctorResponse> getAllDoctors() {

        return repository.findAll()
                .stream()
                .map(d -> new DoctorResponse(
                        d.getId(),
                        d.getName(),
                        d.getSpecialization()
                ))
                .toList();
    }
}