package recorrido;

import java.util.Scanner;

import arraysUnidimensionales.ConsoleIO;

public class Ejercicio2 {
	private static final ConsoleIO console = new ConsoleIO(new Scanner(System.in));

	/**
	 * Crea un array de enteros y le pide un booleano al usuario. Si es true,
	 * muestra los elementos de las posiciones pares; si es false, los de las
	 * posiciones impares.
	 */
	public void mostrarPosiciones() {
		int[] numeros = { 4, 6, 13, 12, 25, 23, 9, 17 };

		ConsoleIO.write("¿Mostrar las posiciones pares? (s = pares, n = impares): ");
		boolean pares = console.readBooleanUsingChar('s', 'n');

		int inicio = pares ? 0 : 1;
		for (int i = inicio; i < numeros.length; i += 2) {
			ConsoleIO.writelnf("Posición %d -> %d", i, numeros[i]);
		}
	}

	public static void main(String[] args) {
		new Ejercicio2().mostrarPosiciones();
	}
}
