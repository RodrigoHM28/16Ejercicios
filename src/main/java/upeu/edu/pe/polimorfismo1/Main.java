package upeu.edu.pe.polimorfismo1;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Notificacion> lista = new ArrayList<>();

        lista.add(new NotifEmail("rodrigo@mail.com", "Hola", "Saludo"));
        lista.add(new NotifSMS("Rodrigo", "Tu código es 1234", "987654321"));
        lista.add(new NotifPush("Rodrigo", "Tienes una alerta", "🔔"));

        // 🔥 POLIMORFISMO
        for (Notificacion n : lista) {
            n.enviar(); // cada objeto ejecuta SU versión
        }
    }
}