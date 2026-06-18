package com.reservas.reservas.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Habitacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "habitacion_id")
    private int habitacionId;
    private String tipo;
    @Column(name = "hotel_id")
    private int hotelId;
    private BigDecimal precio;
    private Boolean disponible;
    @Column(name = "numero_habitacion")
    private int numeroHabitacion;
}
