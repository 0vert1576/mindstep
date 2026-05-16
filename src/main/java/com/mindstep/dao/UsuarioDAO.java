package com.mindstep.dao;

import com.mindstep.config.DatabaseConnection;
import com.mindstep.model.Usuario;
import java.sql.*;

public class UsuarioDAO {

//    public int registrar(Usuario usuario) {
//        String sql = "INSERT INTO usuario (nombre, correo, contraseña) VALUES (?, ?, ?)";
//        try (Connection conn = DatabaseConnection.getConnection();
//             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
//            stmt.setString(1, usuario.getNombre());
//            stmt.setString(2, usuario.getCorreo());
//            stmt.setString(3, usuario.getContraseña());
//            stmt.executeUpdate();
//            ResultSet rs = stmt.getGeneratedKeys();
//            if (rs.next()) {
//                return rs.getInt(1);
//            }
//        } catch (SQLException e) {
//            System.err.println("Error al registrar usuario: " + e.getMessage());
//        }
//        return -1;
//    }

    public int registrar(Usuario usuario) {
        String sql = "INSERT INTO usuario (nombre, correo, contraseña) VALUES (?, ?, ?)";
        // Sacamos Connection conn del try-with-resources
        Connection conn = DatabaseConnection.getConnection();

        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getCorreo());
            stmt.setString(3, usuario.getContraseña());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al registrar usuario: " + e.getMessage());
        }
        return -1;
    }

    public Usuario buscarPorCorreo(String correo) {
        String sql = "SELECT * FROM usuario WHERE correo = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, correo);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Usuario(
                        rs.getInt("id_usuario"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("contraseña"),
                        rs.getInt("nivel"),
                        rs.getInt("xp_total")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar usuario por correo: " + e.getMessage());
        }
        return null;
    }

    public void actualizarXP(int idUsuario, int xp) {
        String sql = "UPDATE usuario SET xp_total = xp_total + ? WHERE id_usuario = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, xp);
            stmt.setInt(2, idUsuario);
            stmt.executeUpdate();
            recalcularNivel(idUsuario);
        } catch (SQLException e) {
            System.err.println("Error al actualizar XP: " + e.getMessage());
        }
    }

    private void recalcularNivel(int idUsuario) {
        String sql = "UPDATE usuario SET nivel = FLOOR(xp_total / 100) + 1 WHERE id_usuario = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idUsuario);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al recalcular nivel: " + e.getMessage());
        }
    }

    public Usuario obtenerPorId(int idUsuario) {
        String sql = "SELECT * FROM usuario WHERE id_usuario = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idUsuario);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Usuario(
                        rs.getInt("id_usuario"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("contraseña"),
                        rs.getInt("nivel"),
                        rs.getInt("xp_total")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener usuario: " + e.getMessage());
        }
        return null;
    }
}