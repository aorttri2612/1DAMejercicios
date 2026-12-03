package arraysMultidimensionales;

import java.util.Arrays;

public class Ejercicio1 {
	public boolean esSimetrica(int[][] matriz) {
		int n = matriz.length;
		for (int[] fila : matriz) {
			if (fila.length != n) {
				throw new IllegalArgumentException("La matriz debe ser cuadrada.");
			}
		}

		// Basta comparar cada elemento por encima de la diagonal con su simétrico
		for (int i = 0; i < n; i++) {
			for (int j = i + 1; j < n; j++) {
				if (matriz[i][j] != matriz[j][i]) {
					return false;
				}
			}
		}
		return true;
	}

	public void show() {
		int[][] matriz = { { 1, 2, 3, 4 }, { 2, 5, 6, 7 }, { 3, 6, 8, 9 }, { 4, 7, 9, 10 } };

		ConsoleIO.writeln("Matriz:");
		for (int[] fila : matriz) {
			ConsoleIO.writef("  %s%n", Arrays.toString(fila));
		}
		ConsoleIO.writelnf("¿Es simétrica? %s", esSimetrica(matriz) ? "Sí" : "No");
	}

	public static void main(String[] args) {
		new Ejercicio1().show();
	}

}
