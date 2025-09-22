package paqueteEmpleado;

public class ProgramaEmpleado {

    public static void main(String[] args) {
        // Crear un empleado
        Empleado emp1 = new Empleado(1, "Juan", "Pérez", 1000);

        // Mostrar nombre completo y salario
        System.out.println("Empleado: " + emp1.getNombreCompleto());
        System.out.println("Salario: " + emp1.getSalario());

        // Salario anual
        System.out.println("Salario anual: " + emp1.getSalarioAnual());

        // Aumentar salario 10%
        int nuevoSalario = emp1.aumentarSalario(10);
        System.out.println("Nuevo salario tras aumento del 10%: " + nuevoSalario);

        // Mostrar toString()
        System.out.println(emp1);

        // Cambiar salario con setSalario
        emp1.setSalario(2000);
        System.out.println("Salario modificado: " + emp1.getSalario());
    }
}
