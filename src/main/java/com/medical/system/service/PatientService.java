package com.medical.system.service;

import com.medical.system.entity.Patient;
import com.medical.system.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    // ✅ Add a new patient (auto-generate code)
    public Patient addPatient(Patient patient) {
        if (patient.getPatientCode() == null || patient.getPatientCode().isEmpty()) {
            long count = patientRepository.count() + 1;
            patient.setPatientCode("PAT" + String.format("%04d", count));
        }
        return patientRepository.save(patient);
    }

    // ✅ View all patients
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // ✅ Get patient by ID
    public Optional<Patient> getPatientById(String id) {
        return patientRepository.findById(id);
    }

    // ✅ Delete patient by ID (optional, in case you want this later)
    public void deletePatient(String id) {
        patientRepository.deleteById(id);
    }

    // ✅ Update patient details
    public Patient updatePatient(String id, Patient updatedPatient) {
        Optional<Patient> existingPatientOpt = patientRepository.findById(id);
        if (existingPatientOpt.isPresent()) {
            Patient existingPatient = existingPatientOpt.get();
            existingPatient.setName(updatedPatient.getName());
            existingPatient.setAge(updatedPatient.getAge());
            existingPatient.setGender(updatedPatient.getGender());
            existingPatient.setContact(updatedPatient.getContact());
            existingPatient.setAddress(updatedPatient.getAddress());
            return patientRepository.save(existingPatient);
        } else {
            return null;
        }
    }
}
