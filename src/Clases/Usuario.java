package Clases;

public class Usuario {
    private final String nombre;
    private int carnet;

    public Usuario(String nombre, int carnet) {
        this.nombre = nombre;
        this.carnet = carnet;
    }

    public String getNombre() {
        return nombre;
    }
}
