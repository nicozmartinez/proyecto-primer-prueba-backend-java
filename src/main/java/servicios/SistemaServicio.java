package com.example.servicios;

import java.util.*;

import com.example.productos.*;
import com.example.pedidos.*;
import com.example.excepciones.StockInsuficienteException;

public class SistemaServicio {

    private List<Producto> productos = new ArrayList<>();
    private List<Pedido> pedidos = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void agregarProducto() {

        System.out.print("Nombre: ");
        String nombre = scanner.next();

        System.out.print("Precio: ");
        double precio = scanner.nextDouble();

        System.out.print("Stock: ");
        int stock = scanner.nextInt();

        Producto p = new Comida(nombre, precio, stock);
        productos.add(p);

        System.out.println("Producto agregado");
    }

    public void listarProductos() {
        productos.forEach(System.out::println);
    }

    public void buscarProducto() {

        System.out.print("ID: ");
        int id = scanner.nextInt();

        for (Producto p : productos) {
            if (p.getId() == id) {
                System.out.println(p);
                return;
            }
        }

        System.out.println("No encontrado");
    }

    public void actualizarProducto() {

        System.out.print("ID: ");
        int id = scanner.nextInt();

        for (Producto p : productos) {
            if (p.getId() == id) {

                System.out.print("Nuevo precio: ");
                p.setPrecio(scanner.nextDouble());

                System.out.print("Nuevo stock: ");
                p.setStock(scanner.nextInt());

                System.out.println("Actualizado");
                return;
            }
        }
    }

    public void eliminarProducto() {
        System.out.print("ID: ");
        int id = scanner.nextInt();

        productos.removeIf(p -> p.getId() == id);
    }

    public void crearPedido() {

        Pedido pedido = new Pedido();

        while (true) {

            System.out.print("ID producto (0 para salir): ");
            int id = scanner.nextInt();

            if (id == 0) break;

            System.out.print("Cantidad: ");
            int cant = scanner.nextInt();

            for (Producto p : productos) {

                if (p.getId() == id) {

                    try {
                        if (p.getStock() < cant) {
                            throw new StockInsuficienteException("Sin stock");
                        }

                        p.descontarStock(cant);

                        pedido.agregarLinea(new LineaPedido(p, cant));

                        System.out.println("Agregado al pedido");

                    } catch (StockInsuficienteException e) {
                        System.out.println(e.getMessage());
                    }

                    break;
                }
            }
        }

        pedidos.add(pedido);

        System.out.println("Pedido creado. Total: $" + pedido.total());
    }

    public void listarPedidos() {

        for (Pedido p : pedidos) {
            System.out.println("Pedido #" + p.getId() + " Total: $" + p.total());
        }
    }
}