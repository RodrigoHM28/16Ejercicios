package upeu.edu.pe.Interfaze;

import java.util.ArrayList;

public class Repartidor implements Calificable, Notificable {

    private String nombre;
    private ArrayList<Integer> calificaciones = new ArrayList<>();

    public Repartidor(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void calificar(int estrellas) {
        calificaciones.add(estrellas);
    }

    @Override
    public double getPromedio() {
        return calificaciones.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0);
    }

    @Override
    public String getContacto() {
        return nombre;
    }
}