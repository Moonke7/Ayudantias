import java.util.ArrayList;

public class Primero {

    public static void main(String[] args) {
        ArrayList<Vehiculo> lista = new ArrayList<>();
        Automovil auto = new Automovil("mercedes", 2018, 4);
        Motocicleta moto = new Motocicleta("bmw", 2020, 2000);

        auto.mostrarInformacion();
        moto.mostrarInformacion();

        lista.add(moto);
        lista.add(auto);
    }
}

class Vehiculo{
    protected String marca;
    protected int anio;

    Vehiculo(String marca, int anio){
        this.marca = marca;
        this.anio = anio;
    }

    public void mostrarInformacion(){
        System.out.println("Marca: " + marca);
        System.out.println("Anio: " + anio);
    }
}

class Automovil extends Vehiculo{
    private int cantidadPuertas;

    Automovil(String marca, int anio, int cantidadPuertas){
        super(marca, anio);
        this.cantidadPuertas = cantidadPuertas;
    }

    @Override
    public void mostrarInformacion(){
        System.out.println("Marca: " + marca);
        System.out.println("Anio: " + anio);
        System.out.println("Cantidad de puertas: " + cantidadPuertas);
    }
}

class Motocicleta extends Vehiculo{
    private int cilindrada;

    Motocicleta(String marca, int anio, int cilindrada){
        super(marca, anio);
        this.cilindrada = cilindrada;
    }

    @Override
    public void mostrarInformacion(){
        System.out.println("Marca: " + marca);
        System.out.println("Anio: " + anio);
        System.out.println("Cilindrada: " + cilindrada);
    }
}
