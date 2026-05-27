package com.hms.appointment_service.controller;

import com.hms.appointment_service.model.Appointment;
import com.hms.appointment_service.repository.AppointmentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentRepository repo;

    public AppointmentController(AppointmentRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Appointment> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Appointment book(@RequestBody Appointment appointment) {
        appointment.setStatus("BOOKED");
        return repo.save(appointment);
    }

    @GetMapping("/{id}")
    public Appointment getOne(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    @DeleteMapping("/{id}")
    public void cancel(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
