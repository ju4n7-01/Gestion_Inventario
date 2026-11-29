package com.example.proyecto_inventario.repository;

import com.example.proyecto_inventario.model.Producto;

import java.util.ArrayList;

public class ProductoRepository {

    private ArrayList<Producto> productos = new ArrayList<>();


    public void agregar(Producto p){
        if(p == null){
            throw new IllegalArgumentException("Error, el producto no puede estar vacio!.");
        }
        productos.add(p);
    }

    public ArrayList<Producto> listar(){
        return productos;
    }


    public ArrayList<Producto> buscarProducto(String nombre){
        ArrayList<Producto> resultado = new ArrayList<>();

        for(Producto p : productos){

            if(p.getNombre().toLowerCase().contains(nombre.toLowerCase())){
                resultado.add(p);
            }



        }
        return resultado;
    }

    public ArrayList<Producto> buscarProducto(String nombre, int idCategoria){

        ArrayList<Producto> resultado = new ArrayList<>();

        for(Producto p: productos){

            if(p.getNombre().toLowerCase().contains(nombre.toLowerCase()) && p.getCategoria().getIdCategoria()== idCategoria){
                resultado.add(p);




            }


        }

        return resultado;

    }

    public double calcularValorTotal() {
        double total = 0;
        for(Producto p : productos){
            total += p.calcularValorInventario();
        }
        return total;
    }


}
