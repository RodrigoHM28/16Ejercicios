package upeu.edu.pe.polimorfismo1;

public class NotifEmail extends Notificacion {

    private String asunto;

    public NotifEmail(String destinatario, String mensaje, String asunto) {
        super(destinatario, mensaje);
        this.asunto = asunto;
    }

    @Override
    public void enviar() {
        System.out.println("EMAIL a " + destinatario + " | Asunto: " + asunto + " | Msg: " + mensaje);
    }
}