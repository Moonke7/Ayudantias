import java.util.HashSet;
import java.util.LinkedList;

public class Tercero {

    public static void main(String[] args) {
        LinkedList<Material> biblioteca = new LinkedList<>();

        biblioteca.add(
            new Libro("Don Quijote ", 2010, " Miguel de Cervantes ")
        );
        biblioteca.add(new Revista(" National Geographic ", 2020, 150));
        biblioteca.add(new Libro(" 1984 ", 1949, " George Orwell "));
        biblioteca.add(new Revista("Muy Interesante ", 2022, 85));
        biblioteca.add(
            new Libro("El principito ", 1943, " Antoine de Saint - Exupery ")
        );
        biblioteca.add(new Revista(" Ciencia Hoy ", 2024, 120));
        biblioteca.add(new Libro(" Dune ", 1965, " Frank Herbert "));
        biblioteca.add(new Revista(" Scientific American ", 2018, 300));

        int libros = 0;
        int revistas = 0;
        int anioLimite = 2000;

        for (Material elemento : biblioteca){
            int anio = elemento.getAnioPublicacion();

            if (anio > anioLimite){
                if (elemento instanceof Libro){
                    libros++;
                } else {
                    revistas++;
                }
            }
        }

        System.out.println("Cantidad de libros publicados despues del anio " + anioLimite + ": " + libros);
        System.out.println("Cantidad de revistas publicadas despues del anio " + anioLimite + ": " + revistas);
        System.out.println("Cantidad de elementos totales:" + biblioteca.size());

    }
}

class Material {

    protected String titulo;
    protected int anioPublicacion;

    Material(String titulo, int anioPublicacion) {
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void mostrarInformacion() {
        System.out.println("titulo: " + titulo);
        System.out.println("anio de publicacion: " + anioPublicacion);
    }
}

class Libro extends Material {

    private String autor;

    Libro(String titulo, int anioPublicacion, String autor) {
        super(titulo, anioPublicacion);
        this.autor = autor;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("titulo: " + titulo);
        System.out.println("anio de publicacion: " + anioPublicacion);
        System.out.println("autor: " + autor);
    }
}

class Revista extends Material {

    private int numeroEdicion;

    Revista(String titulo, int anioPublicacion, int numeroEdicion) {
        super(titulo, anioPublicacion);
        this.numeroEdicion = numeroEdicion;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("titulo: " + titulo);
        System.out.println("anio de publicacion: " + anioPublicacion);
        System.out.println("numero edicion: " + numeroEdicion);
    }
}
