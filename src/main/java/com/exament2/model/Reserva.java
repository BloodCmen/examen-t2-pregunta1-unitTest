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
