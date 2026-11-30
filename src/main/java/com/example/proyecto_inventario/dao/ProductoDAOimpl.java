package com.example.proyecto_inventario.dao;

import com.example.proyecto_inventario.model.*;
import com.example.proyecto_inventario.util.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAOimpl implements ProductoDAO{

    @Override
    public List<Producto> listar() throws SQLException {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT p.id_producto, p.nombre, p.precio, p.stock, p.tipo, c.id_categoria, c.nombre AS cat_nombre, c.descripcion FROM producto p JOIN categoria c ON p.id_categoria = c.id_categoria";
        try(Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            while (rs.next()){

                Categoria cat = new Categoria(

                        rs.getInt("id_categoria"),
                        rs.getString("cat_nombre"),
                        rs.getString("descripcion"));


                String tipo = rs.getString("tipo");
                Producto p;

                if (tipo.equals("FISICO")) {
                    p = new ProductoFisico(rs.getInt("id_producto"), rs.getString("nombre"),
                            rs.getDouble("precio"), rs.getInt("stock"), cat);
                } else if (tipo.equals("DIGITAL")) {
                    p = new ProductoDigital(rs.getInt("id_producto"), rs.getString("nombre"),
                            rs.getDouble("precio"), rs.getInt("stock"), cat);
                } else {
                    p = new ProductoServicio(rs.getInt("id_producto"), rs.getString("nombre"),
                            rs.getDouble("precio"), rs.getInt("stock"), cat);
                }

                productos.add(p);



            }

        }
        return productos;

    }

    @Override
    public void insertar(Producto p) throws SQLException {
        String sql = "INSERT INTO producto (nombre, precio, stock, tipo , id_categoria) VALUES (?,?,?,?,?)";
        try(Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getStock());
            ps.setString(4, p.obtenerTipo());
            ps.setInt(5, p.getCategoria().getIdCategoria());
            ps.setInt(6,p.getIdProducto());
            ps.executeUpdate();
        }

    }

    @Override
    public void actualizar(Producto p) throws SQLException {
        String sql = "UPDATE producto SET nombre=?, precio=?, stock=?, id_categoria=? WHERE id_producto=?";
        try(Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getStock());
            ps.setString(4, p.obtenerTipo());
            ps.setInt(5, p.getCategoria().getIdCategoria());
            ps.executeUpdate();


        }

    }

    @Override
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM producto WHERE id_producto=?";
        try(Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setInt(1, id);
            ps.executeUpdate();




        }

    }
}
