package upeu.edu.pe.enums;

public enum EstadoPedido {

    PENDIENTE("Esperando confirmación", "#FFA500"),
    CONFIRMADO("Pedido confirmado", "#2196F3"),
    EN_PREPARACION("En preparación", "#9C27B0"),
    ENVIADO("En camino", "#4CAF50"),
    ENTREGADO("Entregado", "#00BCD4"),
    CANCELADO("Cancelado", "#F44336");

    private String descripcion;
    private String color;

    // constructor (privado por defecto en enum)
    EstadoPedido(String descripcion, String color) {
        this.descripcion = descripcion;
        this.color = color;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getColor() {
        return color;
    }

    // 🔥 método de transición
    public boolean puedeTransicionarA(EstadoPedido nuevo) {
        switch (this) {
            case PENDIENTE:
                return nuevo == CONFIRMADO || nuevo == CANCELADO;
            case CONFIRMADO:
                return nuevo == EN_PREPARACION || nuevo == CANCELADO;
            case EN_PREPARACION:
                return nuevo == ENVIADO;
            case ENVIADO:
                return nuevo == ENTREGADO;
            case ENTREGADO:
            case CANCELADO:
                return false;
            default:
                return false;
        }
    }
}