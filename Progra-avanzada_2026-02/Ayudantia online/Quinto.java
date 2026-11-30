import java.util.*;

public class Quinto{
    public static void main(String[] args){
        Queue<Empleado> colaCasino = new ArrayDeque<Empleado>();

        Gerente g1 = new Gerente("g1", 100000, 30000, 0.5);
        Gerente g2 = new Gerente("g2", 100000, 1500, 0.5);
        Desarrollador d1 = new Desarrollador("d1", 100000, 2000, 15000);
        Desarrollador d2 = new Desarrollador("d2", 100000, 50000, 15000);
        Desarrollador d3 = new Desarrollador("d3", 100000, 30000, 15000);

        colaCasino.offer(g1);
        colaCasino.offer(d1);
        colaCasino.offer(g2);
        colaCasino.offer(d2);
        colaCasino.offer(d3);

        while(!colaCasino.isEmpty()){
            Empleado empleado = colaCasino.poll();

            System.out.println(empleado.calcularSueldo());

            if (empleado.getBilletes() >= 3000){
                System.out.println(empleado.getNombre() + " tiene " + empleado.getBilletes() + " y puede comprar comida");
            } else{
                System.out.println(empleado.getNombre() + " tiene " + empleado.getBilletes() + " y no puede comprar comida");
            }
        }
    }
}

class Empleado{
    protected String nombre;
    protected int sueldoBase;
    protected int billetera;

    Empleado(String nombre, int sueldoBase, int billetera){
        this.nombre= nombre;
        this.sueldoBase= sueldoBase;
        this.billetera= billetera;
    }

    public int calcularSueldo(){
        return sueldoBase;
    }

    public int getBilletes(){
        return billetera;
    }

    public String getNombre(){
        return nombre;
    }

    public void mostrarInfo(){
        System.out.println(nombre);
        System.out.println(sueldoBase);
        System.out.println(billetera);
    }
}

class Desarrollador extends Empleado{
    private int bono;

    Desarrollador(String nombre, int sueldoBase, int billetera, int bono){
        super(nombre, sueldoBase, billetera);
        this.bono = bono;
    }

    @Override
    public int calcularSueldo(){
        return sueldoBase + bono;
    }
}

class Gerente extends Empleado{
    private double porcentajeBono;

    Gerente(String nombre, int sueldoBase, int billetera, double porcentajeBono){
        super(nombre, sueldoBase, billetera);
        this.porcentajeBono = porcentajeBono;
    }

    @Override
    public int calcularSueldo(){
        return (int)(sueldoBase + (sueldoBase * porcentajeBono));
    }
}
