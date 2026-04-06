package upeu.edu.pe.encapsulamiento;

public class Main {
    public static void main(String[] args) {

        // ===== Cuenta Bancaria =====
        CuentaBancaria c1 = new CuentaBancaria("Rodrigo", "001", 500);
        CuentaBancaria c2 = new CuentaBancaria("Ana", "002", 300);

        c1.depositar(200);
        c1.retirar(100);
        c1.transferir(c2, 150);

        System.out.println("Saldo c1: " + c1.getSaldo());
        System.out.println("Movimientos c1: " + c1.getMovimientos());

        System.out.println("Saldo c2: " + c2.getSaldo());
        System.out.println("Movimientos c2: " + c2.getMovimientos());

        // ===== Reloj Digital =====
        RelojDigital reloj = new RelojDigital(23, 59, 58);
        reloj.configurarAlarma(0, 0);

        for (int i = 0; i < 5; i++) {
            reloj.avanzarSegundo();
            System.out.println(reloj.mostrarFormato24h());

            if (reloj.verificarAlarma()) {
                System.out.println("¡Alarma activada!");
            }
        }
    }
}