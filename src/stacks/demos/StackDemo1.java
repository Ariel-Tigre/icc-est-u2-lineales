package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo1 {

    public void run() {
        System.out.println("=== 2.1 Validacion de delimitadores ===");
        String[] inputs = {"([()])", "([()]", "", "(", ")", "a{b[c]}"};
        boolean[] expected = {true, false, true, false, false, true};

        for (int i = 0; i < inputs.length; i++) {
            try {
                boolean result = balanced(inputs[i]);
                check(result == expected[i]);
                System.out.println("\"" + inputs[i] + "\" -> " + (result ? "valido" : "invalido"));
            } catch (AssertionError | Exception e) {
                System.out.println("Error en prueba \"" + inputs[i] + "\": " + e.getMessage());
            }
        }
        System.out.println();
    }

    private void check(boolean ok) {
        if (!ok) {
            throw new AssertionError("Verificación fallida");
        }
    }

    private boolean balanced(String text) {
        Deque<Character> stack = new ArrayDeque<>();
        String open = "([{" , close = ")]}";

        for (char c : text.toCharArray()) {
            if (open.indexOf(c) >= 0) {
                stack.push(c);
            } else if (close.indexOf(c) >= 0) {
                int kind = close.indexOf(c);
                if (stack.isEmpty() || stack.pop() != open.charAt(kind)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}