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

    @Test
    @DisplayName("RES-003 | Rechazar nombre de cliente inválido")
    void shouldRejectInvalidClientName() {

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Reserva(
                        "123",
                        "Ana",
                        LocalDate.now().plusDays(1)
                )
        );

        assertEquals(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                exception.getMessage()
        );
    }

    @Test
    @DisplayName("RES-004 | Rechazar fecha de reserva inválida")
    void shouldRejectInvalidReservationDate() {

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Reserva(
                        "123",
                        "Carlos",
                        LocalDate.now()
                )
        );

        assertEquals(
                "Debe ingresar una fecha valida",
                exception.getMessage()
        );
    }

    @Test
    @DisplayName("RES-005 | Crear reserva con datos válidos")
    void shouldCreateReservationWithValidData() {

        Reserva reserva = new Reserva(
                "123",
                "Carlos",
                LocalDate.now().plusDays(1)
        );

        assertEquals("123", reserva.getNumeroHabitacion());
        assertEquals("Carlos", reserva.getNombreCliente());
        assertEquals(
                LocalDate.now().plusDays(1),
                reserva.getFechaReserva()
        );
    }
}
