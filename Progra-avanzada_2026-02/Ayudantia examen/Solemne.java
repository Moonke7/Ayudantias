import java.util.HashMap;
import java.util.Stack;

public class Solemne{
    public static void distribuirCarga(HashMap<String, Container> mapa){
        Stack<Container> pilaJapon = new Stack<>();
        Stack<Container> pilaChina = new Stack<>();

        for (String key: mapa.keySet()){
            Container c = mapa.get(key);

        }

    }

    public static void main(String[] args){
        for (Producto p : productos){
            ArrayList lista;
            lista.add(p);

            grupos.put(categoria, grupos.getOrDefault(categoria, new ArrayList()).add(p) );
        }
    }
}

class Container{
    private String id;
    private String paisDestino;

    Container(String id, String paisDestino){
        this.id = id;
        this.paisDestino = paisDestino;
    }

    public String getPais(){
        return paisDestino;
    }
}
