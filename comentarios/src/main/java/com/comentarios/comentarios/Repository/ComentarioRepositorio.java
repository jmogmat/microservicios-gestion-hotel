package com.comentarios.comentarios.Repository;

import com.comentarios.comentarios.Entity.Comentario;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ComentarioRepositorio extends MongoRepository<Comentario, String> {

    List<Comentario> findByHotelId(Integer hotelId);

    List<Comentario> findByUsuarioId(Integer usuarioId);

    Optional<Comentario> findByUsuarioIdAndHotelIdAndReservaId(Integer usuarioId, Integer hotelId, Integer reservaId);

    Optional<Comentario> findByUsuarioIdAndReservaId(Integer usuarioId, Integer reservaId);

    @Query("{ 'usuarioId': ?0, 'reservaId': ?1 }")
    Optional<Comentario> buscarPorUsuarioYReserva(Integer usuarioId, Integer reservaId);


}
