package com.example.proyecto_inventario.dao;

import com.example.proyecto_inventario.model.Categoria;
import java.sql.SQLException;
import java.util.List;

public interface CategoriaDAO {
    List<Categoria> listar() throws SQLException;

    void insertar(Categoria c) throws SQLException;

    void actualizar(Categoria c) throws SQLException;

    void eliminar(int id) throws SQLException;

    boolean tieneProductos(int idCategoria) throws SQLException;



}
