package com.exament2.model;

import java.time.LocalDate;

public class Reserva {

    private String numeroHabitacion;
    private String nombreCliente;
    private LocalDate fechaReserva;

    public Reserva(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (numeroHabitacion == null || numeroHabitacion.isBlank() ||
                nombreCliente == null || nombreCliente.isBlank() ||
                fechaReserva == null) {

            throw new IllegalArgumentException(
                    "Debe ingresar los datos requeridos"
            );
        }
        if (!numeroHabitacion.matches("[1-3][0-9]{2}")) {
            throw new IllegalArgumentException(
                    "Ingrese una habitación valida"
            );
        }

        if (!nombreCliente.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]{4,}")) {
            throw new IllegalArgumentException(
                    "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres"
            );
        }
        if (!fechaReserva.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Debe ingresar una fecha valida"
            );
        }

        this.numeroHabitacion = numeroHabitacion;
        this.nombreCliente = nombreCliente;
        this.fechaReserva = fechaReserva;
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
