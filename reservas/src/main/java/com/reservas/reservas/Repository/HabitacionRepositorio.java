package com.reservas.reservas.Repository;

import com.reservas.reservas.Entity.Habitacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HabitacionRepositorio extends JpaRepository<Habitacion, Integer> {

    void deleteByHotelId(int hotelId);

}


