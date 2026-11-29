package com.example.proyecto_inventario.model;

public class ProductoServicio extends Producto{

    public ProductoServicio(int idProducto, String nombre, double precio, int stock, Categoria categoria) {
        super(idProducto, nombre, precio, stock, categoria);
    }

    @Override
    public String obtenerTipo() {
        return "SERVICIO";
    }

    @Override
    public double calcularValorInventario() {
        return 0;
    }



}
