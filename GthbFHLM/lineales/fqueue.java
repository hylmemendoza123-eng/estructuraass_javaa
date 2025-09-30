import java.util.LinkedList;
import java.util.Queue;

public class fqueue {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();
        queue.add("Primero");
        queue.add("Segundo");
        queue.add("Tercero");

        System.out.println("Cola: " + queue);
        System.out.println("Atendiendo: " + queue.poll());
        System.out.println("Cola ahora: " + queue);
    }
}
