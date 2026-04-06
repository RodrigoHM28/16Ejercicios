package upeu.edu.pe.polimosrfismo2;

public class ImpuestoMexico extends CalculadoraImpuesto {

    @Override
    public double calcularImpuesto(double monto) {
        return monto * 0.16;
    }

    @Override
    public String descripcion() {
        return "México 16%";
    }
}