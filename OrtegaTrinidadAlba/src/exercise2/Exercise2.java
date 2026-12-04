package exercise2;

import java.util.Scanner;

import userRequests.ConsoleIO;

public class Exercise2 {
	/*
	 *  devuelve true si el número de caracteres de la cadena text es
	 * par, y false si es impar.
	 */

	private ConsoleIO io = new ConsoleIO(new Scanner(System.in));

	public boolean isEvenRecursive(String text) {
		if (text.length() == 0) {
			return true; // caso base: 0 caracteres es par
		}
		if (text.length() == 1) {
			return false; // caso base: 1 carácter es impar
		}
		return isEvenRecursive(text.substring(2)); // quita 2 caracteres y repite
	}

	public void show() {
		String text = io.readString("Introduce una cadena: ");
		if (isEvenRecursive(text)) {
			io.writeln(String.format("La cadena tiene %d caracteres: es par", text.length()));
		} else {
			io.writeln(String.format("La cadena tiene %d caracteres: es impar", text.length()));
		}
	}

	public static void main(String[] args) {
		new Exercise2().show();
	}
}