package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class StackEjercicio1 {

    public void run() {
        System.out.println("--- Ejercicio 3.01: Registro de numeros ---");

        String[] ops1 = {"push", "push", "peek", "pop", "size"};
        int[] vals1 = {4, 7, 0, 0, 0};
        imprimirCaso("Caso 1", ops1, vals1, procesar(ops1, vals1));

        String[] ops2 = {"pop", "peek"};
        int[] vals2 = {0, 0};
        imprimirCaso("Caso 2", ops2, vals2, procesar(ops2, vals2));

        String[] opsExtra = {"push", "peek", "push", "pop", "pop", "size"};
        int[] valsExtra = {15, 0, 25, 0, 0, 0};
        imprimirCaso("Caso extra", opsExtra, valsExtra, procesar(opsExtra, valsExtra));

        System.out.println();
    }

    private List<String> procesar(String[] comandos, int[] valores) {
        Deque<Integer> pila = new ArrayDeque<>();
        List<String> salida = new ArrayList<>();

        for (int i = 0; i < comandos.length; i++) {
            String cmd = comandos[i];

            if (cmd.equals("push")) {
                pila.push(valores[i]);
            } else if (cmd.equals("peek")) {
                if (pila.isEmpty()) {
                    salida.add("Pila vacía");
                } else {
                    salida.add("" + pila.peek());
                }
            } else if (cmd.equals("pop")) {
                if (pila.isEmpty()) {
                    salida.add("Pila vacía");
                } else {
                    salida.add("" + pila.pop());
                }
            } else if (cmd.equals("size")) {
                salida.add("" + pila.size());
            }
        }

        return salida;
    }

    private void imprimirCaso(String nombre, String[] comandos, int[] valores, List<String> salida) {
        System.out.print(nombre + " [");
        for (int i = 0; i < comandos.length; i++) {
            if (comandos[i].equals("push")) {
                System.out.print("push " + valores[i]);
            } else {
                System.out.print(comandos[i]);
            }
            if (i < comandos.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("] -> ");
        for (int i = 0; i < salida.size(); i++) {
            System.out.print(salida.get(i));
            if (i < salida.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}