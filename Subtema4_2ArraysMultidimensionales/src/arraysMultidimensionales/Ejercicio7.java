package arraysMultidimensionales;

import java.util.Arrays;

public class Ejercicio7 {

	private static final int N = 8;

	/**
	 * Devuelve todas las formas de colocar N reinas en un tablero NxN sin que se
	 * amenacen. Cada solución es un array donde la posición es la fila y el valor
	 * es la columna de la reina de esa fila (como mucho hay una reina por fila).
	 * Primero se cuentan las soluciones para crear el array del tamaño exacto y
	 * después se rellena.
	 */
	public int[][] resolver() {
		int total = contarSoluciones(new int[N], 0);
		int[][] soluciones = new int[total][];
		colocarReina(new int[N], 0, soluciones, 0);
		return soluciones;
	}

	/**
	 * Cuenta recursivamente cuántas soluciones hay a partir de la fila indicada.
	 */
	private int contarSoluciones(int[] reinas, int fila) {
		if (fila == N) { // todas colocadas: una solución más
			return 1;
		}

		int total = 0;
		for (int columna = 0; columna < N; columna++) {
			if (esSegura(reinas, fila, columna)) {
				reinas[fila] = columna;
				total += contarSoluciones(reinas, fila + 1);
			}
		}
		return total;
	}

	/**
	 * Coloca recursivamente la reina de la fila indicada probando cada columna
	 * (backtracking) y guarda cada solución completa en el array. Devuelve cuántas
	 * soluciones llevan guardadas.
	 */
	private int colocarReina(int[] reinas, int fila, int[][] soluciones, int encontradas) {
		if (fila == N) { // todas colocadas: solución completa
			soluciones[encontradas] = reinas.clone();
			return encontradas + 1;
		}

		for (int columna = 0; columna < N; columna++) {
			if (esSegura(reinas, fila, columna)) {
				reinas[fila] = columna;
				encontradas = colocarReina(reinas, fila + 1, soluciones, encontradas);
			}
		}
		return encontradas;
	}

	/**
	 * Comprueba que una reina en (fila, columna) no es amenazada por las ya
	 * colocadas.
	 */
	private boolean esSegura(int[] reinas, int fila, int columna) {
		for (int anterior = 0; anterior < fila; anterior++) {
			boolean mismaColumna = reinas[anterior] == columna;
			boolean mismaDiagonal = Math.abs(reinas[anterior] - columna) == fila - anterior;
			if (mismaColumna || mismaDiagonal) {
				return false;
			}
		}
		return true;
	}

	/** Dibuja una solución como un tablero: Q = reina, . = casilla vacía. */
	private void mostrarTablero(int[] reinas) {
		for (int fila = 0; fila < N; fila++) {
			StringBuilder linea = new StringBuilder();
			for (int columna = 0; columna < N; columna++) {
				linea.append(reinas[fila] == columna ? "Q " : ". ");
			}
			ConsoleIO.writeln(linea.toString().trim());
		}
	}

	public void show() {
		int[][] soluciones = resolver();

		ConsoleIO.writeln("Columna de la reina en cada fila (de 1 a 8):");
		for (int i = 0; i < soluciones.length; i++) {
			int[] columnas = soluciones[i].clone();
			for (int k = 0; k < columnas.length; k++) {
				columnas[k]++; // mostrar columnas empezando en 1
			}
			ConsoleIO.writelnf("Solución %2d: %s", i + 1, Arrays.toString(columnas));
		}

		ConsoleIO.writeln();
		ConsoleIO.writelnf("Total de combinaciones posibles: %d", soluciones.length);

		ConsoleIO.writeln();
		ConsoleIO.writeln("Ejemplo (solución 1):");
		mostrarTablero(soluciones[0]);
	}

	public static void main(String[] args) {
		new Ejercicio7().show();
	}
}
