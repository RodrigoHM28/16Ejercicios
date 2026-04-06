package upeu.edu.pe.clasesabstractas;

public class Lectura extends ContenidoCurso {

    public Lectura(String titulo) {
        super(titulo);
    }

    @Override
    public void iniciar() {
        System.out.println("Leyendo: " + titulo);
        completado = true;
    }

    @Override
    public boolean evaluar() {
        return true;
    }
}