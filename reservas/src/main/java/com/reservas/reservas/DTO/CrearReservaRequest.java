package com.reservas.reservas.DTO;

import lombok.Data;

import java.time.LocalDate;

@Data
public class CrearReservaRequest {

    private UsuarioLoginDTO login;

    private int habitacion_id;
    private LocalDate fecha_inicio;
    private LocalDate fecha_fin;
}
