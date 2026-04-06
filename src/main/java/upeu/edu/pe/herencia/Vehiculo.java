package upeu.edu.pe.herencia;

public class Vehiculo {

    protected String marca;
    protected String modelo;
    protected double consumoKmLitro;

    public Vehiculo(String marca, String modelo, double consumo) {
        this.marca = marca;
        this.modelo = modelo;
        this.consumoKmLitro = consumo;
    }

    public double costoViaje(double km, double precioLitro) {
        return (km / consumoKmLitro) * precioLitro;
    }

    public String descripcion() {
        return marca + " " + modelo;
    }
}