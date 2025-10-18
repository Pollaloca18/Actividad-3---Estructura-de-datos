//contar la cantidad de elementos en una lista enlazada.// 

import java.util.LinkedList;

public class ContarListaEnlazada {
    public static void main(String[] args) {
        LinkedList<String> lista = new LinkedList<>();
        lista.add("Elemento 1");
        lista.add("Elemento 2");
        lista.add("Elemento 3");
        
        int cantidad = lista.size();

        System.out.println("La lista contiene " + cantidad + " elementos.");
    }
}
