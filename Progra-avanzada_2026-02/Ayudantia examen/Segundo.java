import java.util.HashSet;
import java.util.ArrayList;

public class Segundo {
    public static void main(String[] args) {
        ArrayList<Integer> edades = new ArrayList<>();

        edades.add(18);
        edades.add(25);
        edades.add(18);
        edades.add(30);
        edades.add(22);
        edades.add(25);
        edades.add(40);
        edades.add(30);
        edades.add(19);
        edades.add(22);

        HashSet<Integer> lista = new HashSet<>();
        int repetidos = 0;
        for (Integer edad : edades){
            if (lista.add(edad) == false){
                repetidos++;
            }
        }

        System.out.println("Cantidad de invitados: " + edades.size());
        System.out.println("Cantidad de edades unicas: " + lista.size());
        System.out.println("Cantidad de edades repetidas: " + repetidos);
    }
}
