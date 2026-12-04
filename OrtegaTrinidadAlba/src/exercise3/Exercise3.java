package exercise3;

import java.util.Scanner;

import userRequests.ConsoleIO;

public class Exercise3 {
	/*
	 * Busca en un array de caracteres una cadena. Si se encuentra, devuelve un
	 * array con los caracteres de la cadena encontrados; si no, devuelve un array
	 * vacío.
	 */

	private ConsoleIO io = new ConsoleIO(new Scanner(System.in));

	// Crea un array del tamaño indicado y lo rellena con lo que escribe el usuario
	public char[] createArray(int size) {
		char[] charArray = new char[size];
		for (int i = 0; i < size; i++) {
			charArray[i] = io.readChar(String.format("Introduce el carácter %d: ", i + 1));
		}
		return charArray;
	}

	// Solo se usan length y charAt de la cadena
	public char[] createSubArray(char[] charArray, String searchString) {
		int n = searchString.length();
		for (int i = 0; i + n <= charArray.length; i++) {
			boolean found = true;
			for (int j = 0; j < n && found; j++) {
				if (charArray[i + j] != searchString.charAt(j)) {
					found = false;
				}
			}
			if (found) {
				char[] subArray = new char[n];
				for (int j = 0; j < n; j++) {
					subArray[j] = charArray[i + j];
				}
				return subArray;
			}
		}
		return new char[0];
	}

	public void show() {
		int size = io.readIntGreaterOrEqualThan("Tamaño del array (mínimo 9): ", 9);
		char[] charArray = createArray(size);

		String searchString = "";
		boolean correct = false;
		while (!correct) {
			try {
				searchString = io.readStringNonEmpty("Introduce la cadena a buscar (máximo 9 caracteres): ");
				if (searchString.length() > 9) {
					throw new IllegalArgumentException("La cadena que has introducido tiene más de 9 caracteres");
				}
				correct = true;
			} catch (IllegalArgumentException e) {
				io.writelnError(e.getMessage() + ". Inténtalo de nuevo.");
			}
		}
		char[] subArray = createSubArray(charArray, searchString);

		if (subArray.length == 0) {
			io.writeln("La cadena no se ha encontrado en el array");
		} else {
			io.write("Cadena encontrada: ");
			for (int i = 0; i < subArray.length; i++) {
				io.write(subArray[i]);
			}
			io.writeln();
		}
	}

	public static void main(String[] args) {
		new Exercise3().show();
	}
}