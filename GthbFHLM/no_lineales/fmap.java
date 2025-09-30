import java.util.Map;
import java.util.TreeMap;

public class fmap {
    public static void main(String[] args) {
        Map<String, Integer> map = new TreeMap<>();
        map.put("Juan", 25);
        map.put("Ana", 30);
        map.put("Luis", 28);

        System.out.println("Mapa ordenado: " + map);
    }
}
