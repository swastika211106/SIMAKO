package com.simako.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // Singleton instance
    private static DatabaseConnection instance;
    private Connection connection;

    // Database credentials
    private final String URL = "jdbc:mysql://localhost:3306/simako?useSSL=false&serverTimezone=UTC";
    private final String USERNAME = "root";
    private final String PASSWORD = ""; // Ubah jika ada password

    // Private constructor
    private DatabaseConnection() {
        try {
            // Register JDBC driver (opsional untuk versi konektor terbaru, tapi baik untuk kompatibilitas)
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Koneksi Database Berhasil!");
        } catch (ClassNotFoundException ex) {
            System.err.println("Database Driver tidak ditemukan: " + ex.getMessage());
        } catch (SQLException ex) {
            System.err.println("Gagal koneksi ke database: " + ex.getMessage());
        }
    }

    // Mendapatkan instance singleton
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnection.class) {
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        } else {
            try {
                if (instance.getConnection().isClosed()) {
                    instance = new DatabaseConnection();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return instance;
    }

    // Mendapatkan koneksi
    public Connection getConnection() {
        return connection;
    }
}
