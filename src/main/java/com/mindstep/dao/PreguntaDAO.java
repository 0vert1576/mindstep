package com.mindstep.dao;

import com.mindstep.config.DatabaseConnection;
import com.mindstep.model.Pregunta;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PreguntaDAO {

    public int crear(Pregunta pregunta) {
        String sql = "INSERT INTO pregunta (tipo, enunciado, id_tema) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, pregunta.getTipo());
            stmt.setString(2, pregunta.getEnunciado());
            stmt.setInt(3, pregunta.getIdTema());
            stmt.executeUpdate();
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("Error al crear pregunta: " + e.getMessage());
        }
        return -1;
    }

    public List<Pregunta> obtenerPorTema(int idTema) {
        List<Pregunta> preguntas = new ArrayList<>();
        String sql = "SELECT * FROM pregunta WHERE id_tema = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idTema);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                preguntas.add(new Pregunta(
                        rs.getInt("id_pregunta"),
                        rs.getString("tipo"),
                        rs.getString("enunciado"),
                        rs.getInt("id_tema")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener preguntas: " + e.getMessage());
        }
        return preguntas;
    }

    public List<Pregunta> obtenerPendientesPorUsuario(int idUsuario, int idTema) {
        List<Pregunta> preguntas = new ArrayList<>();
        String sql = """
            SELECT p.* FROM pregunta p
            LEFT JOIN progreso pr ON p.id_pregunta = pr.id_pregunta AND pr.id_usuario = ?
            WHERE p.id_tema = ?
            AND (pr.id_progreso IS NULL OR 
                 DATEDIFF(CURDATE(), pr.fecha_ultimo_intento) >= pr.intervalo_repeticion)
            """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idUsuario);
            stmt.setInt(2, idTema);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                preguntas.add(new Pregunta(
                        rs.getInt("id_pregunta"),
                        rs.getString("tipo"),
                        rs.getString("enunciado"),
                        rs.getInt("id_tema")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener preguntas pendientes: " + e.getMessage());
        }
        return preguntas;
    }
}