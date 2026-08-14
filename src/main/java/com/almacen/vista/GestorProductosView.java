package com.almacen.vista;

import com.almacen.dao.ProductoDAO;
import com.almacen.modelo.Producto;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GestorProductosView extends JFrame {
    private JTable tabla;
    private DefaultTableModel modelo;
    private ProductoDAO dao = new ProductoDAO();

    public GestorProductosView() {
        setTitle("Módulo de Productos"); setSize(1000, 650); 
        setDefaultCloseOperation(EXIT_ON_CLOSE); setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(new Color(245, 247, 250));
        
        JLabel lblTitulo = new JLabel("Inventario de Almacén");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24)); 
        lblTitulo.setForeground(new Color(44, 62, 80));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(25, 20, 5, 20));
        add(lblTitulo, BorderLayout.NORTH);
        
        modelo = new DefaultTableModel(new String[]{"Nombre", "Marca", "Categoría", "Precio", "Cantidad", "ID"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; } 
        };
        tabla = new JTable(modelo);
        tabla.setRowHeight(35); tabla.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        tabla.getTableHeader().setBackground(new Color(39, 174, 96)); // Verde distintivo
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        JScrollPane scroll = new JScrollPane(tabla); 
        scroll.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        add(scroll, BorderLayout.CENTER);
        
        tabla.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { if(e.getClickCount() == 2) mostrarFormulario(tabla.getSelectedRow()); }
        });
        
        JPanel pnlBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 20));
        pnlBotones.setBackground(new Color(245, 247, 250));
        
        JButton btnNuevo = crearBoton("Nuevo Producto", new Color(41, 128, 185)); 
        JButton btnVolver = crearBoton("Volver al Panel", new Color(149, 165, 166));
        
        btnNuevo.addActionListener(e -> mostrarFormulario(-1));
        btnVolver.addActionListener(e -> { new PrincipalView().setVisible(true); this.dispose(); });
        
        pnlBotones.add(btnVolver); pnlBotones.add(btnNuevo); 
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
        modelo.setRowCount(0); for (Producto p : dao.listarTodos()) { modelo.addRow(p.toRow()); }
    }

    private void mostrarFormulario(int fila) {
        JDialog form = new JDialog(this, fila >= 0 ? "Modificar Producto" : "Registrar Nuevo Producto", true);
        form.setSize(420, 550); form.setLocationRelativeTo(this); form.setResizable(false);
        form.getContentPane().setBackground(Color.WHITE);
        
        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 15)); 
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));
        
        JTextField txtNombre = agregarCampo(panel, "Nombre del Producto", fila, 0);
        JTextField txtMarca = agregarCampo(panel, "Marca", fila, 1);
        JTextField txtCat = agregarCampo(panel, "Categoría", fila, 2);
        JTextField txtPre = agregarCampo(panel, "Precio ($)", fila, 3);
        JTextField txtCant = agregarCampo(panel, "Cantidad Disponible", fila, 4);
        
        JPanel pnlAcciones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15)); 
        pnlAcciones.setBackground(Color.WHITE);
        
        JButton btnGuardar = crearBoton("Guardar", new Color(39, 174, 96)); 
        JButton btnEliminar = crearBoton("Eliminar", new Color(231, 76, 60)); 
        
        btnGuardar.addActionListener(e -> {
            try {
                if(txtNombre.getText().trim().isEmpty() || txtPre.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(form, "Llene todos los campos requeridos."); return;
                }
                Producto p = new Producto();
                p.setNombreProducto(txtNombre.getText()); p.setMarcaProducto(txtMarca.getText()); p.setCategoriaProducto(txtCat.getText());
                p.setPrecioProducto(Integer.parseInt(txtPre.getText())); p.setStockProducto(Integer.parseInt(txtCant.getText()));
                
                if (fila >= 0) { p.setId(Integer.parseInt(tabla.getValueAt(fila, 5).toString())); dao.actualizar(p); }
                else { dao.insertar(p); }
                
                cargarDatos(); form.dispose(); 
            } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(form, "Precio y Cantidad deben ser números."); }
        });
        
        btnEliminar.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(form, "¿Eliminar este producto?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION && fila >= 0) { 
                dao.eliminar(Integer.parseInt(tabla.getValueAt(fila, 5).toString())); 
                cargarDatos(); form.dispose(); 
            }
        });
        
        pnlAcciones.add(btnGuardar); if (fila >= 0) pnlAcciones.add(btnEliminar); 
        form.add(panel, BorderLayout.CENTER); form.add(pnlAcciones, BorderLayout.SOUTH);
        form.setVisible(true);
    }
    
    private JTextField agregarCampo(JPanel panel, String titulo, int fila, int col) {
        JTextField txt = new JTextField(fila >= 0 ? tabla.getValueAt(fila, col).toString() : "");
        txt.setBorder(BorderFactory.createTitledBorder(null, titulo, 0, 0, new Font("Segoe UI", Font.BOLD, 12), new Color(39, 174, 96))); 
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        panel.add(txt); return txt;
    }
}