package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio2 {

    public void run() {
        System.out.println("--- Ejercicio 3.02: Inversion de caracteres ---");

        String[] casos = {"Java", "a b", "", "Hola 2026"};
        for (int i = 0; i < casos.length; i++) {
            String entrada = casos[i];
            String resultado = reverse(entrada);
            imprimirCaso(entrada, resultado);
        }
        System.out.println();
    }

    public String reverse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("El texto no puede ser nulo");
        }

        Deque<Character> pila = new ArrayDeque<>();
        for (int i = 0; i < text.length(); i++) {
            char actual = text.charAt(i);
            if (actual > 127) {
                throw new IllegalArgumentException("Solo se admiten caracteres ASCII");
            }
            pila.push(actual);
        }

        String invertida = "";
        while (!pila.isEmpty()) {
            invertida = invertida + pila.pop();
        }
        return invertida;
    }

    private void imprimirCaso(String entrada, String resultado) {
        System.out.println("\"" + entrada + "\" -> \"" + resultado + "\"");
    }
}