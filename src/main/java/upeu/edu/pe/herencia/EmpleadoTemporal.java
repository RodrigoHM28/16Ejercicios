package upeu.edu.pe.herencia;

public class EmpleadoTemporal extends Empleado {

    private int horasTrabajadas;
    private double tarifaHora;

    public EmpleadoTemporal(String nombre, int id, int horas, double tarifa) {
        super(nombre, id, 0);
        this.horasTrabajadas = horas;
        this.tarifaHora = tarifa;
    }

    @Override
    public double calcularSalario() {
        return horasTrabajadas * tarifaHora;
    }
}