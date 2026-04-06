package upeu.edu.pe.ClasesInternas;

import java.util.ArrayList;

public class Usuario {

    private String nombre;
    private ArrayList<Publicacion> publicaciones = new ArrayList<>();

    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    public void crearPublicacion(String contenido) {
        publicaciones.add(new Publicacion(contenido));
    }

    public Publicacion getPublicacion(int i) {
        return publicaciones.get(i);
    }

    public void mostrar() {
        System.out.println("Usuario: " + nombre);
        for (Publicacion p : publicaciones) {
            p.mostrar();
        }
    }

    // 🔥 INNER CLASS
    public class Publicacion {
        private String contenido;
        private ArrayList<String> comentarios = new ArrayList<>();

        public Publicacion(String contenido) {
            this.contenido = contenido;
        }

        public void agregarComentario(String c) {
            comentarios.add(c);
        }

        public void mostrar() {
            System.out.println("Post: " + contenido);
            for (String c : comentarios) {
                System.out.println(" - " + c);
            }
        }
    }
}