package com.exament2.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ReservaTest {

    @Test
    @DisplayName("RES-001 | Rechazar reserva con campos vacíos")
    void shouldRejectEmptyFields() {

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Reserva("", "", null)
        );

        assertEquals(
                "Debe ingresar los datos requeridos",
                exception.getMessage()
        );
    }

    @Test
    @DisplayName("RES-002 | Rechazar número de habitación inválido")
    void shouldRejectInvalidRoomNumber() {

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Reserva(
                        "456",
                        "Carlos",
                        LocalDate.now().plusDays(1)
                )
        );

        assertEquals(
                "Ingrese una habitación valida",
                exception.getMessage()
        );
    }
}
