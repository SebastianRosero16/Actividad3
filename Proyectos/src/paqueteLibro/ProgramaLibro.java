package paqueteLibro;

public class ProgramaLibro {

    public static void main(String[] args) {
        // Crear autor
        Autor autor1 = new Autor("Gabriel García Márquez", "gabriel@gabo.com", 'm');

        // Crear libros (usando ambos constructores)
        Libro libro1 = new Libro("Cien años de soledad", autor1, 45.50);
        Libro libro2 = new Libro("El amor en los tiempos del cólera", autor1, 39.99, 5);

        // Mostrar datos
        System.out.println(libro1);
        System.out.println(libro2);

        // Usar getters
        System.out.println("\nNombre libro1: " + libro1.getNombre());
        System.out.println("Autor libro1: " + libro1.getAutor().getNombre());
        System.out.println("Precio libro2: " + libro2.getPrecio());
        System.out.println("Cantidad libro2: " + libro2.getQty());

        // Modificar precio y cantidad
        libro1.setPrecio(48.0);
        libro1.setQty(10);

        System.out.println("\nDespués de modificar precio y cantidad de libro1:");
        System.out.println(libro1);
    }
}
