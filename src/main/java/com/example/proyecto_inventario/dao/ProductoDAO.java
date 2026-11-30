package com.example.proyecto_inventario.dao;

import com.example.proyecto_inventario.model.Producto;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public interface ProductoDAO {

    List<Producto> listar() throws SQLException;

    void insertar(Producto p) throws SQLException;

    void actualizar(Producto p ) throws SQLException;

    void eliminar(int id ) throws SQLException;




}
