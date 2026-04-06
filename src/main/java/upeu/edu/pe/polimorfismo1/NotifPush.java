package upeu.edu.pe.polimorfismo1;

public class NotifPush extends Notificacion {

    private String icono;

    public NotifPush(String destinatario, String mensaje, String icono) {
        super(destinatario, mensaje);
        this.icono = icono;
    }

    @Override
    public void enviar() {
        System.out.println("PUSH a " + destinatario + " | Icono: " + icono + " | Msg: " + mensaje);
    }
}