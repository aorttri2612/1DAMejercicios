package arraysMultidimensionales;

public class Ejercicio3 {
	public void mostrarFilasIgualesAColumnas(int[][] matriz) {
		int n = matriz.length;
		for (int[] fila : matriz) {
			if (fila.length != n) {
				throw new IllegalArgumentException("La matriz debe ser cuadrada.");
			}
		}

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if (filaIgualAColumna(matriz, i, j)) {
					ConsoleIO.writelnf("Fila %d: %s es igual a columna %d.", i + 1, filaComoTexto(matriz[i]), j + 1);
				}
			}
		}
	}

	/**
	 * Indica si la fila indicada tiene los mismos elementos que la columna
	 * indicada.
	 */
	private boolean filaIgualAColumna(int[][] matriz, int fila, int columna) {
		for (int k = 0; k < matriz.length; k++) {
			if (matriz[fila][k] != matriz[k][columna]) {
				return false;
			}
		}
		return true;
	}

	/** Devuelve los elementos de la fila separados por comas, p. ej. "1,2,3,4". */
	private String filaComoTexto(int[] fila) {
		StringBuilder texto = new StringBuilder();
		for (int k = 0; k < fila.length; k++) {
			if (k > 0) {
				texto.append(",");
			}
			texto.append(fila[k]);
		}
		return texto.toString();
	}

	public void show() {
		int[][] matriz = { { 1, 2, 3, 4 }, { 2, 5, 6, 7 }, { 3, 6, 8, 9 }, { 4, 7, 9, 10 } };

		mostrarFilasIgualesAColumnas(matriz);
	}

	public static void main(String[] args) {
		new Ejercicio3().show();
	}

}
