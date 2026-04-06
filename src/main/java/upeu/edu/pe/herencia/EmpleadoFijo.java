package upeu.edu.pe.herencia;

public class EmpleadoFijo extends Empleado {

    private double bonificacion;

    public EmpleadoFijo(String nombre, int id, double salarioBase, double bonificacion) {
        super(nombre, id, salarioBase);
        this.bonificacion = bonificacion;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + bonificacion;
    }
}