package upeu.edu.pe.herencia;

public class Motocicleta extends Vehiculo {

    private int cilindrada;

    public Motocicleta(String marca, String modelo, double consumo, int cilindrada) {
        super(marca, modelo, consumo);
        this.cilindrada = cilindrada;
    }
}