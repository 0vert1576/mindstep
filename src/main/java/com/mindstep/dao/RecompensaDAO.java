package com.mindstep.dao;

import com.mindstep.config.DatabaseConnection;
import com.mindstep.model.Recompensa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecompensaDAO {

    public List<Recompensa> obtenerTodas() {
        List<Recompensa> recompensas = new ArrayList<>();
        String sql = "SELECT * FROM recompensa ORDER BY xp_requerido";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                recompensas.add(new Recompensa(
                        rs.getInt("id_recompensa"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getInt("xp_requerido")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener recompensas: " + e.getMessage());
        }
        return recompensas;
    }

    public List<Recompensa> obtenerDesbloqueadas(int xpTotal) {
        List<Recompensa> desbloqueadas = new ArrayList<>();
        String sql = "SELECT * FROM recompensa WHERE xp_requerido <= ? ORDER BY xp_requerido";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, xpTotal);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                desbloqueadas.add(new Recompensa(
                        rs.getInt("id_recompensa"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getInt("xp_requerido")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener recompensas desbloqueadas: " + e.getMessage());
        }
        return desbloqueadas;
    }
}