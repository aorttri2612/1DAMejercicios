package arraysMultidimensionales;

import java.util.Arrays;

public class Ejercicio5 {

	public static int[][] sumaFilasYColumnas(int[][] matriz) {
		if (matriz == null || matriz.length == 0) {
			throw new IllegalArgumentException("La matriz no puede ser nula ni estar vacía.");
		}

		int n = matriz.length;
		for (int[] fila : matriz) {
			if (fila == null || fila.length != n) {
				throw new IllegalArgumentException("La matriz debe ser cuadrada.");
			}
		}

		int[] sumaFilas = new int[n];
		int[] sumaColumnas = new int[n];

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				sumaFilas[i] += matriz[i][j];
				sumaColumnas[j] += matriz[i][j];
			}
		}

		return new int[][] { sumaFilas, sumaColumnas };
	}

	/**
	 * Define una matriz de ejemplo y muestra por consola sus filas, la suma de cada
	 * fila y la suma de cada columna.
	 */
	public void show() {
		int[][] matriz = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

		int[][] resultado = sumaFilasYColumnas(matriz);

		System.out.println("Matriz:");
		for (int[] fila : matriz) {
			System.out.printf("  %s%n", Arrays.toString(fila));
		}

		System.out.printf("Suma de filas:    %s%n", Arrays.toString(resultado[0]));
		System.out.printf("Suma de columnas: %s%n", Arrays.toString(resultado[1]));
	}

	public static void main(String[] args) {
		new Ejercicio5().show();
	}
}
