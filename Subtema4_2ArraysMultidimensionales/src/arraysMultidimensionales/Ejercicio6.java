package arraysMultidimensionales;

public class Ejercicio6 {

	public void show() {

		// Creamos una matriz cuadrada de 4 filas y 4 columnas
		int[][] matrix = { { 4, 15, 14, 1 }, { 9, 6, 7, 12 }, { 5, 10, 11, 8 }, { 16, 3, 2, 13 } };

		// Comprobamos si la matriz es un cuadrado mágico
		System.out.printf("¿Es un cuadrado mágico?: %s ", isMagicSquare(matrix) ? "sí" : "no");

	}

	public boolean isMagicSquare(int[][] matrix) {

		int magicSum = 0;
		int rowSum = 0;
		int columnSum = 0;
		// Inicializamos las sumas de las dos diagonales
		int mainDiagonal = 0;
		int secondaryDiagonal = 0;

		// Calculamos la suma de la primera fila como referencia
		for (int j = 0; j < matrix[0].length; j++) {
			magicSum += matrix[0][j];
		}

		// Recorremos las filas y columnas de la matriz
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {

				// Sumamos los elementos de la fila
				rowSum += matrix[i][j];

				// Sumamos los elementos de la columna
				columnSum += matrix[j][i];

			}

			// Comprobamos que la suma de la fila y columna sea igual a la referencia
			if (rowSum != magicSum || columnSum != magicSum) {
				return false;
			}
			rowSum = 0;
			columnSum = 0;

		}

		// Recorremos las diagonales de la matriz
		for (int i = 0; i < matrix.length; i++) {

			// Sumamos los elementos de la diagonal principal
			mainDiagonal += matrix[i][i];

			// Sumamos los elementos de la diagonal secundaria
			secondaryDiagonal += matrix[i][matrix.length - 1 - i];

		}

		// Comprobamos que las dos diagonales tengan la misma suma
		if (mainDiagonal != magicSum || secondaryDiagonal != magicSum) {
			return false;
		}

		// Si todas las sumas coinciden, la matriz es un cuadrado mágico
		return true;
	}

	public static void main(String[] args) {

		new Ejercicio6().show();

	}

}
