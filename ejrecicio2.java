//Implementar una pila.//

class Pila {
    private int[] pila;
    private int top;
    private int max;

    public Pila(int tamaño) {
        pila = new int[tamaño];
        top = -1;
        max = tamaño;
    }

    public void push(int valor) {
        if (top >= max - 1) {
            System.out.println("Pila llena");
        } else {
            pila[++top] = valor;
        }
    }

    public int pop() {
        if (top < 0) {
            System.out.println("Pila vacía");
            return -1;
        } else {
            return pila[top--];
        }
    }

    public boolean estaVacia() {
        return top < 0;
    }
}

public class TestPila {
    public static void main(String[] args) {
        Pila pila = new Pila(5);

        pila.push(10);
        pila.push(20);
        pila.push(30);

        while (!pila.estaVacia()) {
            System.out.println(pila.pop());
        }
    }
}
