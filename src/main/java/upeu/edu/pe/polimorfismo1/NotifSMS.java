package upeu.edu.pe.polimorfismo1;

public class NotifSMS extends Notificacion {

    private String numeroTelefono;

    public NotifSMS(String destinatario, String mensaje, String numeroTelefono) {
        super(destinatario, mensaje);
        this.numeroTelefono = numeroTelefono;
    }

    @Override
    public void enviar() {
        System.out.println("SMS a " + numeroTelefono + " | Msg: " + mensaje);
    }
}