//Encontrar el mínimo y el máximo en una cola.//

import java.util.LinkedList;

public class MinMaxCola {
    public static void main(String[] args) {
        LinkedList<Integer> cola = new LinkedList<>();
        cola.add(15);
        cola.add(7);
        cola.add(22);
        cola.add(3);

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int num : cola) {
            if (num < min) min = num;
            if (num > max) max = num;
        }

        System.out.println("Mínimo: " + min);
        System.out.println("Máximo: " + max);
    }
}
