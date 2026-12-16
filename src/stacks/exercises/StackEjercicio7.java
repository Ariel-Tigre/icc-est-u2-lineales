package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio7 {

    public void run() {
        System.out.println("--- Ejercicio 3.07: Eliminacion de un valor ---");

        probarCaso("Caso 1", new int[]{2, 4, 2, 7}, 2);
        probarCaso("Caso 2", new int[]{1, 3}, 8);
        probarCaso("Caso 3", new int[]{5, 5}, 5);
        probarCaso("Caso extra", new int[]{3, 7, 3, 9, 3}, 3);
        System.out.println();
    }

    public int eliminarValor(Deque<Integer> pila, int objetivo) {
        if (pila == null) {
            throw new IllegalArgumentException("La pila no puede ser nula");
        }

        Deque<Integer> auxiliar = new ArrayDeque<>();
        int eliminados = 0;

        while (!pila.isEmpty()) {
            int actual = pila.pop();
            if (actual == objetivo) {
                eliminados++;
            } else {
                auxiliar.push(actual);
            }
        }

        while (!auxiliar.isEmpty()) {
            pila.push(auxiliar.pop());
        }

        return eliminados;
    }

    private Deque<Integer> crearPila(int[] valoresBaseATope) {
        Deque<Integer> pila = new ArrayDeque<>();
        for (int i = 0; i < valoresBaseATope.length; i++) {
            pila.push(valoresBaseATope[i]);
        }
        return pila;
    }

    private void probarCaso(String etiqueta, int[] valores, int objetivo) {
        Deque<Integer> pila = crearPila(valores);
        int cantidad = eliminarValor(pila, objetivo);

        System.out.print(etiqueta + " ");
        imprimirArreglo(valores);
        System.out.print("; objetivo=" + objetivo + " -> Estado final: ");
        imprimirPilaBaseATope(pila);
        System.out.println("; cantidad=" + cantidad);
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