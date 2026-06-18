package com.comentarios.comentarios.Service;

import com.comentarios.comentarios.DTO.ComentarioHotelDTO;
import com.comentarios.comentarios.Entity.Comentario;
import com.comentarios.comentarios.Repository.ComentarioRepositorio;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class Comentarios {

    private final ComentarioRepositorio comentarioRepositorio;
    private final RestTemplate restTemplate = new RestTemplate();


    public Comentarios(ComentarioRepositorio comentarioRepositorio) {
        this.comentarioRepositorio = comentarioRepositorio;
    }


    public Integer obtenerIdUsuario(String nombreUsuario, String contrasena) {
        String url = "http://localhost:8502/obtener-id";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, String> body = new HashMap<>();
        body.put("nombre", nombreUsuario);
        body.put("contrasena", contrasena);

        HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);

        ResponseEntity<Integer> response = restTemplate.exchange(
                url, HttpMethod.POST, request, Integer.class
        );

       return response.getBody();
    }


    public Integer obtenerIdHotel(String nombreHotel, String nombreUsuario, String contrasena) {

        String url = "http://localhost:8501/hotel/id-num/" + nombreHotel;

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> login = new HashMap<>();
        login.put("nombre", nombreUsuario);
        login.put("contrasena", contrasena);

        Map<String, Object> body = new HashMap<>();
        body.put("login", login);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        return restTemplate.postForObject(url, request, Integer.class);
    }



    public boolean checkReserva(Integer idUsuario, Integer idHotel, Integer reservaId) {
        String url = "http://localhost:8501/check/" + idUsuario + "/" + idHotel + "/" + reservaId;
        System.out.println(">>> URL checkReserva (comentarios): " + url);
        return restTemplate.getForObject(url, Boolean.class);
    }



    public Comentario crearComentario(Integer usuarioId, Integer hotelId, Integer reservaId, Double puntuacion, String texto) {

        Optional<Comentario> existente = comentarioRepositorio.findByUsuarioIdAndHotelIdAndReservaId(usuarioId, hotelId, reservaId);
        if (existente.isPresent()) {
            throw new RuntimeException("El usuario ya ha comentado esta reserva");
        }
        Comentario comentario = Comentario.builder()
                .usuarioId(usuarioId)
                .hotelId(hotelId)
                .reservaId(reservaId)
                .puntuacion(puntuacion)
                .comentario(texto)
                .fechaCreacion(Instant.now())
                .build();
        return comentarioRepositorio.save(comentario);
    }

    public String eliminarComentarios() {
        try {
            comentarioRepositorio.deleteAll();
            return "Todos los comentarios han sido eliminados correctamente";
        } catch (Exception e) {
            return "Hubo un error al eliminar los comentarios";
        }
    }


    public String eliminarComentarioDeUsuario(
            String nombreUsuario,
            String contrasena,
            String comentarioId
    ) {
        if (!validarUsuario(nombreUsuario, contrasena)) {
            return "Usuario o contraseña incorrectos";
        }
        Integer usuarioId = obtenerIdUsuario(nombreUsuario, contrasena);
        if (usuarioId == null) {
            return "No se encontró el usuario";
        }
        Optional<Comentario> comentarioOpt = comentarioRepositorio.findById(comentarioId);

        if (comentarioOpt.isEmpty()) {
            return "No existe un comentario con ese ID";
        }
        Comentario comentario = comentarioOpt.get();
        if (!comentario.getUsuarioId().equals(usuarioId)) {
            return "El comentario no pertenece a este usuario";
        }
        comentarioRepositorio.deleteById(comentarioId);
        return "Comentario eliminado correctamente";
    }


    public List<Comentario> listarComentariosHotel(Integer hotelId, String nombreUsuario, String contrasena) {

        List<Comentario> lista = comentarioRepositorio.findByHotelId(hotelId);
        String nombreHotel = obtenerNombreHotelPorId(hotelId, nombreUsuario, contrasena);
        lista.forEach(c -> c.setNombreHotel(nombreHotel));
        return lista;
    }


    public List<Comentario> listarComentariosUsuario(String nombreUsuario, String contrasena) {

        Integer usuarioId = obtenerIdUsuario(nombreUsuario, contrasena);
        if (usuarioId == null) {
            return List.of();
        }
        List<Comentario> lista = comentarioRepositorio.findByUsuarioId(usuarioId);
        lista.forEach(c -> {
            String nombreHotel = obtenerNombreHotelPorId(c.getHotelId(), nombreUsuario, contrasena);
            c.setNombreHotel(nombreHotel);
        });
        return lista;
    }


    public Comentario mostrarComentariosUsuarioReserva(
            String nombreUsuario,
            String contrasena,
            Integer reservaId
    ) {
        if (!validarUsuario(nombreUsuario, contrasena)) {
            throw new RuntimeException("Usuario o contraseña incorrectos");
        }
        Integer usuarioId = obtenerIdUsuario(nombreUsuario, contrasena);
        Optional<Comentario> comentarioOpt = comentarioRepositorio.findByUsuarioIdAndReservaId(usuarioId, reservaId);
        if (comentarioOpt.isEmpty()) {
            return null;
        }
        Comentario comentario = comentarioOpt.get();
        String nombreHotel = obtenerNombreHotelPorId(
                comentario.getHotelId(),
                nombreUsuario,
                contrasena
        );
        comentario.setNombreHotel(nombreHotel);
        return comentario;
    }


    public Double puntuacionMediaHotel(
            String nombreUsuario,
            String contrasena,
            String nombreHotel
    ) {
        if (!validarUsuario(nombreUsuario, contrasena)) {
            throw new RuntimeException("Usuario o contraseña incorrectos");
        }
        Integer hotelId = obtenerIdHotel(nombreHotel, nombreUsuario, contrasena);
        if (hotelId == null) {
            throw new RuntimeException("No se encontró el hotel");
        }
        List<Comentario> comentarios = comentarioRepositorio.findByHotelId(hotelId);
        if (comentarios.isEmpty()) {
            return 0.0;
        }
        double media = comentarios.stream()
                .mapToDouble(Comentario::getPuntuacion)
                .average()
                .orElse(0.0);
        return media;
    }


    public Double puntuacionesMediasUsuario(
            String nombreUsuario,
            String contrasena
    ) {
        if (!validarUsuario(nombreUsuario, contrasena)) {
            throw new RuntimeException("Usuario o contraseña incorrectos");
        }

        Integer usuarioId = obtenerIdUsuario(nombreUsuario, contrasena);
        if (usuarioId == null) {
            throw new RuntimeException("No se encontró el usuario");
        }

        List<Comentario> comentarios = comentarioRepositorio.findByUsuarioId(usuarioId);
        if (comentarios.isEmpty()) {
            return 0.0;
        }
        double media = comentarios.stream()
                .mapToDouble(Comentario::getPuntuacion)
                .average()
                .orElse(0.0);
        return media;
    }


    public String obtenerNombreHotelPorId(Integer hotelId, String nombreUsuario, String contrasena) {

        String url = "http://localhost:8501/hotel/nombre/" + hotelId;

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        Map<String, Object> login = new HashMap<>();
        login.put("nombre", nombreUsuario);
        login.put("contrasena", contrasena);
        Map<String, Object> body = new HashMap<>();
        body.put("login", login);
        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
        String response = restTemplate.postForObject(url, request, String.class);
        if (response == null) return null;
        return response.substring(response.lastIndexOf(":") + 2);
    }


    public boolean validarUsuario(String nombreUsuario, String contrasena) {

        String url = "http://localhost:8502/validar";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        Map<String, String> body = new HashMap<>();
        body.put("nombre", nombreUsuario);
        body.put("contrasena", contrasena);
        HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);
        Boolean valido = restTemplate.postForObject(url, request, Boolean.class);
        return valido != null && valido;
    }

    public List<ComentarioHotelDTO> listarComentariosHotel(
            String nombreUsuario,
            String contrasena,
            String nombreHotel
    ) {
        if (!validarUsuario(nombreUsuario, contrasena)) {
            throw new RuntimeException("Usuario o contraseña incorrectos");
        }

        Integer hotelId = obtenerIdHotel(nombreHotel, nombreUsuario, contrasena);
        if (hotelId == null) {
            throw new RuntimeException("No se encontró el hotel con nombre: " + nombreHotel);
        }

        List<Comentario> comentarios = comentarioRepositorio.findByHotelId(hotelId);

        return comentarios.stream()
                .map(c -> new ComentarioHotelDTO(
                        nombreHotel,
                        c.getReservaId(),
                        c.getPuntuacion(),
                        c.getComentario()
                ))
                .toList();
    }



}
