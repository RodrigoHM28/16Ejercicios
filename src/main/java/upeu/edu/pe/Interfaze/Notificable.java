package upeu.edu.pe.Interfaze;

public interface Notificable {

    String getContacto();

    default void notificar(String mensaje) {
        System.out.println("Notificación a " + getContacto() + ": " + mensaje);
    }
}