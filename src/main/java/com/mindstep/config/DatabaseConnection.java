package com.mindstep.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/mindstep";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Cambiar según tu configuración
    private static Connection connection = null;

    private DatabaseConnection() {}

//    public static Connection getConnection() {
//        if (connection == null) {
//            try {
//                Class.forName("com.mysql.cj.jdbc.Driver");
//                connection = DriverManager.getConnection(URL, USER, PASSWORD);
//                System.out.println("Conexión a MySQL exitosa.");
//            } catch (ClassNotFoundException | SQLException e) {
//                System.err.println("Error de conexión: " + e.getMessage());
//            }
//        }
//        return connection;
//    }

    public static Connection getConnection() {
        try {
            // La clave es añadir: || connection.isClosed()
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Conexión a MySQL exitosa.");
            }
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Error de conexión: " + e.getMessage());
        }
        return connection;
    }

    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Conexión cerrada.");
            } catch (SQLException e) {
                System.err.println("Error al cerrar conexión: " + e.getMessage());
            }
        }
    }
}