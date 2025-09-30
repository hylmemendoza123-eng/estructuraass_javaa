import java.util.HashMap;

public class fhashmap {
    public static void main(String[] args) {
        HashMap<Integer, String> mapa = new HashMap<>();
        mapa.put(1, "Uno");
        mapa.put(2, "Dos");
        mapa.put(3, "Tres");

        System.out.println("Mapa: " + mapa);
        System.out.println("Valor de la clave 2: " + mapa.get(2));
    }
}
