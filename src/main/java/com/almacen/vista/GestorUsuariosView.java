package com.almacen.vista;

import com.almacen.dao.UsuarioDAO;
import com.almacen.modelo.Usuario;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class GestorUsuariosView extends JFrame {
    private JTable tabla;
    private DefaultTableModel modelo;
    private UsuarioDAO dao = new UsuarioDAO();

    public GestorUsuariosView() {
        setTitle("Módulo de Usuarios"); setSize(950, 600); 
        setDefaultCloseOperation(EXIT_ON_CLOSE); setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(new Color(245, 247, 250));
        
        JLabel lblTitulo = new JLabel("Lista de Usuarios Registrados");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24)); 
        lblTitulo.setForeground(new Color(44, 62, 80));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(25, 20, 5, 20));
        add(lblTitulo, BorderLayout.NORTH);
        
        modelo = new DefaultTableModel(new String[]{"Nombre", "Apellido", "Teléfono", "Correo Electrónico", "Usuario", "ID"}, 0);
        tabla = new JTable(modelo);
        tabla.setRowHeight(35); tabla.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        tabla.getTableHeader().setBackground(new Color(41, 128, 185));
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        JScrollPane scroll = new JScrollPane(tabla); 
        scroll.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        add(scroll, BorderLayout.CENTER); 
        
        JPanel pnlBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 20)); 
        pnlBotones.setBackground(new Color(245, 247, 250));
        
        JButton btnActualizar = crearBoton("Guardar Cambios", new Color(39, 174, 96));
        JButton btnEliminar = crearBoton("Eliminar Usuario", new Color(231, 76, 60));
        JButton btnVolver = crearBoton("Volver al Panel", new Color(149, 165, 166));
        
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnVolver.addActionListener(e -> { new PrincipalView().setVisible(true); this.dispose(); });
        
        pnlBotones.add(btnVolver); pnlBotones.add(btnEliminar); pnlBotones.add(btnActualizar); 
        add(pnlBotones, BorderLayout.SOUTH);
        
        cargarDatos();
    }
    
    private JButton crearBoton(String texto, Color bg) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg); btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(170, 40));
        btn.setFocusPainted(false);
        return btn;
    }

    private void cargarDatos() {
        modelo.setRowCount(0); for (Usuario u : dao.listarTodos()) { modelo.addRow(u.toRow()); }
    }

    private void actualizar() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            if (tabla.isEditing()) { tabla.getCellEditor().stopCellEditing(); }
            Usuario u = new Usuario();
            u.setNombre(tabla.getValueAt(fila, 0).toString()); u.setApellido(tabla.getValueAt(fila, 1).toString());
            u.setTelefono(tabla.getValueAt(fila, 2).toString()); u.setEmail(tabla.getValueAt(fila, 3).toString());
            u.setUserName(tabla.getValueAt(fila, 4).toString()); u.setId(Integer.parseInt(tabla.getValueAt(fila, 5).toString()));
            if(dao.actualizar(u)) { JOptionPane.showMessageDialog(this, "Usuario actualizado correctamente."); cargarDatos(); } 
        } else { JOptionPane.showMessageDialog(this, "Seleccione un usuario de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE); }
    }

    private void eliminar() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            int confirm = JOptionPane.showConfirmDialog(this, "¿Seguro que desea eliminar este usuario?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION && dao.eliminar(Integer.parseInt(tabla.getValueAt(fila, 5).toString()))) {
                JOptionPane.showMessageDialog(this, "Usuario eliminado."); cargarDatos(); 
            }
        } else { JOptionPane.showMessageDialog(this, "Seleccione un usuario.", "Aviso", JOptionPane.WARNING_MESSAGE); }
    }
}