package upeu.edu.pe.herencia;

public class Main {
    public static void main(String[] args) {

        // ===== EMPLEADOS =====
        Empleado e1 = new EmpleadoFijo("Juan", 1, 1000, 200);
        Empleado e2 = new EmpleadoTemporal("Ana", 2, 40, 15);
        Empleado e3 = new Gerente("Luis", 3, 2000, 500);

        System.out.println(e1.calcularSalario());
        System.out.println(e2.calcularSalario());
        System.out.println(e3.calcularSalario());

        // ===== VEHÍCULOS =====
        Vehiculo v1 = new Automovil("Toyota", "Corolla", 15, 4);
        Vehiculo v2 = new Autobus("Volvo", "X1", 5, 2);
        Vehiculo v3 = new Motocicleta("Yamaha", "R15", 40, 150);

        System.out.println(v1.costoViaje(100, 5));
        System.out.println(v2.costoViaje(100, 5));
        System.out.println(v3.costoViaje(100, 5));
    }
}