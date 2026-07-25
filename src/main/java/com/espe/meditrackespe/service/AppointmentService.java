package com.espe.meditrackespe.service;

import com.espe.meditrackespe.model.Appointment;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.List;

@Service
public class AppointmentService {

    public Flux<Appointment> getValidAppointments() {
        return Flux.just(
                        new Appointment("A1", "Samantha", "Cardiologia", 50.0, List.of("samantha@espe.edu.ec")),
                        new Appointment("A2", "Darwin", "Pediatria", 40.0, List.of("darwin@espe.edu.ec")),
                        new Appointment("A3", "Ana", "Dermatologia", 60.0, List.of("ana@espe.edu.ec")),
                        new Appointment("I1", "Invalido 1", "General", 0.0, List.of("error@test.com")),
                        new Appointment("I2", "Invalido 2", "General", 30.0, List.of())
                )
                .filter(app -> app.getCostUsd() > 0 && !app.getNotifyEmails().isEmpty())
                .map(app -> new Appointment(app.getId(), app.getPatientName(),
                        app.getSpecialty().toUpperCase(), app.getCostUsd(), app.getNotifyEmails()))
                .defaultIfEmpty(new Appointment("0", "Generico", "N/A", 0.0, List.of("admin@espe.edu.ec")));
    }

    public Mono<Appointment> findById(String id) {
        return getValidAppointments()
                .filter(app -> app.getId().equals(id))
                .next()
                .switchIfEmpty(Mono.error(new RuntimeException("No existe: " + id)));
    }
}