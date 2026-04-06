package upeu.edu.pe.clasesabstractas;

public class Proyecto extends ContenidoCurso {

    public Proyecto(String titulo) {
        super(titulo);
    }

    @Override
    public void iniciar() {
        System.out.println("Desarrollando proyecto: " + titulo);
    }

    @Override
    public boolean evaluar() {
        completado = true;
        return true;
    }
}