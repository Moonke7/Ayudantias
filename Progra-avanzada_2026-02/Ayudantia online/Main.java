import java.util.*;

class Alumno {
	private String nombre;
	private String carrera;

	public Alumno(String nombre, String carrera) {
		this.nombre = nombre;
		this.carrera = carrera;
	}
	public String getNombre() { return nombre; }
	public String getCarrera() { return carrera; }
}

class Nodo {
	Alumno alumno;
	Nodo sgte;

	public Nodo(Alumno alumno) {
		this.alumno = alumno;
		this.sgte = null;
	}
}

public class Main {

	public static HashMap<String, Integer> contarCarreras(Nodo inicio) {
		HashMap<String, Integer> conteo = new HashMap<>();

		Nodo aux = inicio;
		while (aux != null) {
		    Alumno alumnoActual = aux.alumno;
			String carrera = alumnoActual.getCarrera();
			int cantidadActual = conteo.getOrDefault(carrera, 0);

			conteo.put(carrera, cantidadActual + 1);

			aux = aux.sgte;
		}

		return conteo;
	}

	public static void main(String[] args) {
		// Lista enlazada: Ana -> Luis -> Eva
		Nodo inicio = new Nodo(new Alumno("Ana", "Informática"));
		inicio.sgte = new Nodo(new Alumno("Luis", "OOCC"));
		inicio.sgte.sgte = new Nodo(new Alumno("Eva", "Informática"));

		System.out.println(contarCarreras(inicio));
	}
}
