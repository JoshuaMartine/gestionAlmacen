package com.almacen.dao;

import com.almacen.conexion.ConexionDB;
import com.almacen.modelo.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO implements OperacionesBase<Usuario> {
    private Connection con = ConexionDB.getInstancia().getConexion();

    public boolean login(String username, String password) {
        String sql = "SELECT * FROM usuarios WHERE UserName = ? AND Password = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            return ps.executeQuery().next();
        } catch (SQLException e) { return false; }
    }

    @Override
    public boolean insertar(Usuario obj) {
        String sql = "INSERT INTO usuarios (UserName, Nombre, Apellido, Telefono, Email, Password) VALUES (?,?,?,?,?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, obj.getUserName());
            ps.setString(2, obj.getNombre());
            ps.setString(3, obj.getApellido());
            ps.setString(4, obj.getTelefono());
            ps.setString(5, obj.getEmail());
            ps.setString(6, obj.getPassword());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    @Override
    public List<Usuario> listarTodos() {
        List<Usuario> lista = new ArrayList<>();
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery("SELECT * FROM usuarios")) {
            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("idUser"));
                u.setUserName(rs.getString("UserName"));
                u.setNombre(rs.getString("Nombre"));
                u.setApellido(rs.getString("Apellido"));
                u.setTelefono(rs.getString("Telefono"));
                u.setEmail(rs.getString("Email"));
                lista.add(u);
            }
        } catch (SQLException e) {}
        return lista;
    }

    @Override
    public boolean actualizar(Usuario obj) {
        String sql = "UPDATE usuarios SET Nombre=?, Apellido=?, Telefono=?, Email=?, UserName=? WHERE idUser=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, obj.getNombre());
            ps.setString(2, obj.getApellido());
            ps.setString(3, obj.getTelefono());
            ps.setString(4, obj.getEmail());
            ps.setString(5, obj.getUserName());
            ps.setInt(6, obj.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    @Override
    public boolean eliminar(int id) {
        try (PreparedStatement ps = con.prepareStatement("DELETE FROM usuarios WHERE idUser=?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }
}