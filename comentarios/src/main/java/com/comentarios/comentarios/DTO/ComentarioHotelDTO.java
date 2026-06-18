package com.comentarios.comentarios.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ComentarioHotelDTO {
    private String nombreHotel;
    private Integer reservaId;
    private Double puntuacion;
    private String comentario;
}
