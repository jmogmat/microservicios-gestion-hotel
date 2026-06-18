package com.usuarios.usuarios.Service;

import com.usuarios.usuarios.Entity.Usuario;
import com.usuarios.usuarios.Repository.UsuarioRepositorio;
import com.usuarios.usuarios.UsuarioDTO.UsuarioDTO;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class Usuarios {


    private UsuarioRepositorio usuarioRepositorio;

    Usuarios(UsuarioRepositorio usuarioRepositorio){

        this.usuarioRepositorio = usuarioRepositorio;
    }

    public Usuario guardarUsuario(Usuario usuario) {
        return usuarioRepositorio.save(usuario);
    }

    public String actualizarUsuario(Usuario usuario) {

        if (!usuarioRepositorio.existsById(usuario.getUsuarioId())) {
            return "El usuario con ID " + usuario.getUsuarioId() + " no existe.";
        }

        usuarioRepositorio.save(usuario);

        return "Usuario actualizado correctamente.";
    }

    public String eliminarUsuario(UsuarioDTO dto) {


        Optional<Usuario> usuarioOp = usuarioRepositorio.findByNombreAndContrasena(dto.getNombre(), dto.getContrasena());

        if (usuarioOp.isEmpty()) {
            return "No existe un usuario con ese nombre y contraseña.";
        }

        Usuario usuario = usuarioOp.get();
        usuarioRepositorio.delete(usuario);

        return "Usuario eliminado correctamente.";
    }


    public Boolean validarUsuario(UsuarioDTO dto){
        Optional<Usuario> usuarioOp = usuarioRepositorio.findByNombreAndContrasena(dto.getNombre(), dto.getContrasena());
        if (usuarioOp.isEmpty()) {
           return false;
        }
        return true;
    }

    public String obtenerNombrePorId(int id) {
        return usuarioRepositorio.findById(id)
                .map(Usuario::getNombre)
                .orElse("No existe un usuario con ese ID.");
    }

    public Integer obtenerInfoUsuarioPorNombre(String nombre) {
        return usuarioRepositorio.findByNombre(nombre)
                .map(Usuario::getUsuarioId)
                .orElse(null);
    }


    public Boolean checkIfExist(int id){
        return usuarioRepositorio.existsById(id);
    }



}
