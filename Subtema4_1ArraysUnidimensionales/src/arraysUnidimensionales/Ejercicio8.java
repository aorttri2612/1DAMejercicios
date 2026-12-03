package arraysUnidimensionales;

import java.util.Arrays;

public class Ejercicio8 {
	/**
	 * Indica si el array es capicúa (se lee igual de izquierda a derecha que al
	 * revés).
	 */
	public boolean esCapicua(int[] numeros) {
		return esCapicua(numeros, 0, numeros.length - 1);
	}

	/** Versión recursiva: compara los extremos y se acerca al centro. */
	private boolean esCapicua(int[] numeros, int inicio, int fin) {
		if (inicio >= fin) { // caso base: no quedan elementos por comparar
			return true;
		}
		if (numeros[inicio] != numeros[fin]) {
			return false;
		}
		return esCapicua(numeros, inicio + 1, fin - 1);
	}

	public void show() {
		int[][] arrays = { { 1, 2, 3, 2, 1 }, { 4, 5, 5, 4 }, { 1, 2, 3, 4 } };

		for (int[] array : arrays) {
			ConsoleIO.writelnf("%s -> ¿Es capicúa? %s", Arrays.toString(array), esCapicua(array) ? "Sí" : "No");
		}
	}

	public static void main(String[] args) {
		new Ejercicio8().show();
	}
}
