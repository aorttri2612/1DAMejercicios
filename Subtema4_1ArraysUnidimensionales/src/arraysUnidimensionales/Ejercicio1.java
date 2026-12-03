package arraysUnidimensionales;

import java.util.Arrays;

public class Ejercicio1 {

	/** Devuelve la suma de todos los elementos del array. */
	public int suma(int[] numeros) {
		int total = 0;
		for (int numero : numeros) {
			total += numero;
		}
		return total;
	}

	public void show() {
		int[] numeros = { 3, 7, 2, 10, 5 };

		ConsoleIO.writef("Array: %s%n", Arrays.toString(numeros));
		ConsoleIO.writelnf("Suma de sus elementos: %d", suma(numeros));
	}

	public static void main(String[] args) {
		new Ejercicio1().show();
	}
}
