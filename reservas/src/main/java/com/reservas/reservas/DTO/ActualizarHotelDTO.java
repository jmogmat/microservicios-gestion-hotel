package com.reservas.reservas.DTO;

import lombok.Data;

@Data
public class ActualizarHotelDTO {
    private int hotel_id;
    private String nombre;
    private String direccion;
}
