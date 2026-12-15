package stacks;

import java.util.Stack;

import models.Person;

public class StacksEjemplos {

    public StacksEjemplos() {
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();
        //runEjemplo4();
    }
   /*  private void runEjemplo4(){
        System.out.println("\nE4 -> Validador");
        //(a+b) -> True
        //(a+b) -> False
        //(a+b) -> False
        String c = "(()[]";
        Stack s = new Stack();
        for(char | : c){
            if(c == "(" || c == "[" || c == "{"){
                s.push(c);
            if(c ==")"|| c =="]"|| c== "}"){
                u = s.pop();
                if(u mismotipo c)
                    continua sino retunr false

            }

        }
    }

        

    }*/
    private void runEjemplo3(){
        System.out.println("\nE3 -> Stack con objetos");
        Stack<Person> stack = new Stack<>();

        stack.push(new Person(1, "Juan", 20));
        stack.push(new Person(2, "Maria", 22));
        stack.push(new Person(3, "Ana", 24));
        stack.push(new Person(4, "Pedro", 25));
        stack.push(new Person(5, "Juan", 30));

        System.out.println("Pila\t" + stack);
        Person p = stack.pop();
        stack.pop();
        System.out.println(stack.pop());
        Person p2 = stack.peek();
        stack.push(p);
        System.out.println("Tamanio\t" + stack.size());
    }
    private void runEjemplo2(){
        System.out.println("\n E2-> Stack");
        Stack<Integer> stack = new Stack<>();
        
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Tope\t" + stack.peek());
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Tope\t" + stack.pop());
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Pila\t" + stack);

        System.out.println("-------------------------");
    }
    private void runEjemplo1(){
        System.out.println("E1 Stack con arreglo");

        int[] stack = new int[5];
        int size = 0;

        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;
        //peek
        System.out.println("Top: " + stack[size-1]);
        //pop
        int value = stack[--size];
        System.out.println("Saque -> " + value);
        System.out.println("New Top -> " + stack[size-1]);
        System.out.println("Tamanio -> " + size);
        System.out.println("Tamanio -> " + stack.length);


        System.out.println("-------------------------");



    }
}
