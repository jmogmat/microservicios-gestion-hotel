package com.reservas.reservas.DTO;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class HabitacionDTO {
    private int habitacion_id;
    private String tipo;
    private int hotel_id;
    private BigDecimal precio;
    private Boolean disponible;
    private int numero_habitacion;
}
