package com.simako;

import com.simako.config.DatabaseConnection;
import com.simako.view.LoginForm;
import javax.swing.SwingUtilities;
import java.sql.Connection;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        // Set Look and Feel to FlatLaf for modern UI
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Failed to initialize FlatLaf");
        }


        System.out.println("Memulai aplikasi SIMAKO...");
        
        // Test Database Connection
        Connection conn = DatabaseConnection.getInstance().getConnection();
        if (conn != null) {
            System.out.println("Aplikasi berhasil terhubung ke Database MySQL.");
        } else {
            System.out.println("Gagal terhubung ke Database MySQL. Pastikan MySQL berjalan dan database 'simako' sudah dibuat.");
        }

        // Start GUI
        SwingUtilities.invokeLater(() -> {
            LoginForm login = new LoginForm();
            login.setVisible(true);
        });
    }
}
