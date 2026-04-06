package upeu.edu.pe.clasesabstractas;

public class VideoLeccion extends ContenidoCurso {

    public VideoLeccion(String titulo) {
        super(titulo);
    }

    @Override
    public void iniciar() {
        System.out.println("Viendo video: " + titulo);
        completado = true;
    }

    @Override
    public boolean evaluar() {
        return true;
    }
}