import java.util.HashSet;
import java.util.Set;

public class fset {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        set.add("Rojo");
        set.add("Verde");
        set.add("Azul");
        set.add("Rojo"); // no se repite

        System.out.println("Conjunto: " + set);
    }
}
