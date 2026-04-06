package upeu.edu.pe.enums;

public class Main {
    public static void main(String[] args) {

        // ===== ESTADO PEDIDO =====
        System.out.println("=== PEDIDO ===");

        Pedido p = new Pedido();
        p.mostrarEstado();

        p.cambiarEstado(EstadoPedido.CONFIRMADO);
        p.cambiarEstado(EstadoPedido.EN_PREPARACION);
        p.cambiarEstado(EstadoPedido.ENVIADO);
        p.cambiarEstado(EstadoPedido.ENTREGADO);

        // intento inválido
        p.cambiarEstado(EstadoPedido.CANCELADO);


        // ===== CALCULADORA ENUM =====
        System.out.println("\n=== CALCULADORA ===");

        double a = 10;
        double b = 5;

        for (Operacion op : Operacion.values()) {
            System.out.println(a + " " + op.getSimbolo() + " " + b +
                    " = " + op.calcular(a, b));
        }
    }
}