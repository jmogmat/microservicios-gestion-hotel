package com.reservas.reservas.Service;

import com.reservas.reservas.DTO.HabitacionDTO;
import com.reservas.reservas.Entity.Habitacion;
import com.reservas.reservas.Repository.HabitacionRepositorio;
import com.reservas.reservas.Repository.HotelRepositorio;
import org.springframework.stereotype.Service;

@Service
public class Habitaciones {

    private HabitacionRepositorio habitacionRepositorio;
    private HotelRepositorio hotelRepositorio;

    public Habitaciones(HabitacionRepositorio habitacionRepositorio, HotelRepositorio hotelRepositorio) {
        this.habitacionRepositorio = habitacionRepositorio;
        this.hotelRepositorio = hotelRepositorio;
    }

    public String crearHabitacion(HabitacionDTO dto) {

        Habitacion habitacion = Habitacion.builder()
                .numeroHabitacion(dto.getNumero_habitacion())
                .tipo(dto.getTipo())
                .precio(dto.getPrecio())
                .hotelId(dto.getHotel_id())
                .disponible(true)
                .build();
        habitacionRepositorio.save(habitacion);

        return "Habitación creada correctamente";
    }

    public String actualizarHabitacion(HabitacionDTO dto) {

        if (!habitacionRepositorio.existsById(dto.getHabitacion_id())) {
            return "La habitación con ID " + dto.getHabitacion_id() + " no existe";
        }

        if (!hotelRepositorio.existsById(dto.getHotel_id())) {
            return "El hotel con ID " + dto.getHotel_id() + " no existe";
        }

        Habitacion habitacion = habitacionRepositorio.findById(dto.getHabitacion_id()).get();
        habitacion.setNumeroHabitacion(dto.getNumero_habitacion());
        habitacion.setTipo(dto.getTipo());
        habitacion.setPrecio(dto.getPrecio());
        habitacion.setHotelId(dto.getHotel_id());
        habitacion.setDisponible(dto.getDisponible());
        habitacionRepositorio.save(habitacion);

        return "Habitación actualizada correctamente";
    }


    public String eliminarHabitacion(int id) {

        if (!habitacionRepositorio.existsById(id)) {
            return "La habitación con ID " + id + " no existe";
        }
        habitacionRepositorio.deleteById(id);
        return "Habitación eliminada correctamente";
    }


}
