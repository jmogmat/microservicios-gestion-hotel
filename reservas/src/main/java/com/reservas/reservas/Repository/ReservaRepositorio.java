package com.reservas.reservas.Repository;

import com.reservas.reservas.Entity.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservaRepositorio extends JpaRepository<Reserva, Integer> {
    List<Reserva> findByUsuarioId(int usuarioId);
    List<Reserva> findByEstado(String estado);

}
