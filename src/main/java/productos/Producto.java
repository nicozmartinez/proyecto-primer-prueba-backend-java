package productos;

public abstract class Producto {

    private static int contador = 0;

    protected int id;
    protected String nombre;
    protected double precio;
    protected int stock;

    public Producto(String nombre, double precio, int stock) {
        this.id = ++contador;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }

    public void setPrecio(double precio) { this.precio = precio; }
    public void setStock(int stock) { this.stock = stock; }

    public void descontarStock(int cantidad) {
        this.stock -= cantidad;
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return id + " | " + nombre + " | $" + precio + " | stock: " + stock + " | " + getTipo();
    }
}