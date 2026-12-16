package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio6 {

    public void run() {
        System.out.println("--- Ejercicio 3.06: Copia independiente de una pila ---");

        probarCaso("Caso 1", new int[]{1, 2, 3});
        probarCaso("Caso 2", new int[]{});
        probarCaso("Caso 3", new int[]{5, 5});
        probarCaso("Caso extra", new int[]{10, 20, 30, 40});
        System.out.println();
    }

    public Deque<Integer> copiarPila(Deque<Integer> original) {
        if (original == null) {
            throw new IllegalArgumentException("La pila original no puede ser nula");
        }

        Deque<Integer> auxiliar = new ArrayDeque<>();
        while (!original.isEmpty()) {
            auxiliar.push(original.pop());
        }

        Deque<Integer> copia = new ArrayDeque<>();
        while (!auxiliar.isEmpty()) {
            int elemento = auxiliar.pop();
            original.push(elemento);
            copia.push(elemento);
        }

        return copia;
    }

    private Deque<Integer> crearPila(int[] valoresBaseATope) {
        Deque<Integer> pila = new ArrayDeque<>();
        for (int i = 0; i < valoresBaseATope.length; i++) {
            pila.push(valoresBaseATope[i]);
        }
        return pila;
    }

    private void probarCaso(String etiqueta, int[] valores) {
        Deque<Integer> original = crearPila(valores);
        Deque<Integer> copia = copiarPila(original);

        System.out.print(etiqueta + " ");
        imprimirArreglo(valores);
        System.out.print(" -> Original: ");
        imprimirPilaBaseATope(original);
        System.out.print(", Copia: ");
        imprimirPilaBaseATope(copia);
        System.out.println();
    }

    private void imprimirArreglo(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }

    private void imprimirPilaBaseATope(Deque<Integer> pila) {
        int n = pila.size();
        int[] temp = new int[n];
        int idx = 0;
        for (int elem : pila) {
            temp[idx] = elem;
            idx++;
        }

        System.out.print("[");
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(temp[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }
}