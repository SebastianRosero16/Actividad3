package paqueteFactura;

public class ItemFactura {

    private String id;
    private String descripcion;
    private int cantidad;
    private double precioUnitario;

    // Constructor
    public ItemFactura(String id, String descripcion, int cantidad, double precioUnitario) {
        this.id = id;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    // Setter cantidad
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    // Setter precio unitario
    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    // getTotal(): precioUnitario * cantidad
    public double getTotal() {
        return precioUnitario * cantidad;
    }

    @Override
    public String toString() {
        return "ItemFactura[id=" + id + ",desc=" + descripcion + ",qty=" + cantidad + ",unitPrice=" + precioUnitario + "]";
    }
}
