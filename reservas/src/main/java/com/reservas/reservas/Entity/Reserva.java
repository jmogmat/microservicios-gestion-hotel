package com.reservas.reservas.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Reserva {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int reserva_id;
    @Column(name = "usuario_id")
    private int usuarioId;
    @Column(name = "habitacion_id")
    private int habitacionId;

    private LocalDate fecha_inicio;

    private LocalDate fecha_fin;

    private String estado;


}
