package com.reservas.reservas.DTO;

import lombok.Data;

@Data
public class ActualizarHotelRequest {

    private ActualizarHotelDTO hotel;
    private UsuarioLoginDTO login;
}
