package paqueteAutor;

public class Autor {

    private String nombre;
    private String email;
    private char genero; // 'm' para masculino o 'f' para femenino

    // Constructor (sin valores por defecto)
    public Autor(String nombre, String email, char genero) {
        this.nombre = nombre;
        this.email = email;
        this.genero = genero;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public char getGenero() {
        return genero;
    }

    // Setter para modificar el email
    public void setEmail(String email) {
        this.email = email;
    }

    // Método toString
    @Override
    public String toString() {
        return "Author[name=" + nombre + ",email=" + email + ",gender=" + genero + "]";
    }
}
