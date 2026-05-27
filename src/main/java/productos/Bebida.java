package com.example.productos;

public class Bebida extends Producto {

    public Bebida(String nombre, double precio, int stock) {
        super(nombre, precio, stock);
    }

    @Override
    public String tipo() {
        return "Bebida";
    }
}