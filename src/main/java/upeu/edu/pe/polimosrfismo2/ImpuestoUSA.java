package upeu.edu.pe.polimosrfismo2;

public class ImpuestoUSA extends CalculadoraImpuesto {

    @Override
    public double calcularImpuesto(double monto) {
        return monto * 0.07;
    }

    @Override
    public String descripcion() {
        return "USA 7%";
    }
}