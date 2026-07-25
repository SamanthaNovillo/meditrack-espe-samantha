package com.espe.meditrackespe;

import com.example.meditrack.model.Appointment;
import org.junit.Assert;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;

public class AppointmentTest {
    @Test
    public void appointment_copiaDefensiva_debeMantenerInmutabilidad() {
        // Arrange
        List<String> emails = new ArrayList<>();
        emails.add("test@mail.com");
        Appointment app = new Appointment("1", "Paciente", "Medicina", 10.0, emails);

        // Act
        emails.add("hack@mail.com"); // Modificamos la lista original

        // Assert
        Assert.assertEquals(1, app.getNotifyEmails().size()); // No debe haber cambiado
        Assert.assertNotSame(emails, app.getNotifyEmails()); // Deben ser objetos distintos
    }
}
