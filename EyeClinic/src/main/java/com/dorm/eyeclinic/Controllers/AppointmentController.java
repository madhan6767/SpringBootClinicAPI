package com.dorm.eyeclinic.Controllers;

import com.dorm.eyeclinic.Entity.Appointment;
import com.dorm.eyeclinic.Services.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentServices;

    @GetMapping("/api/v1/appointments")
    public List<Appointment> getAllAppointments() {
        return appointmentServices.getAllAppointments();
    }

    @GetMapping("/api/v1/appointments/{id}")
    public Appointment getAppointmentById(@PathVariable int id) {
        return appointmentServices.getAppointmentById(id);
    }

    @PostMapping("/api/v1/appointments")
    public Appointment postAppointment(@RequestBody Appointment appointment) {
        return appointmentServices.postAppointment(appointment);
    }

    @PutMapping("/api/v1/appointments/{id}")
    public Appointment putAppointment(@PathVariable int id ,@RequestBody Appointment appointment) {
        return  appointmentServices.putAppointment(id, appointment);
    }

    @DeleteMapping("/api/v1/appointments/{id}")
    public String deleteAppointmentById(@PathVariable int id) {
        return  appointmentServices.deleteAppointment(id);
    }

}