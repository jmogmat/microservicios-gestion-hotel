package com.reservas.reservas.Service;

import com.reservas.reservas.DTO.ActualizarHotelDTO;
import com.reservas.reservas.DTO.HotelDTO;
import com.reservas.reservas.Entity.Hotel;
import com.reservas.reservas.Repository.HabitacionRepositorio;
import com.reservas.reservas.Repository.HotelRepositorio;
import org.springframework.stereotype.Service;

@Service
public class Hoteles {

    private final HotelRepositorio hotelRepositorio;
    private final HabitacionRepositorio habitacionRepositorio;

    public Hoteles(HotelRepositorio hotelRepositorio, HabitacionRepositorio habitacionRepositorio) {
        this.hotelRepositorio = hotelRepositorio;
        this.habitacionRepositorio = habitacionRepositorio;
    }

    public String crearHotel(HotelDTO dto) {

        Hotel hotel = Hotel.builder()
                .nombre(dto.getNombre())
                .direccion(dto.getDireccion())
                .build();

        hotelRepositorio.save(hotel);

        return "Hotel creado correctamente";
    }

    public String actualizarHotel(ActualizarHotelDTO dto) {

        if (!hotelRepositorio.existsById(dto.getHotel_id())) {
            return "El hotel con ID " + dto.getHotel_id() + " no existe";
        }
        Hotel hotel = hotelRepositorio.findById(dto.getHotel_id()).get();
        hotel.setNombre(dto.getNombre());
        hotel.setDireccion(dto.getDireccion());
        hotelRepositorio.save(hotel);
        return "Hotel actualizado correctamente";
    }

    public String eliminarHotel(int id) {

        if (!hotelRepositorio.existsById(id)) {
            return "El hotel con ID " + id + " no existe";
        }
        habitacionRepositorio.deleteByHotelId(id);

        hotelRepositorio.deleteById(id);

        return "Hotel y sus habitaciones eliminados correctamente";
    }

    public String obtenerIdPorNombre(String nombre) {

        Hotel hotel = hotelRepositorio.findByNombre(nombre);

        if (hotel == null) {
            return "No existe un hotel con nombre: " + nombre;
        }

        return "El ID del hotel '" + nombre + "' es: " + hotel.getHotel_id();
    }

    public String obtenerNombrePorId(int id) {

        return hotelRepositorio.findById(id)
                .map(hotel -> "El nombre del hotel con ID " + id + " es: " + hotel.getNombre())
                .orElse("No existe un hotel con ID: " + id);
    }




}
