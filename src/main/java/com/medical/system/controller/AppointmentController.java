package com.medical.system.controller;

import com.medical.system.entity.Appointment;
import com.medical.system.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping("/register/{patientId}")
    public Appointment registerAppointment(@RequestBody Appointment appointment,
                                           @PathVariable String patientId) {
        return appointmentService.addAppointment(appointment, patientId);
    }

    @GetMapping("/view")
    public List<Appointment> viewAppointments() {
        return appointmentService.getAllAppointments();
    }

    @GetMapping("/patient/{patientId}")
    public List<Appointment> getAppointmentsByPatient(@PathVariable String patientId) {
        return appointmentService.getAppointmentsByPatientId(patientId);
    }
}
