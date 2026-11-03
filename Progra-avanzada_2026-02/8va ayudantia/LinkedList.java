class Nodo {
    int valor;
    Nodo siguiente;

    Nodo(int valor) {
        this.valor = valor;
        this.siguiente = null;
    }
}

// Lista simplemente enlazada de enteros (implementacion a medias).
// Los metodos marcados con TODO deben ser completados.
public class LinkedList {
    private Nodo cabeza;
    private int tamano;

    public LinkedList() {
        cabeza = null;
        tamano = 0;
    }

    public int size() {
        return tamano;
    }

    public boolean isEmpty() {
        return tamano == 0;
    }

    // Agrega un valor al final de la lista.
    public void add(int valor) {
        Nodo nuevo = new Nodo(valor);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamano++;
    }

    public int get(int indice) {
        if (indice < 0 || indice >= tamano) {
            throw new IndexOutOfBoundsException("Indice fuera de rango: " + indice);
        }
        Nodo actual = cabeza;
        for (int i = 0; i < indice; i++) {
            actual = actual.siguiente;
        }
        return actual.valor;
    }

    public void imprimir() {
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.print("[" + actual.valor + "] -> ");
            actual = actual.siguiente;
        }
        System.out.println("null");
    }

    // Retorna el indice de la primera aparicion del valor, o -1 si no esta.
    public int indexOf(int valor) {
        // TODO
        throw new UnsupportedOperationException("TODO: indexOf");
    }

    // Retorna true si el valor esta en la lista.
    public boolean contains(int valor) {
        // TODO
        throw new UnsupportedOperationException("TODO: contains");
    }

    // Elimina el primer elemento y lo retorna.
    public int removeFirst() {
        // TODO
        throw new UnsupportedOperationException("TODO: removeFirst");
    }

    // Agrega un valor al inicio de la lista.
    public void addFirst(int valor) {
        // TODO
        throw new UnsupportedOperationException("TODO: addFirst");
    }

    // Inserta el valor en la posicion indicada (0 <= indice <= size()).
    // Si el indice es invalido, lanza IndexOutOfBoundsException.
    public void add(int indice, int valor) {
        // TODO
        throw new UnsupportedOperationException("TODO: add(indice, valor)");
    }

    // ---------------------------------------------------------------
    // RONDA 4: eliminar al final y en una posicion
    // ---------------------------------------------------------------

    // Elimina el ultimo elemento y lo retorna.
    // Si la lista esta vacia, lanza NoSuchElementException.
    public int removeLast() {
        // TODO (cuidado con la lista de un solo nodo)
        throw new UnsupportedOperationException("TODO: removeLast");
    }

    // Elimina el elemento en la posicion indicada (0 <= indice < size()) y lo retorna.
    // Si el indice es invalido, lanza IndexOutOfBoundsException.
    public int remove(int indice) {
        // TODO
        throw new UnsupportedOperationException("TODO: remove(indice)");
    }

    // ---------------------------------------------------------------
    // RONDA 5: invertir la lista
    // ---------------------------------------------------------------

    // Invierte la lista cambiando los enlaces (sin crear nodos nuevos).
    // Ejemplo: [1] -> [2] -> [3] -> null  pasa a  [3] -> [2] -> [1] -> null
    public void invertir() {
        // TODO (pista: necesita tres punteros: previo, actual, siguiente)
        throw new UnsupportedOperationException("TODO: invertir");
    }
}
