package com.example;
import java.util.Scanner;
import com.example.servicios.SistemaServicio;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        SistemaServicio sistema = new SistemaServicio();
        int opcion;

        do {
            System.out.println("\n===== SISTEMA DE GESTIÓN =====");
            System.out.println("1. Agregar producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Buscar producto");
            System.out.println("4. Actualizar producto");
            System.out.println("5. Eliminar producto");
            System.out.println("6. Crear pedido");
            System.out.println("7. Listar pedidos");
            System.out.println("8. Salir");

            System.out.print("Opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                opcion = -1;
            }

            switch (opcion) {

                case 1 -> sistema.agregarProducto();
                case 2 -> sistema.listarProductos();
                case 3 -> sistema.buscarProducto();
                case 4 -> sistema.actualizarProducto();
                case 5 -> sistema.eliminarProducto();
                case 6 -> sistema.crearPedido();
                case 7 -> sistema.listarPedidos();
                case 8 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }

        } while (opcion != 8);

        scanner.close();
    }
}