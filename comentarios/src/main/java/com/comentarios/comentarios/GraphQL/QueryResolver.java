package com.comentarios.comentarios.GraphQL;

import com.comentarios.comentarios.DTO.ComentarioHotelDTO;
import com.comentarios.comentarios.Service.Comentarios;
import com.comentarios.comentarios.Entity.Comentario;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class QueryResolver {

    private final Comentarios comentarios;

    public QueryResolver(Comentarios comentarios) {
        this.comentarios = comentarios;
    }

    @QueryMapping
    public List<ComentarioHotelDTO> listarComentariosHotel(
            @Argument String nombreUsuario,
            @Argument String contrasena,
            @Argument String nombreHotel
    ) {
        return comentarios.listarComentariosHotel(
                nombreUsuario.trim(),
                contrasena.trim(),
                nombreHotel.trim()
        );
    }


    @QueryMapping
    public List<Comentario> listarComentariosUsuario(
            @Argument String nombreUsuario,
            @Argument String contrasena
    ) {
        return comentarios.listarComentariosUsuario(nombreUsuario, contrasena);
    }

    @QueryMapping
    public Comentario mostrarComentarioUsuarioReserva(
            @Argument String nombreUsuario,
            @Argument String contrasena,
            @Argument Integer reservaId
    ) {
        return comentarios.mostrarComentariosUsuarioReserva(
                nombreUsuario.trim(),
                contrasena.trim(),
                reservaId
        );
    }

    @QueryMapping
    public Double puntuacionMediaHotel(
            @Argument String nombreUsuario,
            @Argument String contrasena,
            @Argument String nombreHotel
    ) {
        return comentarios.puntuacionMediaHotel(
                nombreUsuario.trim(),
                contrasena.trim(),
                nombreHotel.trim()
        );
    }

    @QueryMapping
    public Double puntuacionesMediasUsuario(
            @Argument String nombreUsuario,
            @Argument String contrasena
    ) {
        return comentarios.puntuacionesMediasUsuario(
                nombreUsuario.trim(),
                contrasena.trim()
        );
    }

}
