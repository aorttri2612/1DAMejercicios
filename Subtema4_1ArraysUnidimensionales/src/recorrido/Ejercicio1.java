package recorrido;

import arraysUnidimensionales.ConsoleIO;

public class Ejercicio1 {

	/**
	 * Crea un array de enteros y muestra, por cada posición, si el elemento que
	 * contiene es par o impar.
	 */
	public void mostrarParImpar() {
		int[] numeros = { 4, 6, 13, 12, 25, 8, 23 };

		for (int i = 0; i < numeros.length; i++) {
			ConsoleIO.writelnf("Posición %d -> %s", i, numeros[i] % 2 == 0 ? "Par" : "Impar");
		}
	}

	public static void main(String[] args) {
		new Ejercicio1().mostrarParImpar();
	}
}
