package upeu.edu.pe.herencia;

public class Autobus extends Vehiculo {

    private int pisos;

    public Autobus(String marca, String modelo, double consumo, int pisos) {
        super(marca, modelo, consumo);
        this.pisos = pisos;
    }

    public int capacidadTotal() {
        return pisos * 40;
    }
}