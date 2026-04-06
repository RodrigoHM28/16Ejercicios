package upeu.edu.pe.clasesabstractas;

public class Quiz extends ContenidoCurso {

    public Quiz(String titulo) {
        super(titulo);
    }

    @Override
    public void iniciar() {
        System.out.println("Iniciando quiz: " + titulo);
    }

    @Override
    public boolean evaluar() {
        completado = true;
        return true;
    }
}
