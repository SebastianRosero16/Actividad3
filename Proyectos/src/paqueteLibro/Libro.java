package paqueteLibro;

public class Libro {

    private String nombre;
    private Autor autor;
    private double precio;
    private int qty = 0; // por defecto 0

    // Constructor: name, author, price (qty queda 0)
    public Libro(String nombre, Autor autor, double precio) {
        this.nombre = nombre;
        this.autor = autor;
        this.precio = precio;
    }

    // Constructor: name, author, price, qty
    public Libro(String nombre, Autor autor, double precio, int qty) {
        this.nombre = nombre;
        this.autor = autor;
        this.precio = precio;
        this.qty = qty;
    }

    // Getters y setters según UML
    public String getNombre() {
        return nombre;
    }

    public Autor getAutor() {
        return autor;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    // toString: debe reutilizar el toString() de Autor
    @Override
    public String toString() {
        return "Book[name=" + nombre + "," + autor.toString() + ",price=" + precio + ",qty=" + qty + "]";
    }
}
