package upeu.edu.pe.clasesabstractas;

public class Imagen extends Multimedia {

    public Imagen(String titulo, String formato) {
        super(titulo, formato, 0);
    }

    @Override
    public void reproducir() {
        System.out.println("Mostrando imagen: " + titulo);
    }

    @Override
    public void pausar() {
        System.out.println("Imagen no se pausa");
    }

    @Override
    public String obtenerInfo() {
        return "Imagen → " + resumen();
    }
}