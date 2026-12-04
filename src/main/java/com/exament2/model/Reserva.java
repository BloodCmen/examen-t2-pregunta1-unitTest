
package com.exament2.model;

import java.time.LocalDate;

public class Reserva {

    private String numeroHabitacion;
    private String nombreCliente;
    private LocalDate fechaReserva;

    public Reserva(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        validarCampos(numeroHabitacion, nombreCliente, fechaReserva);
        validarNumeroHabitacion(numeroHabitacion);
        validarNombreCliente(nombreCliente);
        validarFechaReserva(fechaReserva);

        this.numeroHabitacion = numeroHabitacion;
        this.nombreCliente = nombreCliente;
        this.fechaReserva = fechaReserva;
    }

    private void validarCampos(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (numeroHabitacion == null || numeroHabitacion.isBlank()
                || nombreCliente == null || nombreCliente.isBlank()
                || fechaReserva == null) {
            throw new IllegalArgumentException(
                    "Debe ingresar los datos requeridos"
            );
        }
    }

    private void validarNumeroHabitacion(String numeroHabitacion) {
        if (!numeroHabitacion.matches("[1-3][0-9]{2}")) {
            throw new IllegalArgumentException(
                    "Ingrese una habitación valida"
            );
        }
    }

    private void validarNombreCliente(String nombreCliente) {
        if (!nombreCliente.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]{4,}")) {
            throw new IllegalArgumentException(
                    "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres"
            );
        }
    }

    private void validarFechaReserva(LocalDate fechaReserva) {
        if (!fechaReserva.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Debe ingresar una fecha valida"
            );
        }
    }

    public String getNumeroHabitacion() {
        return numeroHabitacion;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }
}
