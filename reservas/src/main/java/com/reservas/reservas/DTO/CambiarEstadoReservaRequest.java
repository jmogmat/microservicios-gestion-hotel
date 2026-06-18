package com.reservas.reservas.DTO;

import lombok.Data;

@Data
public class CambiarEstadoReservaRequest {
    private UsuarioLoginDTO login;
    private int reserva_id;
    private String estado;
}
