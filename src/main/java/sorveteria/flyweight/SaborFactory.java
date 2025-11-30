package sorveteria.flyweight;

import java.util.HashMap;
import java.util.Map;

public class SaborFactory {
    private static Map<String, Sabor> sabores = new HashMap<>();

    public static Sabor getSabor(String nome) {
        Sabor sabor = sabores.get(nome);
        if (sabor == null) {
            sabor = new Sabor(nome);
            sabores.put(nome, sabor);
        }
        return sabor;
    }

    public static int getTotalSabores() {
        return sabores.size();
    }
}