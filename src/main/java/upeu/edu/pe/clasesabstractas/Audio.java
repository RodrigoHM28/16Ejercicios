package upeu.edu.pe.clasesabstractas;

public class Audio extends Multimedia {

    public Audio(String titulo, String formato, int duracionSeg) {
        super(titulo, formato, duracionSeg);
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo audio: " + titulo);
    }

    @Override
    public void pausar() {
        System.out.println("Audio pausado");
    }

    @Override
    public String obtenerInfo() {
        return "Audio → " + resumen();
    }
}