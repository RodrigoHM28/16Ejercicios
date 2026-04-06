package upeu.edu.pe.enums;

public class Pedido {

    private EstadoPedido estado;

    public Pedido() {
        estado = EstadoPedido.PENDIENTE;
    }

    public void cambiarEstado(EstadoPedido nuevo) {
        if (estado.puedeTransicionarA(nuevo)) {
            estado = nuevo;
            System.out.println("Estado cambiado a: " + estado);
        } else {
            System.out.println("Transición inválida de " + estado + " a " + nuevo);
        }
    }

    public void mostrarEstado() {
        System.out.println(estado + " → " + estado.getDescripcion());
    }
}