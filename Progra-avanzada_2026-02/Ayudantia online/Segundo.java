import java.util.*;

public class Segundo {

    public static void main(String[] args) {
        String[] palabras = {
            " java ",
            " python ",
            " javascript ",
            " java ",
            " python ",
        };

        HashMap<String, Integer> mapa = new HashMap<>();

        for (String palabra : palabras){
            Integer valorActual = mapa.get(palabra);
            if (valorActual == null){
                mapa.put(palabra, 1);
            } else {
                mapa.put(palabra, mapa.get(palabra) + 1);
            }
        }

        Queue<String> cola = new ArrayDeque<>();

        for (String key : mapa.keySet()){
            Integer freq = mapa.get(key);

            System.out.println("Palabra: " + key + ", frecuencia: " + freq);

            if (freq > 1){
                cola.offer(key);
            }
        }

        Queue<String> colaAux = new ArrayDeque<>(cola);

        while(!colaAux.isEmpty()){
            System.out.println(colaAux.poll());
        }

    }
}
