
package com.exament2.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.function.Executable;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ReservaTest {

    @Test
    @DisplayName("RES-001 | Rechazar reserva con campos vacíos")
    void shouldRejectEmptyFields() {

        assertReservationError(
                "Debe ingresar los datos requeridos",
                () -> new Reserva("", "", null)
        );
    }

    @Test
    @DisplayName("RES-002 | Rechazar número de habitación inválido")
    void shouldRejectInvalidRoomNumber() {

        assertReservationError(
                "Ingrese una habitación valida",
                () -> new Reserva(
                        "456",
                        "Carlos",
                        LocalDate.now().plusDays(1)
                )
        );
    }

    @Test
    @DisplayName("RES-003 | Rechazar nombre de cliente inválido")
    void shouldRejectInvalidClientName() {

        assertReservationError(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                () -> new Reserva(
                        "123",
                        "Ana",
                        LocalDate.now().plusDays(1)
                )
        );
    }

    @Test
    @DisplayName("RES-004 | Rechazar fecha de reserva inválida")
    void shouldRejectInvalidReservationDate() {

        assertReservationError(
                "Debe ingresar una fecha valida",
                () -> new Reserva(
                        "123",
                        "Carlos",
                        LocalDate.now()
                )
        );
    }

    @Test
    @DisplayName("RES-005 | Crear reserva con datos válidos")
    void shouldCreateReservationWithValidData() {

        LocalDate fecha = LocalDate.now().plusDays(1);

        Reserva reserva = new Reserva("123", "Carlos", fecha);

        assertAll(
                () -> assertEquals("123", reserva.getNumeroHabitacion()),
                () -> assertEquals("Carlos", reserva.getNombreCliente()),
                () -> assertEquals(fecha, reserva.getFechaReserva())
        );
    }

    private void assertReservationError(String mensaje, Executable accion) {

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                accion
        );

        assertEquals(mensaje, exception.getMessage());
    }
}
