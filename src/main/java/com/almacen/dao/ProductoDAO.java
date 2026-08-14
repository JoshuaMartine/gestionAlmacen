package com.almacen.dao;

import com.almacen.conexion.ConexionDB;
import com.almacen.modelo.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO implements OperacionesBase<Producto> {
    private Connection con = ConexionDB.getInstancia().getConexion();

    @Override
    public boolean insertar(Producto obj) {
        String sql = "INSERT INTO productos (NombreProducto, MarcaProducto, CategoriaProducto, PrecioProducto, StockProducto) VALUES (?,?,?,?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, obj.getNombreProducto());
            ps.setString(2, obj.getMarcaProducto());
            ps.setString(3, obj.getCategoriaProducto());
            ps.setInt(4, obj.getPrecioProducto());
            ps.setInt(5, obj.getStockProducto());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    @Override
    public List<Producto> listarTodos() {
        List<Producto> lista = new ArrayList<>();
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery("SELECT * FROM productos")) {
            while (rs.next()) {
                Producto p = new Producto();
                p.setId(rs.getInt("idProducto"));
                p.setNombreProducto(rs.getString("NombreProducto"));
                p.setMarcaProducto(rs.getString("MarcaProducto"));
                p.setCategoriaProducto(rs.getString("CategoriaProducto"));
                p.setPrecioProducto(rs.getInt("PrecioProducto"));
                p.setStockProducto(rs.getInt("StockProducto"));
                lista.add(p);
            }
        } catch (SQLException e) {}
        return lista;
    }

    @Override
    public boolean actualizar(Producto obj) {
        String sql = "UPDATE productos SET NombreProducto=?, MarcaProducto=?, CategoriaProducto=?, PrecioProducto=?, StockProducto=? WHERE idProducto=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, obj.getNombreProducto());
            ps.setString(2, obj.getMarcaProducto());
            ps.setString(3, obj.getCategoriaProducto());
            ps.setInt(4, obj.getPrecioProducto());
            ps.setInt(5, obj.getStockProducto());
            ps.setInt(6, obj.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    @Override
    public boolean eliminar(int id) {
        try (PreparedStatement ps = con.prepareStatement("DELETE FROM productos WHERE idProducto=?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }
}