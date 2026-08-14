package com.almacen.modelo;

public class Producto extends Entidad {
    private String nombreProducto, marcaProducto, categoriaProducto;
    private int precioProducto, stockProducto;

    public String getNombreProducto() { return nombreProducto; }
    public void setNombreProducto(String nombreProducto) { this.nombreProducto = nombreProducto; }
    public String getMarcaProducto() { return marcaProducto; }
    public void setMarcaProducto(String marcaProducto) { this.marcaProducto = marcaProducto; }
    public String getCategoriaProducto() { return categoriaProducto; }
    public void setCategoriaProducto(String categoriaProducto) { this.categoriaProducto = categoriaProducto; }
    public int getPrecioProducto() { return precioProducto; }
    public void setPrecioProducto(int precioProducto) { this.precioProducto = precioProducto; }
    public int getStockProducto() { return stockProducto; }
    public void setStockProducto(int stockProducto) { this.stockProducto = stockProducto; }

    @Override
    public Object[] toRow() {
        return new Object[]{nombreProducto, marcaProducto, categoriaProducto, precioProducto, stockProducto, id};
    }
}