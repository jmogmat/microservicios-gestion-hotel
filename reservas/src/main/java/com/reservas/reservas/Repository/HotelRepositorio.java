package com.reservas.reservas.Repository;

import com.reservas.reservas.Entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelRepositorio extends JpaRepository<Hotel, Integer> {
    Hotel findByNombre(String nombre);
}
