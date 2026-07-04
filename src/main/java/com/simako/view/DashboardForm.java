package com.simako.view;

import com.simako.helper.SessionManager;
import com.simako.model.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DashboardForm extends JFrame {
    public DashboardForm() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Dashboard - SIMAKO");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Layout Setup (BorderLayout)
        setLayout(new BorderLayout());
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setPreferredSize(new Dimension(800, 50));
        
        JLabel lblTitle = new JLabel("  SIMAKO - Sistem Informasi Manajemen Kegiatan Organisasi");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setForeground(Color.WHITE);
        headerPanel.add(lblTitle, BorderLayout.WEST);
        
        User user = SessionManager.getCurrentUser();
        String userInfo = user != null ? "User: " + user.getUsername() + " (" + user.getRole() + ")" : "Not Logged In";
        JLabel lblUser = new JLabel(userInfo + "  ");
        lblUser.setForeground(Color.WHITE);
        headerPanel.add(lblUser, BorderLayout.EAST);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Sidebar Menu
        JPanel sidebarPanel = new JPanel();
        sidebarPanel.setLayout(new BoxLayout(sidebarPanel, BoxLayout.Y_AXIS));
        sidebarPanel.setBackground(new Color(240, 240, 240));
        sidebarPanel.setPreferredSize(new Dimension(200, 550));
        
        addMenuButtons(sidebarPanel);
        
        add(sidebarPanel, BorderLayout.WEST);
        
        // Main Content Area
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(Color.WHITE);
        contentPanel.add(new JLabel("Selamat Datang di Dashboard SIMAKO"));
        
        add(contentPanel, BorderLayout.CENTER);
    }
    
    private void addMenuButtons(JPanel sidebar) {
        // Tampilkan menu berdasarkan Role
        JButton btnDashboard = createMenuButton("Dashboard");
        sidebar.add(btnDashboard);
        
        if (SessionManager.isSuperAdmin()) {
            JButton btnDivisi = createMenuButton("Data Divisi");
            sidebar.add(btnDivisi);
            
            JButton btnJabatan = createMenuButton("Data Jabatan");
            sidebar.add(btnJabatan);
            
            JButton btnAnggota = createMenuButton("Data Anggota");
            sidebar.add(btnAnggota);
            
            JButton btnKegiatan = createMenuButton("Data Kegiatan");
            sidebar.add(btnKegiatan);
        } else if (SessionManager.isPengurus()) {
            JButton btnKegiatan = createMenuButton("Jadwal & Kegiatan");
            sidebar.add(btnKegiatan);
        } else if (SessionManager.isAnggota()) {
            JButton btnJadwal = createMenuButton("Jadwal Saya");
            sidebar.add(btnJadwal);
        }
        
        // Spacer
        sidebar.add(Box.createVerticalGlue());
        
        JButton btnLogout = createMenuButton("Logout");
        btnLogout.addActionListener(e -> {
            SessionManager.logout();
            new LoginForm().setVisible(true);
            this.dispose();
        });
        sidebar.add(btnLogout);
    }
    
    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(240, 240, 240));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Hover effect simple
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(220, 220, 220));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(240, 240, 240));
            }
        });
        
        return btn;
    }
}
