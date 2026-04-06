package upeu.edu.pe.Interfaze;

import java.util.ArrayList;
import java.util.Collections;

public class Main{
    public static void main(String[] args) {

        // ===== EMPLEADOS =====
        System.out.println("=== EMPLEADOS ===");

        ArrayList<Empleado> empleados = new ArrayList<>();

        empleados.add(new Empleado("Carlos", 2500, 5));
        empleados.add(new Empleado("Ana", 3000, 2));
        empleados.add(new Empleado("Luis", 2000, 8));

        // 🔹 Orden por salario (Comparable)
        System.out.println("\nOrden por salario:");
        Collections.sort(empleados);
        empleados.forEach(System.out::println);

        // 🔹 Orden por nombre (Comparator)
        System.out.println("\nOrden por nombre:");
        Collections.sort(empleados, Empleado.porNombre);
        empleados.forEach(System.out::println);

        // 🔹 Orden por antigüedad (Comparator)
        System.out.println("\nOrden por antigüedad:");
        Collections.sort(empleados, Empleado.porAntiguedad);
        empleados.forEach(System.out::println);


        // ===== DELIVERY =====
        System.out.println("\n=== DELIVERY ===");

        Repartidor r = new Repartidor("Juan");

        r.calificar(5);
        r.calificar(4);
        r.calificar(3);

        System.out.println("Promedio: " + r.getPromedio());

        // método default de la interface
        r.notificar("Nuevo pedido asignado");
    }
}