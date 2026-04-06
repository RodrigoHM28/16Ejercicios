package upeu.edu.pe.herencia;

public class Gerente extends Empleado {

    private double bonoGerencial;

    public Gerente(String nombre, int id, double salarioBase, double bono) {
        super(nombre, id, salarioBase);
        this.bonoGerencial = bono;
    }

    @Override
    public double calcularSalario() {
        return super.calcularSalario() + bonoGerencial;
    }
}