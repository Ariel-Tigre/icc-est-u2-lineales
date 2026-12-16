package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio3 {

    public void run() {
        System.out.println("--- Ejercicio 3.03: Extraccion de los ultimos k elementos ---");

        int[] p1 = {1, 2, 3};
        probarCaso(p1, 2);

        int[] p2 = {1};
        probarCaso(p2, 5);

        int[] p3 = {1};
        probarCaso(p3, 0);

        int[] pExtra = {4, 8, 12, 16};
        probarCaso(pExtra, 2);

        System.out.println();
    }

    public int[] extraerUltimos(Deque<Integer> pila, int k) {
        if (pila == null || k < 0) {
            throw new IllegalArgumentException("Pila invalida o k negativo");
        }

        int cantidad = k;
        if (cantidad > pila.size()) {
            cantidad = pila.size();
        }

        int[] extraidos = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            extraidos[i] = pila.pop();
        }
        return extraidos;
    }

    private Deque<Integer> crearPila(int[] valoresBaseATope) {
        Deque<Integer> pila = new ArrayDeque<>();
        for (int i = 0; i < valoresBaseATope.length; i++) {
            pila.push(valoresBaseATope[i]);
        }
        return pila;
    }

    private void probarCaso(int[] baseATope, int k) {
        Deque<Integer> pila = crearPila(baseATope);
        int[] extraidos = extraerUltimos(pila, k);

        System.out.print("Pila ");
        imprimirArreglo(baseATope);
        System.out.print(", k=" + k + " -> Retorno: ");
        imprimirArreglo(extraidos);
        System.out.print("; Estado final: ");
        imprimirPilaBaseATope(pila);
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