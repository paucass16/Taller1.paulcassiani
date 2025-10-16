package ecomarket;

public class Cliente {
    private String nombre; // Nombre del cliente
    private String correo; // Correo del cliente
    private int saldoDisponible; // Saldo disponible

    // Constructor vacío
    public Cliente() {}

    // Constructor parametrizado
    public Cliente(String nombre, String correo, int saldoDisponible) {
        this.nombre = nombre;
        this.correo = correo;
        this.saldoDisponible = saldoDisponible;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public int getSaldoDisponible() {
        return saldoDisponible;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setSaldoDisponible(int saldoDisponible) {
        this.saldoDisponible = saldoDisponible;
    }

    // Muestra el resumen del cliente
    public void mostrarResumen() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Correo: " + correo);
        System.out.println("Saldo disponible: " + saldoDisponible);
    }

    // Descuenta el saldo disponible si hay suficiente
    public boolean descontarSaldo(double monto) {
        if (saldoDisponible >= monto) {
            saldoDisponible -= monto;
            return true;
        } else {
            System.out.println("Saldo insuficiente");
            return false;
        }
    }
}
