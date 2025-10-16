package ecomarket;

public class Producto {
    private String nombre;
    private int precio;
    private static int stock = 0;
    private int id;

    // Constructor vacío
    public Producto() {}

    // Constructor parametrizado
    public Producto(String nombre, int precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.id = ++stock; // Genera un id único por cada producto
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public static int getStock() {
        return stock;
    }

    public int getId() {
        return id;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public static void setStock(int stock) {
        Producto.stock = stock;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Muestra la información del producto
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Stock disponible: " + stock);
        System.out.println("ID: " + id);
    }

    // Disminuye el stock si hay suficiente cantidad
    public boolean disminuirStock(int cantidad) {
        if (stock >= cantidad) {
            stock -= cantidad;
            return true;
        } else {
            System.out.println("No hay suficiente stock");
            return false;
        }
    }
}
