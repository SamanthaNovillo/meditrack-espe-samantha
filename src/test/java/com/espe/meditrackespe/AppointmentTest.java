package com.espe.meditrackespe;

import com.espe.meditrackespe.model.Appointment;
import org.junit.Assert;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;

public class AppointmentTest {

    @Test
    public void getters_datosValidos_debenRetornarValoresConstructor() {
        // Arrange
        List<String> emails = List.of("test@espe.edu.ec");
        // Act
        Appointment app = new Appointment("A1", "Sami", "Cardio", 50.0, emails);
        // Assert
        Assert.assertEquals("A1", app.getId());
        Assert.assertEquals("Sami", app.getPatientName());
    }

    @Test
    public void getNotifyEmails_modificarListaOriginal_debeMantenerCopiaDefensiva() {
        // Arrange
        List<String> listaOriginal = new ArrayList<>();
        listaOriginal.add("samantha@espe.edu.ec");
        Appointment app = new Appointment("1", "Sami", "Medicina", 10.0, listaOriginal);

        // Act
        listaOriginal.add("hacker@espe.edu.ec");

        // Assert
        Assert.assertEquals("El tamaño interno no debe cambiar", 1, app.getNotifyEmails().size());
        Assert.assertNotSame("La lista debe ser una instancia diferente", listaOriginal, app.getNotifyEmails());
    }
}