package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio5 {

    public void run() {
        System.out.println("--- Ejercicio 3.05: Conversion decimal a binario ---");

        int[] casos = {13, 8, 0, 25};
        for (int i = 0; i < casos.length; i++) {
            int numero = casos[i];
            String binario = convertirABinario(numero);
            imprimirCaso(numero, binario);
        }
        System.out.println();
    }

    public String convertirABinario(int numero) {
        if (numero < 0) {
            throw new IllegalArgumentException("El numero debe ser mayor o igual a 0");
        }
        if (numero == 0) {
            return "0";
        }

        Deque<Integer> pila = new ArrayDeque<>();
        int actual = numero;
        while (actual > 0) {
            int residuo = actual % 2;
            pila.push(residuo);
            actual = actual / 2;
        }

        String resultado = "";
        while (!pila.isEmpty()) {
            resultado = resultado + pila.pop();
        }
        return resultado;
    }

    private void imprimirCaso(int entrada, String salida) {
        System.out.println(entrada + " -> " + salida);
    }
}