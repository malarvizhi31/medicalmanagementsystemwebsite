package com.medical.system.repository;

import com.medical.system.entity.Appointment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepository extends MongoRepository<Appointment, String> {

    // Find all appointments for a patient, sorted by date (newest first)
    List<Appointment> findByPatientIdOrderByAppointmentDateDesc(String patientId);

    // Optional: get all appointments for a patient (unsorted)
    List<Appointment> findByPatientId(String patientId);
}
