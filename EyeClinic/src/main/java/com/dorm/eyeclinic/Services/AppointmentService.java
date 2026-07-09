package com.dorm.eyeclinic.Services;

import com.dorm.eyeclinic.Entity.Appointment;
import com.dorm.eyeclinic.Repository.AppointmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {
    @Autowired
    private AppointmentRepo appointmentrepo;

    public Appointment postAppointment(Appointment appointment){
        return appointmentrepo.save(appointment);
    }
    public List<Appointment> getAllAppointments(){
        return appointmentrepo.findAll();
    }
    public Appointment getAppointmentById(int id){
        return appointmentrepo.findById(id).orElse(null);
    }
    public Appointment putAppointment(int id, Appointment appointment){
        Appointment tempAppointment = appointmentrepo.findById(id).orElse(null);
        if(tempAppointment == null){
            return null;
        }
        tempAppointment.setCustName(appointment.getCustName());
        tempAppointment.setCustId(appointment.getCustId());
        tempAppointment.setCustAge(appointment.getCustAge());
        return appointmentrepo.save(tempAppointment);
    }
    public String deleteAppointment(int id){
        Appointment tempAppointment = appointmentrepo.findById(id).orElse(null);
        if(tempAppointment == null){
            return "Appointment NOT Found";
        }
        appointmentrepo.delete(tempAppointment);
        return "Appointment Deleted Successfully";
    }
}
