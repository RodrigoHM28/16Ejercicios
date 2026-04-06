package upeu.edu.pe.clasesabstractas;

public abstract class ContenidoCurso {

    protected String titulo;
    protected boolean completado = false;

    public ContenidoCurso(String titulo) {
        this.titulo = titulo;
    }

    public abstract void iniciar();
    public abstract boolean evaluar();
}