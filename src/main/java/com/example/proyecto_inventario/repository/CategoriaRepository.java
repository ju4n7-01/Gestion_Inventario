package com.example.proyecto_inventario.repository;

import com.example.proyecto_inventario.dao.CategoriaDAO;
import com.example.proyecto_inventario.dao.CategoriaDAOImpl;
import com.example.proyecto_inventario.model.Categoria;

import java.sql.SQLException;
import java.util.List;

public class CategoriaRepository {

    private final CategoriaDAO dao = new CategoriaDAOImpl();

    public List<Categoria> listar() throws SQLException {
        return dao.listar();
    }


    public void guardar(Categoria c) throws SQLException {
        if(c.getNombre().isBlank()){
            throw new IllegalArgumentException("Error, el nombre no puede estar vacio!");
        }
        dao.insertar(c);

    }


    public void actualizar(Categoria c) throws SQLException {
        if(c.getNombre().isBlank()){
            throw new IllegalArgumentException("Error, el nombre no es valido!.");
        }
        dao.actualizar(c);

    }


    public void eliminar(int id) throws SQLException {
        if(dao.tieneProductos(id) == true){
            throw new IllegalArgumentException("Error el id tiene contenido ");
        }
        else {
            dao.eliminar(id);
        }

    }


}
