package com.espe.meditrackespe.service;

import com.example.meditrack.model.Appointment;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.List;

@Service
public class AppointmentService {

    public Flux<Appointment> getValidAppointments() {
        return Flux.just(
                        new Appointment("A1", "Samantha", "Cardiología", 50.0, List.of("sam@test.com")),
                        new Appointment("A2", "Darwin", "Pediatría", 40.0, List.of("darwin@test.com")),
                        new Appointment("A3", "Ana", "Dermatología", 60.0, List.of("ana@test.com")),
                        new Appointment("I1", "Invalido 1", "General", 0.0, List.of("error@test.com")), // costUsd = 0
                        new Appointment("I2", "Invalido 2", "General", 30.0, List.of()) // email vacío
                )
                // .filter: Se usa para dejar pasar solo citas que cumplen la regla de negocio
                .filter(app -> app.getCostUsd() > 0 && !app.getNotifyEmails().isEmpty())
                // .map: Se usa para transformar los datos, en este caso la especialidad a mayúsculas
                .map(app -> new Appointment(app.getId(), app.getPatientName(),
                        app.getSpecialty().toUpperCase(), app.getCostUsd(), app.getNotifyEmails()))
                // .defaultIfEmpty: Si después de filtrar no queda nada, emite este valor por defecto
                .defaultIfEmpty(new Appointment("0", "N/A", "N/A", 0.0, List.of("admin@meditrack.com")));
    }

    public Mono<Appointment> findById(String id) {
        return getValidAppointments()
                .filter(app -> app.getId().equals(id))
                .next() // Toma el primero que coincida
                .switchIfEmpty(Mono.error(new RuntimeException("Cita no encontrada con ID: " + id)));
    }
}