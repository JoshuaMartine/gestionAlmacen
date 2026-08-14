package com.almacen.vista;

import javax.swing.*;
import java.awt.*;

public class PrincipalView extends JFrame {
    public PrincipalView() {
        setTitle("SISTEMA DE GESTIÓN - Panel Principal"); 
        setSize(700, 450); // ¡Tamaño ampliado para evitar recortes!
        setDefaultCloseOperation(EXIT_ON_CLOSE); 
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 247, 250));
        
        JLabel lblTitulo = new JLabel("Panel de Administración Central", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitulo.setForeground(new Color(44, 62, 80));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(30, 0, 10, 0));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel pnlCentro = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 40));
        pnlCentro.setBackground(new Color(245, 247, 250));
        
        // Botones gigantes con color de fondo inyectado
        JButton btnUsuarios = crearBotonCuadrado("<html><div style='text-align: center;'><span style='font-size: 50px;'>👥</span><br><br>Gestión de<br>Usuarios</div></html>", new Color(41, 128, 185));
        JButton btnProductos = crearBotonCuadrado("<html><div style='text-align: center;'><span style='font-size: 50px;'>📦</span><br><br>Gestión de<br>Productos</div></html>", new Color(39, 174, 96));
        
        btnUsuarios.addActionListener(e -> { new GestorUsuariosView().setVisible(true); this.dispose(); });
        btnProductos.addActionListener(e -> { new GestorProductosView().setVisible(true); this.dispose(); });
        
        pnlCentro.add(btnUsuarios); pnlCentro.add(btnProductos);
        add(pnlCentro, BorderLayout.CENTER);

        JPanel pnlSur = new JPanel(new FlowLayout(FlowLayout.RIGHT, 25, 20)); 
        pnlSur.setBackground(new Color(245, 247, 250));
        
        JButton btnCerrar = new JButton("Cerrar Sesión"); 
        btnCerrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCerrar.setBackground(new Color(231, 76, 60)); // Rojo alerta
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setFocusPainted(false);
        btnCerrar.addActionListener(e -> { new LoginView().setVisible(true); this.dispose(); });
        
        pnlSur.add(btnCerrar);
        add(pnlSur, BorderLayout.SOUTH);
    }

    private JButton crearBotonCuadrado(String texto, Color bgColor) {
        JButton btn = new JButton(texto);
        btn.setPreferredSize(new Dimension(200, 190)); // Botones más grandes
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setFocusPainted(false);
        return btn;
    }
}