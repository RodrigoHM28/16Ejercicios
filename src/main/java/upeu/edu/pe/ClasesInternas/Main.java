package upeu.edu.pe.ClasesInternas;

public class Main {
    public static void main(String[] args) {

        // ===== EJERCICIO 33 =====
        System.out.println("=== PEDIDO ===");

        Pedido p = new Pedido();
        p.cambiarEstado(EstadoPedido.CONFIRMADO);
        p.cambiarEstado(EstadoPedido.EN_PREPARACION);
        p.cambiarEstado(EstadoPedido.ENVIADO);
        p.cambiarEstado(EstadoPedido.ENTREGADO);


        // ===== EJERCICIO 37 =====
        System.out.println("\n=== RED SOCIAL ===");

        Usuario u = new Usuario("Rodrigo");

        u.crearPublicacion("Hola mundo");
        u.crearPublicacion("Aprendiendo Java");

        u.getPublicacion(0).agregarComentario("Buen post!");
        u.getPublicacion(0).agregarComentario("Me gusta");

        u.getPublicacion(1).agregarComentario("Sigue así");

        u.mostrar();
    }
}