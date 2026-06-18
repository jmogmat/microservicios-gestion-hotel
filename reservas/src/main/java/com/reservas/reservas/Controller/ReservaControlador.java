package com.reservas.reservas.Controller;

import com.reservas.reservas.DTO.*;
import com.reservas.reservas.Entity.Hotel;
import com.reservas.reservas.Repository.HotelRepositorio;
import com.reservas.reservas.Service.Habitaciones;
import com.reservas.reservas.Service.Hoteles;
import com.reservas.reservas.Service.Reservas;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class ReservaControlador {

    @Autowired
    private Reservas reservas;
    private Habitaciones habitaciones;
    private Hoteles hoteles;

    public ReservaControlador(Reservas reservas, Habitaciones habitaciones, Hoteles hoteles) {

        this.reservas = reservas;
        this.habitaciones = habitaciones;
        this.hoteles = hoteles;
    }

    @PostMapping("/habitacion")
    public String crearHabitacion(@RequestBody CrearHabitacionRequest request) {
        boolean valido = reservas.validarUsuario(request.getLogin());

        if (!valido) {
            return "Usuario o contraseña incorrectos";
        }
        return habitaciones.crearHabitacion(request.getHabitacion());
    }

    @PatchMapping("/habitacion")
    public String actualizarHabitacion(@RequestBody ActualizarHabitacionRequest request) {

        if (!reservas.validarUsuario(request.getLogin())) {
            return "Usuario o contraseña incorrectos";
        }
        return habitaciones.actualizarHabitacion(request.getHabitacion());
    }

    @DeleteMapping("/habitacion/{id}")
    public String eliminarHabitacion(@PathVariable("id") int id, @RequestBody EliminarHabitacionRequest request) {
        if (!reservas.validarUsuario(request.getLogin())) {
            return "Usuario o contraseña incorrectos";
        }
        return habitaciones.eliminarHabitacion(id);
    }

    @PostMapping("/hotel")
    public String crearHotel(@RequestBody CrearHotelRequest request) {

        if (!reservas.validarUsuario(request.getLogin())) {
            return "Usuario o contraseña incorrectos";
        }
        return hoteles.crearHotel(request.getHotel());
    }

    @PatchMapping("/hotel")
    public String actualizarHotel(@RequestBody ActualizarHotelRequest request) {

        if (!reservas.validarUsuario(request.getLogin())) {
            return "Usuario o contraseña incorrectos";
        }
        return hoteles.actualizarHotel(request.getHotel());
    }

    @DeleteMapping("/hotel/{id}")
    public String eliminarHotel(
            @PathVariable("id") int id,
            @RequestBody EliminarHotelRequest request) {
        if (!reservas.validarUsuario(request.getLogin())) {
            return "Usuario o contraseña incorrectos";
        }
        return hoteles.eliminarHotel(id);
    }

    @PostMapping("/hotel/id/{nombre}")
    public String obtenerIdApartirNombre(@PathVariable("nombre") String nombre, @RequestBody ObtenerIdHotelRequest request) {

        if (!reservas.validarUsuario(request.getLogin())) {
            return "Usuario o contraseña incorrectos";
        }

        return hoteles.obtenerIdPorNombre(nombre);
    }

    @PostMapping("/hotel/nombre/{id}")
    public String obtenerNombreAPartirId(@PathVariable("id") int id, @RequestBody ObtenerNombreHotelRequest request) {

        if (!reservas.validarUsuario(request.getLogin())) {
            return "Usuario o contraseña incorrectos";
        }

        return hoteles.obtenerNombrePorId(id);
    }


    @PostMapping("")
    public String crearReserva(@RequestBody CrearReservaRequest request) {

        if (!reservas.validarUsuario(request.getLogin())) {
            return "Usuario o contraseña incorrectos";
        }

        return reservas.crearReserva(request);
    }


    @PatchMapping("")
    public String cambiarEstado(@RequestBody CambiarEstadoReservaRequest request) {

        if (!reservas.validarUsuario(request.getLogin())) {
            return "Usuario o contraseña incorrectos";
        }

        return reservas.cambiarEstado(request);
    }


    @GetMapping("")
    public Object listarReservasUsuario(@RequestBody ListarReservasUsuarioRequest request) {
        Integer usuarioId = reservas.obtenerIdUsuario(request.getLogin());
        if (usuarioId == null) {
            return "Usuario o contraseña incorrectos";
        }
        return reservas.listarReservasUsuario(request);
    }


    @GetMapping("/{estado}")
    public Object listarReservasSegunEstado(@PathVariable("estado") String estado) {
        return reservas.listarReservasSegunEstado(estado);
    }

    @GetMapping("/check/{idUsuario}/{idHotel}/{idReserva}")
    public boolean checkReserva(@PathVariable("idUsuario") int idUsuario, @PathVariable("idHotel") int idHotel, @PathVariable("idReserva") int idReserva) {
        return reservas.checkReserva(idUsuario, idHotel, idReserva);
    }


    @PostMapping("/hotel/id-num/{nombre}")
    public Integer obtenerIdHotelNumero(
            @PathVariable("nombre") String nombre,
            @RequestBody ObtenerIdHotelRequest request) {

        if (!reservas.validarUsuario(request.getLogin())) {
            return null;
        }

        return reservas.obtenerIdHotelNumero(nombre);
    }

    @GetMapping("/ping")
    public String ping() {
        return "Reservas microservicio funcionando";
    }


}
