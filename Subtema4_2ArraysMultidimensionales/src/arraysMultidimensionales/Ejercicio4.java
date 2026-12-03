package arraysMultidimensionales;

import java.util.Arrays;

public class Ejercicio4 {
	public int[][] duplicarColumnas(int[][] matriz) {
		int[][] resultado = new int[matriz.length][];

		for (int i = 0; i < matriz.length; i++) {
			resultado[i] = Arrays.copyOf(matriz[i], matriz[i].length * 2);
		}

		return resultado;
	}

	public void show() {
		int[][] matriz = { { 1, 2, 3 }, { 4, 5 }, { 6, 7, 8, 9 } };

		ConsoleIO.writef("Original:  %s%n", Arrays.deepToString(matriz));
		ConsoleIO.writef("Duplicada: %s%n", Arrays.deepToString(duplicarColumnas(matriz)));
	}

	public static void main(String[] args) {
		new Ejercicio4().show();
	}

}
