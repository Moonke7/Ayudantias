import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

public class Primero {
    public static void main(String[] args) {
        HashMap<String, Integer> mapa = new HashMap<>();

        ArrayList<String> productos = new ArrayList<>();
        productos.add("teclado");
        productos.add("mouse");
        productos.add("monitor");
        productos.add("audifonos");
        productos.add("webcam");

        ArrayList<Integer> precios = new ArrayList<>();
        precios.add(15000);
        precios.add(8000);
        precios.add(120000);
        precios.add(25000);
        precios.add(30000);

        for (int i = 0; i < precios.size(); i++ ){
            String producto = productos.get(i);
            Integer precio = precios.get(i);

            mapa.put(producto, precio);
        }

        Queue<Integer> cola = new ArrayDeque<>();

        for (String llave : mapa.keySet()){
            Integer value = mapa.get(llave);

            System.out.println("Nombre: " + llave + ", precio: " + value);
            if (value >= 20000){
                cola.offer(value);
            }
        }

        Queue<Integer> colaAux = new ArrayDeque<>(cola);

        while(!colaAux.isEmpty()){
            System.out.println(colaAux.poll());
        }

        System.out.println(cola.size());
    }
}
