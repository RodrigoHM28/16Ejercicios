package upeu.edu.pe.arraylist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Temperaturas {

    private ArrayList<Double> temps;

    public Temperaturas(Double... valores) {
        temps = new ArrayList<>(Arrays.asList(valores));
    }

    public double promedio() {
        return temps.stream().mapToDouble(Double::doubleValue).average().orElse(0);
    }

    public double maximo() {
        return Collections.max(temps);
    }

    public double minimo() {
        return Collections.min(temps);
    }

    public long diasSobre30() {
        return temps.stream().filter(t -> t > 30).count();
    }

    public String tendencia() {
        if (temps.get(temps.size() - 1) > temps.get(0)) {
            return "Subiendo";
        } else if (temps.get(temps.size() - 1) < temps.get(0)) {
            return "Bajando";
        } else {
            return "Estable";
        }
    }

    public void mostrar() {
        System.out.println(temps);
    }
}