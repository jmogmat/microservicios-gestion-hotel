package com.reservas.reservas.Service;

import com.reservas.reservas.DTO.*;
import com.reservas.reservas.Entity.Habitacion;
import com.reservas.reservas.Entity.Hotel;
import com.reservas.reservas.Entity.Reserva;
import com.reservas.reservas.Repository.HabitacionRepositorio;
import com.reservas.reservas.Repository.HotelRepositorio;
import com.reservas.reservas.Repository.ReservaRepositorio;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class Reservas {

    private final RestTemplate restTemplate;
    private final HotelRepositorio hotelRepositorio;
    private HabitacionRepositorio habitacionRepositorio;
    private ReservaRepositorio reservaRepositorio;


    public Reservas(
            RestTemplate restTemplate,
            HotelRepositorio hotelRepositorio,
            HabitacionRepositorio habitacionRepositorio,
            ReservaRepositorio reservaRepositorio

    ) {
        this.restTemplate = restTemplate;
        this.hotelRepositorio = hotelRepositorio;
        this.habitacionRepositorio = habitacionRepositorio;
        this.reservaRepositorio = reservaRepositorio;
    }

    public boolean validarUsuario(UsuarioLoginDTO dto) {
        String url = "http://localhost:8502/validar";
        Boolean respuesta = restTemplate.postForObject(url, dto, Boolean.class);
        return respuesta != null && respuesta;
    }


    public String crearReserva(CrearReservaRequest request) {

        Habitacion habitacion = habitacionRepositorio.findById(request.getHabitacion_id())
                .orElse(null);

        if (habitacion == null) {
            return "La habitación con ID " + request.getHabitacion_id() + " no existe";
        }

        if (!habitacion.getDisponible()) {
            return "La habitación no está disponible";
        }
        Integer usuarioId = obtenerIdUsuario(request.getLogin());
        if (usuarioId == null) {
            return "Usuario o contraseña incorrectos";
        }
        Reserva reserva = Reserva.builder()
                .habitacionId(request.getHabitacion_id())
                .usuarioId(usuarioId)
                .fecha_inicio(request.getFecha_inicio())
                .fecha_fin(request.getFecha_fin())
                .estado("Pendiente")
                .build();

        reservaRepositorio.save(reserva);
        habitacion.setDisponible(false);
        habitacionRepositorio.save(habitacion);
        return "Reserva creada correctamente con ID: " + reserva.getReserva_id();
    }



    public String cambiarEstado(CambiarEstadoReservaRequest request) {

        Reserva reserva = reservaRepositorio.findById(request.getReserva_id())
                .orElse(null);
        if (reserva == null) {
            return "La reserva con ID " + request.getReserva_id() + " no existe";
        }
        reserva.setEstado(request.getEstado());
        reservaRepositorio.save(reserva);
        return "Estado de la reserva actualizado correctamente";
    }

    public Object listarReservasUsuario(ListarReservasUsuarioRequest request) {
        if (!validarUsuario(request.getLogin())) {
            return "Usuario o contraseña incorrectos";
        }
        Integer usuarioId = obtenerIdUsuario(request.getLogin());

        if (usuarioId == null) {
            return "No existe un usuario con ese nombre.";
        }
        List<Reserva> reservas = reservaRepositorio.findByUsuarioId(usuarioId);
        List<Map<String, Object>> resultado = new ArrayList<>();
        for (Reserva r : reservas) {
            Map<String, Object> item = new HashMap<>();
            item.put("habitacion_id", r.getHabitacionId());
            item.put("fecha_inicio", r.getFecha_inicio());
            item.put("fecha_fin", r.getFecha_fin());
            resultado.add(item);
        }

        return resultado;
    }



    public Integer obtenerIdUsuario(UsuarioLoginDTO dto) {
        String url = "http://localhost:8502/obtener-id";
        return restTemplate.postForObject(url, dto, Integer.class);
    }



    public Object listarReservasSegunEstado(String estado) {

        List<Reserva> reservas = reservaRepositorio.findByEstado(estado);

        List<Map<String, Object>> resultado = new ArrayList<>();

        for (Reserva r : reservas) {
            Map<String, Object> item = new HashMap<>();
            item.put("habitacion_id", r.getHabitacionId());
            item.put("fecha_inicio", r.getFecha_inicio());
            item.put("fecha_fin", r.getFecha_fin());
            resultado.add(item);
        }

        return resultado;
    }

    public boolean checkReserva(int idUsuario, int idHotel, int idReserva) {
        Reserva reserva = reservaRepositorio.findById(idReserva).orElse(null);
        if (reserva == null) {
            return false;
        }
        if (reserva.getUsuarioId() != idUsuario) {
            return false;
        }
        Habitacion habitacion = habitacionRepositorio.findById(reserva.getHabitacionId())
                .orElse(null);
        if (habitacion == null) {
            return false;
        }

        if (habitacion.getHotelId() != idHotel) {
            return false;
        }
        return true;
    }

    public Integer obtenerIdHotelNumero(String nombre) {
        Hotel hotel = hotelRepositorio.findByNombre(nombre);
        return hotel != null ? hotel.getHotel_id() : null;
    }





}
