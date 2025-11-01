package com.medical.system.repository;

import com.medical.system.entity.Patient;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PatientRepository extends MongoRepository<Patient, String> {

    // Find patient using patientCode (you already have this)
    Optional<Patient> findByPatientCode(String patientCode);

    // Count total patients (used for generating patientCode like P001, P002...)
    long count();
}
