package paqueteEmpleado;

public class Empleado {

    private int id;
    private String nombre;
    private String apellido;
    private int salario;

    // Constructor
    public Empleado(int id, String nombre, String apellido, int salario) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.salario = salario;
    }

    // Métodos get
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    // Devuelve "nombre apellido"
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    public int getSalario() {
        return salario;
    }

    // Método set
    public void setSalario(int salario) {
        this.salario = salario;
    }

    // Salario anual = salario * 12
    public int getSalarioAnual() {
        return salario * 12;
    }

    // Aumentar salario en un porcentaje
    public int aumentarSalario(int porcentaje) {
        int aumento = salario * porcentaje / 100;
        salario += aumento;
        return salario;
    }

    @Override
    public String toString() {
        return "Empleado[id=" + id + ", nombre=" + getNombreCompleto() + ", salario=" + salario + "]";
    }
}
