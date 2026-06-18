package com.comentarios.comentarios.GraphQL;

import com.comentarios.comentarios.Entity.Comentario;
import com.comentarios.comentarios.Repository.ComentarioRepositorio;
import com.comentarios.comentarios.Service.Comentarios;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

@Controller
public class MutationResolver {

    private final Comentarios comentarios;
    private final ComentarioRepositorio comentarioRepositorio;

    public MutationResolver(Comentarios comentarios, ComentarioRepositorio comentarioRepositorio) {
        this.comentarios = comentarios;
        this.comentarioRepositorio = comentarioRepositorio;
    }
    @MutationMapping
    public Comentario crearComentario(
            @Argument(name = "nombreUsuario") String nombreUsuario,
            @Argument(name = "contrasena") String contrasena,
            @Argument(name = "nombreHotel") String nombreHotel,
            @Argument(name = "reservaId") Integer reservaId,
            @Argument(name = "puntuacion") Double puntuacion,
            @Argument(name = "comentario") String comentario
    ) {
        nombreUsuario = nombreUsuario.trim();
        contrasena = contrasena.trim();
        nombreHotel = nombreHotel.trim();

        Integer usuarioId = comentarios.obtenerIdUsuario(nombreUsuario, contrasena);
        Integer hotelId = comentarios.obtenerIdHotel(nombreHotel, nombreUsuario, contrasena);

        System.out.println(">>> usuarioId = " + usuarioId);
        System.out.println(">>> hotelId   = " + hotelId);
        boolean ok = comentarios.checkReserva(usuarioId, hotelId, reservaId);
        System.out.println(">>> checkReserva = " + ok);
        if (!ok) {
            throw new RuntimeException("La reserva no pertenece al usuario o al hotel");
        }
        return comentarios.crearComentario(
                usuarioId,
                hotelId,
                reservaId,
                puntuacion,
                comentario
        );
    }

    @MutationMapping
    public String eliminarComentarios() {
        return comentarios.eliminarComentarios();
    }

    @MutationMapping
    public String eliminarComentarioDeUsuario(
            @Argument(name = "nombreUsuario") String nombreUsuario,
            @Argument(name = "contrasena") String contrasena,
            @Argument(name = "comentarioId") String comentarioId
    ) {
        return comentarios.eliminarComentarioDeUsuario(
                nombreUsuario.trim(),
                contrasena.trim(),
                comentarioId.trim()
        );
    }

}