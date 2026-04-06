package upeu.edu.pe.clasesabstractas;

public abstract class Multimedia {

    protected String titulo;
    protected String formato;
    protected int duracionSeg;

    public Multimedia(String titulo, String formato, int duracionSeg) {
        this.titulo = titulo;
        this.formato = formato;
        this.duracionSeg = duracionSeg;
    }

    public abstract void reproducir();
    public abstract void pausar();
    public abstract String obtenerInfo();

    public String resumen() {
        return titulo + " (" + formato + ") - " + duracionSeg + "s";
    }
}