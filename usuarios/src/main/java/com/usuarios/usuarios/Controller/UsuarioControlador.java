package com.usuarios.usuarios.Controller;


import com.usuarios.usuarios.Entity.Usuario;
import com.usuarios.usuarios.Repository.UsuarioRepositorio;
import com.usuarios.usuarios.Service.Usuarios;
import com.usuarios.usuarios.UsuarioDTO.UsuarioDTO;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class UsuarioControlador {

    private final Usuarios usuarioService;
    private UsuarioRepositorio usuarioRepositorio;


    public UsuarioControlador(Usuarios usuarioService, UsuarioRepositorio usuarioRepositorio) {
        this.usuarioService = usuarioService;
        this.usuarioRepositorio = usuarioRepositorio;
    }


    @PostMapping("/registrar")
    public Usuario crearUsuario(@RequestBody Usuario usuario) {

        return usuarioService.guardarUsuario(usuario);
    }


    @PutMapping("/registrar")
    public String actualizarUsuario(@RequestBody Usuario usuario) {

        return usuarioService.actualizarUsuario(usuario);
    }

    @DeleteMapping("/eliminar")
    public String eliminarUsuario(@RequestBody UsuarioDTO dto) {
        return usuarioService.eliminarUsuario(dto);
    }


    @PostMapping("/validar")
    public Boolean validarUsuario(@RequestBody UsuarioDTO dto) {

        return usuarioService.validarUsuario(dto);
    }


    @GetMapping("/info/id/{id}")
    public String obtenerInfoUsuarioPorId(@PathVariable("id") int id) {
        return usuarioService.obtenerNombrePorId(id);
    }

    @GetMapping("/info/nombre/{nombre}")
    public int obtenerInfoUsuarioPorNombre(@PathVariable("nombre") String nombre) {
        return usuarioService.obtenerInfoUsuarioPorNombre(nombre);
    }

    @GetMapping("/checkIfExist/{id}")
    public Boolean checkIfExist(@PathVariable("id") int id){
       return usuarioService.checkIfExist(id);
    }


    @PostMapping("/obtener-id")
    public Integer obtenerId(@RequestBody UsuarioDTO dto) {

        Optional<Usuario> usuarioOp = usuarioRepositorio.findByNombreAndContrasena(dto.getNombre(), dto.getContrasena());

        return usuarioOp.map(Usuario::getUsuarioId).orElse(null);
    }

    @GetMapping("/ping")
    public String ping() {
        return "Usuarios microservicio funcionando";
    }
}


