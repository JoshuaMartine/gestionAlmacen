package com.almacen.vista;

import com.almacen.dao.UsuarioDAO;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private UsuarioDAO dao = new UsuarioDAO();

    public LoginView() {
        setTitle("SISTEMA DE GESTIÓN - Acceso"); 
        setSize(400, 480); 
        setDefaultCloseOperation(EXIT_ON_CLOSE); 
        setLocationRelativeTo(null);
        setResizable(false); 
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        JPanel pnlCentro = new JPanel(new GridBagLayout());
        pnlCentro.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20); gbc.fill = GridBagConstraints.HORIZONTAL; gbc.gridx = 0;

        JLabel lblIcono = new JLabel("🔐", SwingConstants.CENTER);
        lblIcono.setFont(new Font("Segoe UI", Font.PLAIN, 50));
        gbc.gridy = 0; gbc.insets = new Insets(30, 20, 5, 20); pnlCentro.add(lblIcono, gbc);

        JLabel lblTitulo = new JLabel("Iniciar Sesión", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(41, 128, 185));
        gbc.gridy = 1; gbc.insets = new Insets(0, 20, 30, 20); pnlCentro.add(lblTitulo, gbc);

        txtUsuario = new JTextField(15); 
        txtUsuario.setBorder(BorderFactory.createTitledBorder(null, "Usuario", 0, 0, new Font("Segoe UI", Font.BOLD, 12), new Color(41, 128, 185)));
        txtUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        gbc.gridy = 2; gbc.insets = new Insets(5, 20, 15, 20); pnlCentro.add(txtUsuario, gbc);
        
        txtPassword = new JPasswordField(15); 
        txtPassword.setBorder(BorderFactory.createTitledBorder(null, "Contraseña", 0, 0, new Font("Segoe UI", Font.BOLD, 12), new Color(41, 128, 185)));
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        gbc.gridy = 3; pnlCentro.add(txtPassword, gbc);
        
        JButton btnEntrar = new JButton("Entrar al Sistema");
        btnEntrar.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnEntrar.setBackground(new Color(41, 128, 185));
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setFocusPainted(false);
        btnEntrar.setPreferredSize(new Dimension(0, 40));
        gbc.gridy = 4; gbc.insets = new Insets(25, 20, 10, 20); pnlCentro.add(btnEntrar, gbc);
        
        JButton btnRegistrarse = new JButton("Crear una cuenta nueva");
        btnRegistrarse.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRegistrarse.setBackground(new Color(236, 240, 241));
        btnRegistrarse.setForeground(new Color(44, 62, 80));
        btnRegistrarse.setFocusPainted(false);
        btnRegistrarse.setPreferredSize(new Dimension(0, 40));
        gbc.gridy = 5; gbc.insets = new Insets(0, 20, 30, 20); pnlCentro.add(btnRegistrarse, gbc);
        
        add(pnlCentro, BorderLayout.CENTER);

        btnEntrar.addActionListener(e -> {
            String u = txtUsuario.getText(), p = new String(txtPassword.getPassword());
            if (u.isEmpty() || p.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debe ingresar su usuario y contraseña.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            } else if (dao.login(u, p)) {
                new PrincipalView().setVisible(true); this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Credenciales incorrectas.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        btnRegistrarse.addActionListener(e -> { new RegistroView().setVisible(true); this.dispose(); });
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(new FlatLightLaf()); } catch (Exception ex) {}
        SwingUtilities.invokeLater(() -> new LoginView().setVisible(true));
    }
}