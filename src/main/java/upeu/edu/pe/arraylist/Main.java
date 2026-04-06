package upeu.edu.pe.arraylist;

public class Main {
    public static void main(String[] args) {

        ListaDeCompras lista = new ListaDeCompras();
        lista.agregarProducto("Leche");
        lista.agregarProducto("Pan");
        lista.agregarProducto("Leche"); // duplicado

        lista.ordenarAlfabeticamente();
        lista.mostrar();

        System.out.println("Total: " + lista.contarProductos());
        System.out.println("Existe Pan: " + lista.buscarProducto("Pan"));

        Temperaturas t = new Temperaturas(28.5, 31.2, 29.8, 33.1, 30.5, 27.9, 35.0);

        System.out.println("Promedio: " + t.promedio());
        System.out.println("Máximo: " + t.maximo());
        System.out.println("Mínimo: " + t.minimo());
        System.out.println("Días > 30: " + t.diasSobre30());
        System.out.println("Tendencia: " + t.tendencia());
    }
}