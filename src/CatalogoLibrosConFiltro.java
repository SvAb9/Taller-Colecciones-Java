import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CatalogoLibrosConFiltro {

    static class Libro {
        private String titulo;
        private String autor;
        private int año;
        private String isbn;

        public Libro(String titulo, String autor, int año, String isbn) {
            this.titulo = titulo;
            this.autor = autor;
            this.año = año;
            this.isbn = isbn;
        }

        // Getters
        public String getTitulo() { return titulo; }
        public String getAutor() { return autor; }
        public int getAño() { return año; }
        public String getISBN() { return isbn; }

        @Override
        public String toString() {
            return titulo + " - " + autor + " (" + año + "), ISBN: " + isbn;
        }
    }


    static class Biblioteca {
        private ArrayList<Libro> libros;

        public Biblioteca() {
            this.libros = new ArrayList<>();
        }

        public void agregarLibro(Libro libro) {
            libros.add(libro);
        }

        public void eliminarLibroISBN(String isbn) {
            libros.removeIf(libro -> libro.getISBN().equals(isbn));
        }

        public List<Libro> buscarPorAutor(String autor) {
            return libros.stream()
                    .filter(l -> l.getAutor().equalsIgnoreCase(autor))
                    .toList();
        }

        public List<Libro> listarPorAnioAsc() {
            return libros.stream()
                    .sorted(Comparator.comparingInt(Libro::getAño))
                    .toList();
        }

        public List<Libro> cincoMasRecientes() {
            return libros.stream()
                    .sorted(Comparator.comparingInt(Libro::getAño).reversed())
                    .limit(5)
                    .toList();
        }
    }


    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        biblioteca.agregarLibro(new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, "111"));
        biblioteca.agregarLibro(new Libro("1984", "George Orwell", 1949, "222"));
        biblioteca.agregarLibro(new Libro("El amor en los tiempos del cólera", "Gabriel García Márquez", 1985, "333"));
        biblioteca.agregarLibro(new Libro("Don Quijote", "Miguel de Cervantes", 1605, "444"));
        biblioteca.agregarLibro(new Libro("La sombra del viento", "Carlos Ruiz Zafón", 2001, "555"));
        biblioteca.agregarLibro(new Libro("El juego del ángel", "Carlos Ruiz Zafón", 2008, "666"));

        System.out.println("Libros por año ascendente:");
        biblioteca.listarPorAnioAsc().forEach(System.out::println);

        System.out.println("Libros de Gabriel García Márquez:");
        biblioteca.buscarPorAutor("gabriel garcía márquez").forEach(System.out::println);

        System.out.println("Cinco más recientes:");
        biblioteca.cincoMasRecientes().forEach(System.out::println);

        System.out.println("Eliminando ISBN 222 (1984)...");
        biblioteca.eliminarLibroISBN("222");
        biblioteca.listarPorAnioAsc().forEach(System.out::println);
    }
}
