package piezas;

public class PiezaAjedrez {
    String nombre;
    String movimiento;

    // Constructor

    public PiezaAjedrez(String nombre, String movimiento) {
        this.nombre = nombre;
        this.movimiento = movimiento;
    }

    // Metodo para mostrar nombre y movimiento
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Movimiento: " + movimiento);
    }
}
