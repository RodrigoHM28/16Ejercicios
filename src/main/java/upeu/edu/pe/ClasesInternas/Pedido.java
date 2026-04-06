package upeu.edu.pe.ClasesInternas;

public class Pedido {

    private EstadoPedido estado = EstadoPedido.PENDIENTE;

    public void cambiarEstado(EstadoPedido nuevo) {
        if (estado.puedeTransicionarA(nuevo)) {
            estado = nuevo;
            System.out.println("Estado: " + estado);
        } else {
            System.out.println("Cambio inválido: " + estado + " → " + nuevo);
        }
    }
}