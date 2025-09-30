import java.util.Stack;

public class fstack {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Pila: " + stack);
        System.out.println("Elemento extraído: " + stack.pop());
        System.out.println("Pila ahora: " + stack);
    }
}
