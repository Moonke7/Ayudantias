import java.util.HashSet;
import java.util.ArrayList;
import java.util.HashMap;

public class SegundoHashMap {
    public static void main(String[] args) {
        HashMap<String, Integer> edades = new HashMap<>();

        edades.put("juan", 18);
        edades.put("javier", 20);
        edades.put("rocio", 21);
        edades.put("marcos", 18);

        HashSet<Integer> lista = new HashSet<>();
        int repetidos = 0;

        for (Integer value : edades.values()){
            if (lista.add(value) == false){
                repetidos++;
            }
        }

        System.out.println("Cantidad de invitados: " + edades.size());
        System.out.println("Cantidad de edades unicas: " + lista.size());
        System.out.println("Cantidad de edades repetidas: " + repetidos);
    }
}
