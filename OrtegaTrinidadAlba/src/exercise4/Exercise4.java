package exercise4;

import java.util.Random;
import java.util.Scanner;

import userRequests.ConsoleIO;

public class Exercise4 {
	/*
	 * Dada una matriz bidimensional calcula su matriz transpuesta. Se hace
	 * intercambiando elementos situados a ambos lados de la diagonal principal,
	 * como si se doblara la matriz por la mitad por esa diagonal y se superpusieran
	 * ambas partes.
	 */

	private ConsoleIO io = new ConsoleIO(new Scanner(System.in));

	// Crea una matriz cuadrada de tamaño size con números aleatorios (0 a 99)
	public int[][] createMatrix(int size) {
		Random rnd = new Random();
		int[][] matrix = new int[size][size];
		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				matrix[i][j] = rnd.nextInt(100);
			}
		}
		return matrix;
	}

	// Intercambia cada elemento por su simétrico respecto a la diagonal principal
	public int[][] transposeMatrix(int[][] matrix) {
		for (int i = 0; i < matrix.length; i++) {
			for (int j = i + 1; j < matrix[i].length; j++) {
				int aux = matrix[i][j];
				matrix[i][j] = matrix[j][i];
				matrix[j][i] = aux;
			}
		}
		return matrix;
	}

	private void showMatrix(int[][] matrix, String title) {
		io.writeln(title + ":");
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				io.writef("%4d", matrix[i][j]);
			}
			io.writeln();
		}
		io.writeln();
	}

	public void show() {
		int size = 4;
		int[][] matrix = createMatrix(size);

		showMatrix(matrix, "Matriz original");
		transposeMatrix(matrix);
		showMatrix(matrix, "Matriz transpuesta");
	}

	public static void main(String[] args) {
		new Exercise4().show();
	}
}