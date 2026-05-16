package com.mindstep.service;

import com.mindstep.dao.UsuarioDAO;
import com.mindstep.model.Usuario;
import org.mindrot.jbcrypt.BCrypt;

public class AuthService {
    private final UsuarioDAO usuarioDAO;

    public AuthService() {
        this.usuarioDAO = new UsuarioDAO();
    }

    public int registrar(String nombre, String correo, String contraseña) {
        if (usuarioDAO.buscarPorCorreo(correo) != null) {
            return -1; // Ya existe
        }
        String hash = BCrypt.hashpw(contraseña, BCrypt.gensalt());
        Usuario usuario = new Usuario(0, nombre, correo, hash, 1, 0);
        return usuarioDAO.registrar(usuario);
    }

    public Usuario login(String correo, String contraseña) {
        Usuario usuario = usuarioDAO.buscarPorCorreo(correo);
        if (usuario != null && BCrypt.checkpw(contraseña, usuario.getContraseña())) {
            return usuario;
        }
        return null;
    }
}