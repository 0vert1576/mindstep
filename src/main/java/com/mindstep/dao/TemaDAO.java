package com.mindstep.dao;

import com.mindstep.config.DatabaseConnection;
import com.mindstep.model.Tema;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TemaDAO {

    public int crear(Tema tema) {
        String sql = "INSERT INTO tema (nombre, descripcion, id_usuario) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, tema.getNombre());
            stmt.setString(2, tema.getDescripcion());
            stmt.setInt(3, tema.getIdUsuario());
            stmt.executeUpdate();
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("Error al crear tema: " + e.getMessage());
        }
        return -1;
    }

    public List<Tema> obtenerPorUsuario(int idUsuario) {
        List<Tema> temas = new ArrayList<>();
        String sql = "SELECT * FROM tema WHERE id_usuario = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idUsuario);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                temas.add(new Tema(
                        rs.getInt("id_tema"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getInt("id_usuario")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener temas: " + e.getMessage());
        }
        return temas;
    }

    public void eliminar(int idTema) {
        String sql = "DELETE FROM tema WHERE id_tema = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idTema);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al eliminar tema: " + e.getMessage());
        }
    }
}