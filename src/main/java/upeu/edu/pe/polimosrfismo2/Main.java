package upeu.edu.pe.polimosrfismo2;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<CalculadoraImpuesto> lista = new ArrayList<>();

        lista.add(new ImpuestoMexico());
        lista.add(new ImpuestoEspaña());
        lista.add(new ImpuestoUSA());

        for (CalculadoraImpuesto c : lista) {
            System.out.println(c.descripcion() + " → " + c.calcularImpuesto(1000));
        }
    }
}