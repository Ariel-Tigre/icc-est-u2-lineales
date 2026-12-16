package stacks.exercises;

public class StackEjercicio4 {

    public void run() {
        System.out.println("--- Ejercicio 3.04: Pila de capacidad fija ---");

        escenario1();
        escenario2();
        escenarioExtra();

        System.out.println();
    }

    private void escenario1() {
        PilaFija pila = new PilaFija(2);
        pila.push(4);
        pila.push(5);

        System.out.print("Escenario 1 (cap 2; push 4, push 5, push 6) -> ");
        try {
            pila.push(6);
            System.out.println("Acepto 6");
        } catch (IllegalStateException e) {
            System.out.print("Rechazar 6; ");
            imprimirArreglo(pila.obtenerElementos());
            System.out.println();
        }
    }

    private void escenario2() {
        PilaFija pila = new PilaFija(1);
        pila.push(8);
        int sacado = pila.pop();
        pila.push(9);

        System.out.print("Escenario 2 (cap 1; push 8, pop, push 9) -> Retorno " + sacado + "; ");
        imprimirArreglo(pila.obtenerElementos());
        System.out.println();
    }

    private void escenarioExtra() {
        PilaFija pila = new PilaFija(3);
        pila.push(11);
        pila.push(22);

        System.out.print("Caso extra (tope=" + pila.peek()
                + ", tam=" + pila.size()
                + ", vacia=" + pila.isEmpty() + ") -> ");
        imprimirArreglo(pila.obtenerElementos());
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

    private static class PilaFija {
        private final int[] datos;
        private int tope;

        public PilaFija(int capacidad) {
            if (capacidad <= 0) {
                throw new IllegalArgumentException("La capacidad debe ser positiva");
            }
            this.datos = new int[capacidad];
            this.tope = 0;
        }

        public void push(int valor) {
            if (tope == datos.length) {
                throw new IllegalStateException("Pila llena");
            }
            datos[tope] = valor;
            tope++;
        }

        public int pop() {
            if (isEmpty()) {
                throw new IllegalStateException("Pila vacia");
            }
            tope--;
            return datos[tope];
        }

        public int peek() {
            if (isEmpty()) {
                throw new IllegalStateException("Pila vacia");
            }
            return datos[tope - 1];
        }

        public int size() {
            return tope;
        }

        public boolean isEmpty() {
            return tope == 0;
        }

        public int[] obtenerElementos() {
            int[] copia = new int[tope];
            for (int i = 0; i < tope; i++) {
                copia[i] = datos[i];
            }
            return copia;
        }
    }
}