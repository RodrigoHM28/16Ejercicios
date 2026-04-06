package upeu.edu.pe.clasesabstractas;

public class Video extends Multimedia {

    private String resolucion;

    public Video(String titulo, String formato, int duracionSeg, String resolucion) {
        super(titulo, formato, duracionSeg);
        this.resolucion = resolucion;
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo video: " + titulo + " en " + resolucion);
    }

    @Override
    public void pausar() {
        System.out.println("Video pausado");
    }

    @Override
    public String obtenerInfo() {
        return "Video → " + resumen() + " | " + resolucion;
    }
}