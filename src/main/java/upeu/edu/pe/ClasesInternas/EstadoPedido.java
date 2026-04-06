package upeu.edu.pe.ClasesInternas;

public enum EstadoPedido {

    PENDIENTE("Esperando confirmación"),
    CONFIRMADO("Pedido confirmado"),
    EN_PREPARACION("En preparación"),
    ENVIADO("En camino"),
    ENTREGADO("Entregado"),
    CANCELADO("Cancelado");

    private String descripcion;

    EstadoPedido(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean puedeTransicionarA(EstadoPedido nuevo) {
        switch (this) {
            case PENDIENTE:
                return nuevo == CONFIRMADO || nuevo == CANCELADO;
            case CONFIRMADO:
                return nuevo == EN_PREPARACION;
            case EN_PREPARACION:
                return nuevo == ENVIADO;
            case ENVIADO:
                return nuevo == ENTREGADO;
            default:
                return false;
        }
    }
}