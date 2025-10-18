//Invertir los elementos de una pila.//

import java.util.Stack;

public class InvertirPila {
    public static void main(String[] args) {
        Stack<Integer> pila = new Stack<>();
        pila.push(1);
        pila.push(2);
        pila.push(3);
        pila.push(4);

        Stack<Integer> invertida = new Stack<>();
        while (!pila.isEmpty()) {
            invertida.push(pila.pop());
        }

        System.out.println("Pila invertida:");
        while (!invertida.isEmpty()) {
            System.out.println(invertida.pop());
        }
    }
}
