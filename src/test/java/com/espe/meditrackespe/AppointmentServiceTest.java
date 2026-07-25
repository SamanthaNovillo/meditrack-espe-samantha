
package com.espe.meditrackespe;
import com.example.meditrack.service.AppointmentService;
import org.junit.Test;
import reactor.test.StepVerifier;

public class AppointmentServiceTest {
    private final AppointmentService service = new AppointmentService();

    @Test
    public void getValidAppointments_debeEmitirSoloLasTresValidas() {
        StepVerifier.create(service.getValidAppointments())
                .expectNextCount(3)
                .verifyComplete();
    }

    @Test
    public void findById_idInexistente_debeLanzarError() {
        StepVerifier.create(service.findById("ID-FALSO"))
                .expectError(RuntimeException.class)
                .verify();
    }
}