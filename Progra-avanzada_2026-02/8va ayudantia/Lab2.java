import java.util.LinkedList;

public class Lab2{
    public static void main(String[] args){
        String[] nombres = {"Ana", "Luis", "Ana", "Maria", "Diego",
        "Luis", "Ana", "Camila", "Maria", "Ana"};

        LinkedList<Integer> cantidades =  new LinkedList<>();
        ArrayList valores =  new ArrayList();

        for (String nombre : nombres){
            boolean encontro = false;

            for (int i = 0; i < valores.size(); i++){
                if (nombre.equals(valores.get(i))){
                    cantidades.set(i, cantidades.get(i) + 1);
                    encontro = true;
                }
            }

            if (encontro == false){
                valores.add(nombre);
                cantidades.add(1);
            }
        }

        valores.imprimir();

        for (int i = 0; i < cantidades.size(); i++){
            System.out.print(cantidades.get(i) + " ");
        }

        System.out.println();
    }
}

public class ArrayList {
    private String[] datos;
    private int tamano;

    public ArrayList() {
        datos = new String[2];
        tamano = 0;
    }

    public int size() {
        return tamano;
    }

    public void imprimir(){
        for (int i = 0; i < datos.length; i ++){
            System.out.print(datos[i] + " ");
        }

        System.out.println();
    }

    public String get(int indice) {
        if (indice < 0 || indice >= tamano) {
            throw new IndexOutOfBoundsException("Indice fuera de rango");
        }
        return datos[indice];
    }

    public void add(String valor){
        if (tamano == datos.length){
            String[] arregloNuevo = new String[datos.length * 2];

            for (int i = 0; i < datos.length; i++){
                arregloNuevo[i] = datos[i];
            }

            datos =  arregloNuevo;
        }

        datos[tamano] = valor;
        tamano++;
    }

    public void add(int indice, String valor){
        if(indice >= tamano || indice < 0 || tamano == 0){
            System.out.println("Indice fuera de rango");
            return;
        }

        if (tamano == datos.length){
            String[] arregloNuevo = new String[datos.length + datos.length / 2];

            for (int i = 0; i < datos.length; i++){
                arregloNuevo[i] = datos[i];
            }

            datos =  arregloNuevo;
        }

        for (int i = tamano; i > indice; i--){
            datos[i] = datos[i - 1];
        }

        datos[indice] = valor;
        tamano++;
    }
}
