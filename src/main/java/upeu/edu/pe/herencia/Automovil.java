package upeu.edu.pe.herencia;

public class Automovil extends Vehiculo {

    private int numPuertas;

    public Automovil(String marca, String modelo, double consumo, int puertas) {
        super(marca, modelo, consumo);
        this.numPuertas = puertas;
    }
}