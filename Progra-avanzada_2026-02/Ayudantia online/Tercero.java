import java.util.Stack;

//    pila    cola      pila   cola
//    push = offer  y   poll = pop
// AGREGAR ELEMENTO Y ELIMINAR/IMPRIMIR

public class Tercero {
    public static void main(String[] args){
        Stack<String> pila = new Stack<>();

        pila.push("google.com");
        pila.push("youtube.com");
        pila.push("github.com");
        pila.push("stackoverflow.com");

        System.out.println(pila.peek());

        Stack<String> aux = new Stack<>();
        aux.addAll(pila);

        aux.pop();
        aux.pop();
        System.out.println(aux.pop());

        System.out.println(pila.size());

        pila.push("openai.com");

        Stack<String> aux2 = new Stack<>();
        aux2.addAll(pila);

        aux2.pop();

        while(!aux2.isEmpty()){
            System.out.println(aux2.pop());
        }
    }

}
