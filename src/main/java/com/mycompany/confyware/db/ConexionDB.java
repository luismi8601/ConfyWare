package com.mycompany.confyware.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static final String URL = "jdbc:mysql://localhost:3306/confyware_db";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static Connection getConnection() {
        try {
            Connection conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conexion exitosa a MySQL");
            return conexion;
        } catch (SQLException e) {
            System.out.println("❌ Error de conexion");
            e.printStackTrace();
            return null;
        }
    }
}
