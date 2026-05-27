package servicios;

import java.util.*;

import productos.*;
import pedidos.*;
import excepciones.StockInsuficienteException;

public class SistemaServicio {

    private List<Producto> productos = new ArrayList<>();
    private List<Pedido> pedidos = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void agregarProducto() {

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        double precio = leerDouble("Precio: ");
        int stock = leerInt("Stock: ");

        Producto p = new Comida(nombre, precio, stock);
        productos.add(p);

        System.out.println("Producto agregado");
    }

    public void listarProductos() {
        productos.forEach(System.out::println);
    }

    public void buscarProducto() {

        int id = leerInt("ID: ");

        for (Producto p : productos) {
            if (p.getId() == id) {
                System.out.println(p);
                return;
            }
        }

        System.out.println("No encontrado");
    }

    public void actualizarProducto() {

        int id = leerInt("ID: ");

        for (Producto p : productos) {
            if (p.getId() == id) {

                p.setPrecio(leerDouble("Nuevo precio: "));
                p.setStock(leerInt("Nuevo stock: "));

                System.out.println("Actualizado");
                return;
            }
        }
    }

    public void eliminarProducto() {
        int id = leerInt("ID: ");
        productos.removeIf(p -> p.getId() == id);
    }

    public void crearPedido() {

        Pedido pedido = new Pedido();

        while (true) {

            int id = leerInt("ID producto (0 para salir): ");
            if (id == 0) break;

            int cant = leerInt("Cantidad: ");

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

    // 🔥 Métodos seguros (evitan InputMismatch)
    private int leerInt(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Número inválido");
            }
        }
    }

    private double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Número inválido");
            }
        }
    }
}