package Clases;

import java.util.ArrayList;

public class Biblioteca {
    private String nombre;
    private ArrayList<Libro> libros;
    private ArrayList<Usuario> usuarios;

    public Biblioteca(String nombre, ArrayList<Usuario> usuarios, ArrayList<Libro> libros) {
        this.libros = libros;
        this.usuarios = usuarios;
        this.nombre = nombre;
    }

    public void prestarLibros(Libro libro, Usuario usuario) {
        if (libro.isDisponible()){
            libro.setDisponible(false);
            System.out.println("El libro " + libro.getTitulo() + " se ha asignado al usuario " + usuario.getNombre());
        }
        else System.out.println("El libro " + libro.getTitulo() + " no esta disponible");

    }
    public void devolverLibro(Libro libro, Usuario usuario) {
        if (!libro.isDisponible()){
            libro.setDisponible(true);
            System.out.println("El libro " + libro.getTitulo() + " se ha devuelto por el usuario " + usuario.getNombre());
        }
        else System.out.println("El libro " + libro.getTitulo() + " ya esta disponible");
    }
    public void mostrarLibrosDisponibles() {
        System.out.println("Los libros disponibles son: ");
        for (Libro libro : libros) {
            if (libro.isDisponible()) {
                System.out.println(libro.getTitulo());
            }
        }
    }
}
