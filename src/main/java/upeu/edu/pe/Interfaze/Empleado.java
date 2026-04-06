package upeu.edu.pe.Interfaze;

import java.util.Comparator;

public class Empleado implements Comparable<Empleado> {

    private String nombre;
    private double salario;
    private int aniosAntiguedad;

    public Empleado(String nombre, double salario, int aniosAntiguedad) {
        this.nombre = nombre;
        this.salario = salario;
        this.aniosAntiguedad = aniosAntiguedad;
    }

    // GETTERS
    public String getNombre() {
        return nombre;
    }

    public double getSalario() {
        return salario;
    }

    public int getAniosAntiguedad() {
        return aniosAntiguedad;
    }

    // 🔥 Comparable → orden natural (por salario)
    @Override
    public int compareTo(Empleado otro) {
        return Double.compare(this.salario, otro.salario);
    }

    // 🔥 Comparator → por nombre
    public static Comparator<Empleado> porNombre =
            (a, b) -> a.nombre.compareTo(b.nombre);

    // 🔥 Comparator → por antigüedad
    public static Comparator<Empleado> porAntiguedad =
            (a, b) -> Integer.compare(a.aniosAntiguedad, b.aniosAntiguedad);

    @Override
    public String toString() {
        return nombre + " | $" + salario + " | " + aniosAntiguedad + " años";
    }
}