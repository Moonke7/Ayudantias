import java.util.Scanner;

public class Cuarto{
    public static int factorial(int n){
        if (n < 0) {
            System.out.println("Ingresa un numero positivo o 0");
            return 0;
        }
        if (n <= 1){
            return n;
        }

        return n * factorial(n - 1);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa un numero entero: ");
        int n = sc.nextInt();

        System.out.println(factorial(n));
    }
}
