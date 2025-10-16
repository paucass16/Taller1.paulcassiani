package ecomarket;

public class Compra {
    private Cliente cliente;
    private Producto producto;
    private int cantidad;

    // Constructor parametrizado
    public Compra(Cliente cliente, Producto producto, int cantidad) {
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    // Procesa la compra del cliente
    public void procesarCompra() {
        if (cliente.descontarSaldo(producto.getPrecio() * cantidad)) {
            if (producto.disminuirStock(cantidad)) {
                System.out.println("Compra realizada exitosamente.");
            }
        }
    }

    // Si no se indica la cantidad, asumimos que es 1
    public void procesarCompra(int cantidad) {
        this.cantidad = cantidad;
        procesarCompra();
    }
}
