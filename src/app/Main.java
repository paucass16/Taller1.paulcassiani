package app;

import ecomarket.*;

public class Main {
    public static void main(String[] args) {
        // Crear productos
        Producto producto1 = new Producto("maquillaje", 1000);
        Producto producto2 = new Producto("ropa", 1200);

        // Crear clientes
        Cliente cliente1 = new Cliente("pauleth", "pauleth@gmail.com", 5000);
        Cliente cliente2 = new Cliente("cassiani", "cassiani@gmail.com", 3000);

        // Mostrar información de los productos
        producto1.mostrarInfo();
        producto2.mostrarInfo();

        // Procesar compras
        Compra compra1 = new Compra(cliente1, producto1, 2); // Carlos compra 2 manzanas
        compra1.procesarCompra();

        Compra compra2 = new Compra(cliente2, producto2, 3); // Laura compra 3 peras
        compra2.procesarCompra();
    }
}
