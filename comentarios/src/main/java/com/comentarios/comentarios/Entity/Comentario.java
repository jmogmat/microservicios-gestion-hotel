package com.comentarios.comentarios.Entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.Instant;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "comentarios")
public class Comentario {

    @Id
    private String id;

    private Integer usuarioId;

    private Integer hotelId;

    @Field("reservaId")
    private Integer reservaId;

    private Double puntuacion;

    private String comentario;

    private Instant fechaCreacion;

    private String nombreHotel;

    public String getNombreHotel() {
        return nombreHotel;
    }
}
