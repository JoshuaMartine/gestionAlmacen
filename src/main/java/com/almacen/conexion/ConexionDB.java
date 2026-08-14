package com.almacen.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ConexionDB {
    private static ConexionDB instancia;
    private Connection conexion;

    // URL configurada para tu instancia JOSHUA\SQLEXPRESS
    private String url = "jdbc:sqlserver://localhost;instanceName=SQLEXPRESS;databaseName=gestionalmacen;encrypt=true;trustServerCertificate=true;";
    private String user = "sa"; 
    private String password = "121412"; // Pon la clave de tu usuario sa aquí

    private ConexionDB() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conexion = DriverManager.getConnection(url, user, password);
            System.out.println("¡Conexión a SQL Server local exitosa!");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error crítico de DB: " + e.getMessage());
            JOptionPane.showMessageDialog(null, 
                "No se pudo conectar a SQL Server.\nError: " + e.getMessage(), 
                "Error de Conexión", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    public static ConexionDB getInstancia() {
        if (instancia == null) {
            instancia = new ConexionDB();
        }
        return instancia;
    }

    public Connection getConexion() {
        return conexion;
    }
}