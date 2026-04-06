package upeu.edu.pe.arraylist;

import java.util.ArrayList;
import java.util.Collections;

public class ListaDeCompras {

    private ArrayList<String> productos = new ArrayList<>();

    public void agregarProducto(String producto) {
        if (!productos.contains(producto)) {
            productos.add(producto);
        }
    }

    public void eliminarProducto(String producto) {
        productos.remove(producto);
    }

    public boolean buscarProducto(String producto) {
        return productos.contains(producto);
    }

    public int contarProductos() {
        return productos.size();
    }

    public void ordenarAlfabeticamente() {
        Collections.sort(productos);
    }

    public void mostrar() {
        System.out.println(productos);
    }
}