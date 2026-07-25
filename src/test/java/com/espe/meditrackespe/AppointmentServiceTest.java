
package com.espe.meditrackespe;

import com.espe.meditrackespe.model.Appointment;
import com.espe.meditrackespe.service.AppointmentService;
import org.junit.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

public class AppointmentServiceTest {

    private final AppointmentService service = new AppointmentService();

    @Test
    public void getValidAppointments_debeEmitirSoloLasTresValidas() {
        // Act
        Flux<Appointment> flujo = service.getValidAppointments();

        // Assert
        StepVerifier.create(flujo)
                .expectNextCount(3)
                .verifyComplete();
    }

    @Test
    public void findById_idInexistente_debeTerminarEnError() {
        // Act & Assert
        StepVerifier.create(service.findById("ID-ERROR"))
                .expectError(RuntimeException.class)
                .verify();
    }
}