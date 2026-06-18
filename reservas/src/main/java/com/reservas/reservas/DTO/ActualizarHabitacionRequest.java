package com.reservas.reservas.DTO;

import lombok.Data;

@Data
public class ActualizarHabitacionRequest {
    private HabitacionDTO habitacion;
    private UsuarioLoginDTO login;
}
