package com.almacen.dao;
import java.util.List;

public interface OperacionesBase<T> {
    boolean insertar(T objeto);
    boolean actualizar(T objeto);
    boolean eliminar(int id);
    List<T> listarTodos();
}