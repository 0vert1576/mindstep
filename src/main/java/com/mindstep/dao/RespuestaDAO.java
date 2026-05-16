package com.mindstep.dao;

import com.mindstep.config.DatabaseConnection;
import com.mindstep.model.Respuesta;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RespuestaDAO {

    public void crear(Respuesta respuesta) {
        String sql = "INSERT INTO respuesta (contenido, es_correcta, id_pregunta) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, respuesta.getContenido());
            stmt.setBoolean(2, respuesta.isEsCorrecta());
            stmt.setInt(3, respuesta.getIdPregunta());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al crear respuesta: " + e.getMessage());
        }
    }

    public List<Respuesta> obtenerPorPregunta(int idPregunta) {
        List<Respuesta> respuestas = new ArrayList<>();
        String sql = "SELECT * FROM respuesta WHERE id_pregunta = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPregunta);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                respuestas.add(new Respuesta(
                        rs.getInt("id_respuesta"),
                        rs.getString("contenido"),
                        rs.getBoolean("es_correcta"),
                        rs.getInt("id_pregunta")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener respuestas: " + e.getMessage());
        }
        return respuestas;
    }

    public Respuesta obtenerCorrecta(int idPregunta) {
        String sql = "SELECT * FROM respuesta WHERE id_pregunta = ? AND es_correcta = true LIMIT 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPregunta);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Respuesta(
                        rs.getInt("id_respuesta"),
                        rs.getString("contenido"),
                        rs.getBoolean("es_correcta"),
                        rs.getInt("id_pregunta")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener respuesta correcta: " + e.getMessage());
        }
        return null;
    }
}