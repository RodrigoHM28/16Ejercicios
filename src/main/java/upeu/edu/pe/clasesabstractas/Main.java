package upeu.edu.pe.clasesabstractas;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // ===== MULTIMEDIA =====
        System.out.println("=== MULTIMEDIA ===");

        ArrayList<Multimedia> multimedia = new ArrayList<>();
        multimedia.add(new Audio("Canción", "mp3", 180));
        multimedia.add(new Video("Película", "mp4", 7200, "1080p"));
        multimedia.add(new Imagen("Foto", "jpg"));

        for (Multimedia m : multimedia) {
            m.reproducir(); // polimorfismo
            System.out.println(m.obtenerInfo());
        }

        // ===== E-LEARNING =====
        System.out.println("\n=== E-LEARNING ===");

        Curso curso = new Curso();

        curso.agregarContenido(new VideoLeccion("POO"));
        curso.agregarContenido(new Lectura("Encapsulamiento"));
        curso.agregarContenido(new Quiz("Evaluación"));
        curso.agregarContenido(new Proyecto("Proyecto Final"));

        System.out.println("Progreso del curso: " + curso.progreso() + "%");
    }
}