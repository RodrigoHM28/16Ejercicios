package upeu.edu.pe.polimosrfismo2;

public class ImpuestoEspaña extends CalculadoraImpuesto {

    @Override
    public double calcularImpuesto(double monto) {
        return monto * 0.21;
    }

    @Override
    public String descripcion() {
        return "España 21%";
    }
}