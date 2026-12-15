package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo2 {

    public void run() {
        System.out.println("=== 2.2 Inversion del orden de palabras ===");
        String[] inputs = {"Java usa pilas", "uno dos tres", "uno dos", "Java", "", "   "};

        for (String input : inputs) {
            try {
                System.out.println("\"" + input + "\" -> \"" + reverse(input) + "\"");
            } catch (Exception e) {
                System.out.println("Error en prueba \"" + input + "\": " + e.getMessage());
            }
        }
        System.out.println();
    }

    private String reverse(String text) {
        String clean = text.strip();
        if (clean.isEmpty()) {
            return "";
        }

        Deque<String> stack = new ArrayDeque<>();
        for (String word : clean.split("\\s+")) {
            stack.push(word);
        }

        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            if (result.length() > 0) {
                result.append(" ");
            }
            result.append(stack.pop());
        }
        return result.toString();
    }
}