package paqueteAutor;

public class ProgramaAutor {

    public static void main(String[] args) {
        // Crear un objeto Autor
        Autor a1 = new Autor("Sebastián", "sebastian@email.com", 'm');
        Autor a2 = new Autor("Laura", "laura@email.com", 'f');

        // Mostrar los autores
        System.out.println(a1);
        System.out.println(a2);

        // Consultar datos individuales
        System.out.println("\nNombre del autor 1: " + a1.getNombre());
        System.out.println("Email del autor 2: " + a2.getEmail());
        System.out.println("Género del autor 2: " + a2.getGenero());

        // Cambiar el email de un autor
        System.out.println("\nActualizando el email de Sebastián...");
        a1.setEmail("nuevoemail@correo.com");
        System.out.println(a1);
    }
}
