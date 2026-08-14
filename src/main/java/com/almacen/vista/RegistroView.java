package com.almacen.vista;

import com.almacen.dao.UsuarioDAO;
import com.almacen.modelo.Usuario;
import javax.swing.*;
import java.awt.*;

public class RegistroView extends JFrame {
    private JTextField txtNombre, txtApellido, txtUsuario, txtTelefono, txtEmail;
    private JPasswordField txtPassword, txtConfPassword;

    public RegistroView() {
        setTitle("Nuevo Usuario"); setSize(480, 680); 
        setDefaultCloseOperation(EXIT_ON_CLOSE); setLocationRelativeTo(null);
        setResizable(false); setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);
        
        JLabel lblTitulo = new JLabel("Formulario de Registro", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(41, 128, 185));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(25, 0, 10, 0));
        add(lblTitulo, BorderLayout.NORTH);
        
        JPanel panel = new JPanel(new GridLayout(7, 1, 10, 15));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));
        
        txtNombre = agregarCampo("Nombre", panel);
        txtApellido = agregarCampo("Apellido", panel);
        txtUsuario = agregarCampo("Nombre de Usuario", panel);
        txtTelefono = agregarCampo("Teléfono", panel);
        txtEmail = agregarCampo("Correo electrónico", panel);
        
        txtPassword = new JPasswordField(); 
        txtPassword.setBorder(BorderFactory.createTitledBorder(null, "Contraseña", 0, 0, new Font("Segoe UI", Font.BOLD, 12), new Color(41, 128, 185)));
        panel.add(txtPassword);
        
        txtConfPassword = new JPasswordField(); 
        txtConfPassword.setBorder(BorderFactory.createTitledBorder(null, "Confirmar Contraseña", 0, 0, new Font("Segoe UI", Font.BOLD, 12), new Color(41, 128, 185)));
        panel.add(txtConfPassword);
        
        add(panel, BorderLayout.CENTER);
        
        JPanel pnlBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 25));
        pnlBotones.setBackground(Color.WHITE);
        
        JButton btnRegistrar = new JButton("Registrar Usuario"); 
        btnRegistrar.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnRegistrar.setBackground(new Color(39, 174, 96));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setPreferredSize(new Dimension(180, 45));
        
        JButton btnVolver = new JButton("Volver al Login"); 
        btnVolver.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnVolver.setBackground(new Color(149, 165, 166));
        btnVolver.setForeground(Color.WHITE);
        btnVolver.setPreferredSize(new Dimension(150, 45));
        
        btnRegistrar.addActionListener(e -> registrar());
        btnVolver.addActionListener(e -> { new LoginView().setVisible(true); this.dispose(); });
        
        pnlBotones.add(btnVolver); pnlBotones.add(btnRegistrar);
        add(pnlBotones, BorderLayout.SOUTH);
    }

    private JTextField agregarCampo(String titulo, JPanel pnl) {
        JTextField txt = new JTextField(); 
        txt.setBorder(BorderFactory.createTitledBorder(null, titulo, 0, 0, new Font("Segoe UI", Font.BOLD, 12), new Color(41, 128, 185)));
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        pnl.add(txt); return txt;
    }

    private void registrar() {
        if (txtNombre.getText().trim().isEmpty() || txtApellido.getText().trim().isEmpty() || txtUsuario.getText().trim().isEmpty() || txtTelefono.getText().trim().isEmpty() || txtEmail.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Faltan campos por llenar"); return;
        }
        String p = new String(txtPassword.getPassword()), cp = new String(txtConfPassword.getPassword());
        if (p.isEmpty()) { JOptionPane.showMessageDialog(this, "Falta ingresar la Contraseña."); return; }
        if (!p.equals(cp)) { JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden.", "Error", JOptionPane.ERROR_MESSAGE); return; } 
        
        Usuario u = new Usuario();
        u.setNombre(txtNombre.getText()); u.setApellido(txtApellido.getText()); u.setUserName(txtUsuario.getText());
        u.setTelefono(txtTelefono.getText()); u.setEmail(txtEmail.getText()); u.setPassword(p);
        
        if (new UsuarioDAO().insertar(u)) {
            JOptionPane.showMessageDialog(this, "Usuario registrado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE); 
            new LoginView().setVisible(true); this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}