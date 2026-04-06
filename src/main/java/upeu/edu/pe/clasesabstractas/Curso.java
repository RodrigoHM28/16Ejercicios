package upeu.edu.pe.clasesabstractas;

import java.util.ArrayList;

public class Curso {

    private ArrayList<ContenidoCurso> contenidos = new ArrayList<>();

    public void agregarContenido(ContenidoCurso c) {
        contenidos.add(c);
    }

    public double progreso() {
        long hechos = contenidos.stream().filter(c -> c.completado).count();
        return (double) hechos / contenidos.size() * 100;
    }
}