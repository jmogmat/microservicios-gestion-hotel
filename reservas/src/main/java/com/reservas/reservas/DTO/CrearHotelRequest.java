package com.reservas.reservas.DTO;

import lombok.Data;

@Data
public class CrearHotelRequest {

    private HotelDTO hotel;
    private UsuarioLoginDTO login;
}
