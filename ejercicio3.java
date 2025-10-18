//Implementar una cola.//

import java.util.LinkedList;

class Cola {
    private LinkedList<Integer> lista = new LinkedList<>();

    public void enqueue(int valor) {
        lista.addLast(valor);
    }

    public int dequeue() {
        if (lista.isEmpty()) {
            System.out.println("Cola vacía");
            return -1;
        } else {
            return lista.removeFirst();
        }
    }

    public boolean estaVacia() {
        return lista.isEmpty();
    }
}

public class TestCola {
    public static void main(String[] args) {
        Cola cola = new Cola();

        cola.enqueue(5);
        cola.enqueue(10);
        cola.enqueue(15);

        while (!cola.estaVacia()) {
            System.out.println(cola.dequeue());
        }
    }
}
