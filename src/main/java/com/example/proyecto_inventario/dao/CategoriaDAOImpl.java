package com.example.proyecto_inventario.dao;

import com.example.proyecto_inventario.model.Categoria;
import com.example.proyecto_inventario.util.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAOImpl  implements CategoriaDAO{

    @Override
    public List<Categoria> listar() throws SQLException {
        List<Categoria> categorias = new ArrayList<>();
        String sql = "SELECT id_categoria, nombre, descripcion FROM categoria";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                categorias.add(new Categoria(
                        rs.getInt("id_categoria"),
                        rs.getString("nombre"),
                        rs.getString("descripcion")));
            }
        }
        return categorias;
    }

    @Override
    public void insertar(Categoria c) throws SQLException {

        String sql = "INSERT INTO categoria (nombre, descripcion) VALUES (?, ?)";
        try(Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);){

            ps.setString(1, c.getNombre());
            ps.setString(2, c.getDescripcion());
            ps.executeUpdate();
        }


    }

    @Override
    public void actualizar(Categoria c) throws SQLException {

        String sql = "UPDATE CATEGORIA SET nombre=?, descripcion=? WHERE id_categoria=?";
        try(Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);){

            ps.setString(1, c.getNombre());
            ps.setString(2, c.getDescripcion());
            ps.setInt(3, c.getIdCategoria());
            ps.executeUpdate();





        }

    }

    @Override
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM CATEGORIA WHERE id_categoria=?";
        try(Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setInt(1, id);
            ps.executeUpdate();
        }

    }

    @Override
    public boolean tieneProductos(int idCategoria) throws SQLException {
        String sql = "SELECT COUNT(*) FROM producto WHERE id_categoria = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCategoria);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }
}
