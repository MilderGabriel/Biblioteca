import Clases.Biblioteca;
import Clases.Libro;
import Clases.Usuario;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Usuario> usuarios = new ArrayList<>();
        usuarios.add(new Usuario("Gabriel",1440));
        usuarios.add(new Usuario("Valeria",1450));

        ArrayList<Libro> libros = new ArrayList<>();
        libros.add(new Libro("La divina comedia", "Dante Alighieri", true));
        libros.add(new Libro("100 años de soledad", "Gabriel Garcia Marquez", true));
        libros.add(new Libro("Hábitos Atómicos","James Clear", true));

        Biblioteca biblioteca = new Biblioteca("Biblioteca",usuarios,libros);

        biblioteca.prestarLibros(libros.get(1),usuarios.get(1));
        biblioteca.devolverLibro(libros.get(1), usuarios.get(1));
        biblioteca.prestarLibros(libros.get(0),usuarios.get(0));
        biblioteca.mostrarLibrosDisponibles();
        biblioteca.prestarLibros(libros.get(0),usuarios.get(1));
        biblioteca.mostrarLibrosDisponibles();

    }
}