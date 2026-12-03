package arraysUnidimensionales;

import java.util.Arrays;

public class Ejercicio9 {
	/** Devuelve un nuevo array con los elementos del original en orden inverso. */
	public int[] invertir(int[] numeros) {
		int[] invertido = new int[numeros.length];
		invertir(numeros, invertido, 0);
		return invertido;
	}

	/**
	 * Versión recursiva: coloca el elemento i en su posición simétrica y sigue con
	 * el siguiente.
	 */
	private void invertir(int[] original, int[] invertido, int i) {
		if (i == original.length) { // caso base: ya se han colocado todos
			return;
		}
		invertido[original.length - 1 - i] = original[i];
		invertir(original, invertido, i + 1);
	}

	public void show() {
		int[] numeros = { 1, 2, 3 };

		ConsoleIO.writef("Original: %s%n", Arrays.toString(numeros));
		ConsoleIO.writef("Invertido: %s%n", Arrays.toString(invertir(numeros)));
	}

	public static void main(String[] args) {
		new Ejercicio9().show();
	}
}
