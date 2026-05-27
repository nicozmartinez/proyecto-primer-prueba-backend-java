package com.example.pedidos;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private static int contador = 0;

    private int id;
    private List<LineaPedido> lineas = new ArrayList<>();

    public Pedido() {
        this.id = ++contador;
    }

    public int getId() {
        return id;
    }

    public List<LineaPedido> getLineas() {
        return lineas;
    }

    public void agregarLinea(LineaPedido linea) {
        lineas.add(linea);
    }

    public double total() {
        double suma = 0;
        for (LineaPedido l : lineas) {
            suma += l.subtotal();
        }
        return suma;
    }
}