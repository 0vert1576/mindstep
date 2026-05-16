package com.mindstep.dao;

import com.mindstep.config.DatabaseConnection;
import com.mindstep.model.Progreso;
import java.sql.*;
import java.time.LocalDate;

public class ProgresoDAO {

    public void registrarIntento(int idUsuario, int idPregunta, boolean correcta) {
        String sqlSelect = "SELECT * FROM progreso WHERE id_usuario = ? AND id_pregunta = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sqlSelect)) {
            stmt.setInt(1, idUsuario);
            stmt.setInt(2, idPregunta);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int aciertos = rs.getInt("aciertos") + (correcta ? 1 : 0);
                int intervalo = calcularIntervalo(aciertos, correcta);
                String sqlUpdate = "UPDATE progreso SET aciertos = ?, fecha_ultimo_intento = ?, intervalo_repeticion = ? WHERE id_usuario = ? AND id_pregunta = ?";
                try (PreparedStatement stmtUpdate = conn.prepareStatement(sqlUpdate)) {
                    stmtUpdate.setInt(1, aciertos);
                    stmtUpdate.setDate(2, Date.valueOf(LocalDate.now()));
                    stmtUpdate.setInt(3, intervalo);
                    stmtUpdate.setInt(4, idUsuario);
                    stmtUpdate.setInt(5, idPregunta);
                    stmtUpdate.executeUpdate();
                }
            } else {
                String sqlInsert = "INSERT INTO progreso (id_usuario, id_pregunta, aciertos, fecha_ultimo_intento, intervalo_repeticion) VALUES (?, ?, ?, ?, ?)";
                try (PreparedStatement stmtInsert = conn.prepareStatement(sqlInsert)) {
                    stmtInsert.setInt(1, idUsuario);
                    stmtInsert.setInt(2, idPregunta);
                    stmtInsert.setInt(3, correcta ? 1 : 0);
                    stmtInsert.setDate(4, Date.valueOf(LocalDate.now()));
                    stmtInsert.setInt(5, correcta ? 2 : 1);
                    stmtInsert.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al registrar intento: " + e.getMessage());
        }
    }

    private int calcularIntervalo(int aciertos, boolean correcta) {
        if (!correcta) return 1;
        if (aciertos <= 1) return 1;
        if (aciertos == 2) return 2;
        if (aciertos == 3) return 4;
        if (aciertos == 4) return 7;
        return (aciertos - 3) * 7;
    }

    public int contarAciertosPorTema(int idUsuario, int idTema) {
        String sql = """
            SELECT COALESCE(SUM(pr.aciertos), 0) as total
            FROM progreso pr
            JOIN pregunta p ON pr.id_pregunta = p.id_pregunta
            WHERE pr.id_usuario = ? AND p.id_tema = ?
            """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idUsuario);
            stmt.setInt(2, idTema);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt("total");
        } catch (SQLException e) {
            System.err.println("Error al contar aciertos: " + e.getMessage());
        }
        return 0;
    }
}