package com.medical.system.controller;

import com.medical.system.entity.Patient;
import com.medical.system.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/patients")
public class PatientController {

    @Autowired
    private PatientRepository patientRepository;

    @PostMapping("/add")
    public Patient addPatient(@RequestBody Patient patient) {
        if (patient.getPatientCode() == null || patient.getPatientCode().isEmpty()) {
            long count = patientRepository.count() + 1;
            patient.setPatientCode("PAT" + String.format("%04d", count));
        }
        return patientRepository.save(patient);
    }

    @GetMapping("/view")
    public List<Patient> viewPatients() {
        System.out.println("🔍 Fetching all patients...");
        List<Patient> list = patientRepository.findAll();
        System.out.println("Found patients: " + list.size());
        return list;
    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable String id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found: " + id));
    }
}
