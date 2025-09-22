package paqueteFactura;

public class ProgramaItemFactura {

    public static void main(String[] args) {
        // Crear un item de factura
        ItemFactura item = new ItemFactura("A001", "Bolígrafo azul", 10, 0.75);

        // Mostrar atributos mediante getters
        System.out.println("ID: " + item.getId());
        System.out.println("Descripción: " + item.getDescripcion());
        System.out.println("Cantidad: " + item.getCantidad());
        System.out.println("Precio unitario: " + item.getPrecioUnitario());

        // Mostrar total (precioUnitario * cantidad)
        System.out.println("Total: " + item.getTotal());

        // Usar setCantidad y setPrecioUnitario
        item.setCantidad(20);
        item.setPrecioUnitario(0.70);
        System.out.println("Después de modificar cantidad y precio:");
        System.out.println("Cantidad: " + item.getCantidad());
        System.out.println("Precio unitario: " + item.getPrecioUnitario());
        System.out.println("Total: " + item.getTotal());

        // Mostrar toString()
        System.out.println(item);
    }
}
