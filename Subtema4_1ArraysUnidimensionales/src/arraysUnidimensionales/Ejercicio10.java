package arraysUnidimensionales;

public class Ejercicio10 {
	public int buscar(double[] numeros, double buscado) {
		return buscar(numeros, buscado, 0, numeros.length - 1);
	}

	/**
	 * Versión recursiva: busca en la mitad del tramo [inicio, fin] y descarta la
	 * otra mitad.
	 */
	private int buscar(double[] numeros, double buscado, int inicio, int fin) {
		if (inicio > fin) { // caso base: no quedan elementos, no se ha encontrado
			return -1;
		}

		int mitad = (inicio + fin) / 2;
		if (numeros[mitad] == buscado) {
			return mitad;
		} else if (buscado > numeros[mitad]) {
			return buscar(numeros, buscado, mitad + 1, fin); // mitad superior
		} else {
			return buscar(numeros, buscado, inicio, mitad - 1); // mitad inferior
		}
	}

	public void show() {
		double[] numeros = { 1.5, 2.3, 3.8, 4.2, 5.9, 7.0, 8.1, 9.4, 10.7, 12.6, 15.3 };

		double[] buscados = { 12.6, 1.5, 15.3, 6.0 };
		for (double buscado : buscados) {
			int posicion = buscar(numeros, buscado);
			ConsoleIO.writelnf("Buscando %.1f -> posición %d", buscado, posicion);
		}
	}

	public static void main(String[] args) {
		new Ejercicio10().show();
	}
}
