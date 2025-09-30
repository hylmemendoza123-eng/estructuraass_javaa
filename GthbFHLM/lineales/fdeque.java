import java.util.Deque;
import java.util.LinkedList;

public class fdeque {
    public static void main(String[] args) {
        Deque<String> deque = new LinkedList<>();
        deque.addFirst("A");
        deque.addLast("B");
        deque.addLast("C");

        System.out.println("Deque: " + deque);

        deque.removeFirst();
        System.out.println("Después de removeFirst: " + deque);
    }
}
