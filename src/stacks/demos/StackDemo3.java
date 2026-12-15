package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo3 {

    public void run() {
        System.out.println("=== 2.3 Evaluacion de expresiones posfijas ===");
        String[] inputs = {
            "8 3 - 2 *",
            "7 2 /",
            "-4 2 *",
            "5",
            "2 +",
            "2 3",
            "4 0 /",
            "x"
        };

        for (String expr : inputs) {
            try {
                int result = evaluate(expr);
                System.out.println("\"" + expr + "\" -> " + result);
            } catch (NumberFormatException e) {
                System.out.println("\"" + expr + "\" -> NumberFormatException");
            } catch (IllegalArgumentException e) {
                System.out.println("\"" + expr + "\" -> Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("\"" + expr + "\" -> Error: " + e.getMessage());
            }
        }
        System.out.println();
    }

    private int evaluate(String expression) {
        if (expression.isBlank()) {
            throw new IllegalArgumentException("expresión vacía");
        }

        Deque<Integer> stack = new ArrayDeque<>();
        for (String token : expression.strip().split("\\s+")) {
            if (!token.equals("+") && !token.equals("-")
                    && !token.equals("*") && !token.equals("/")) {
                stack.push(Integer.parseInt(token));
                continue;
            }
            if (stack.size() < 2) {
                throw new IllegalArgumentException("operandos insuficientes");
            }
            int right = stack.pop();
            int left = stack.pop();
            int result;
            switch (token) {
                case "+":
                    result = left + right;
                    break;
                case "-":
                    result = left - right;
                    break;
                case "*":
                    result = left * right;
                    break;
                default:
                    if (right == 0) {
                        throw new IllegalArgumentException("división por cero");
                    }
                    result = left / right;
            }
            stack.push(result);
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("operandos sobrantes");
        }
        return stack.pop();
    }
}