package recorrido;

import java.util.Arrays;
import java.util.Scanner;

import arraysUnidimensionales.ConsoleIO;

public class Ejercicio3 {
	private static final int TAMANO = 6;

	private static final ConsoleIO console = new ConsoleIO(new Scanner(System.in));

	/**
	 * Crea un array de caracteres del tamaño indicado y lo rellena con caracteres
	 * solicitados al usuario, dejando libre la última posición.
	 */
	public char[] crearArrayRelleno(int tamano) {
		char[] caracteres = new char[tamano];

		for (int i = 0; i < tamano - 1; i++) {
			ConsoleIO.writef("Introduce el carácter de la posición %d: ", i);
			caracteres[i] = console.readChar();
		}

		return caracteres;
	}

	/** Solicita un carácter al usuario. */
	public char pedirCaracter() {
		ConsoleIO.write("Introduce el carácter a insertar: ");
		return console.readChar();
	}

	/** Solicita al usuario una posición válida del array (entre 0 y tamano - 1). */
	public int pedirPosicion(int tamano) {
		ConsoleIO.writef("Introduce la posición donde insertarlo (0 a %d): ", tamano - 1);
		return console.readIntInRange(0, tamano - 1);
	}

	/**
	 * Inserta el carácter en la posición indicada desplazando una posición a la
	 * derecha los caracteres siguientes. El desplazamiento se hace sobre el mismo
	 * array, sin usar uno auxiliar; el último elemento (libre) se sobrescribe.
	 */
	public void insertarCaracter(char[] caracteres, char caracter, int posicion) {
		for (int i = caracteres.length - 1; i > posicion; i--) {
			caracteres[i] = caracteres[i - 1];
		}
		caracteres[posicion] = caracter;
	}

	/** Muestra el array de caracteres al usuario. */
	public void mostrarArray(char[] caracteres) {
		ConsoleIO.writef("Array resultante: %s%n", Arrays.toString(caracteres));
	}

	public void show() {
		char[] caracteres = crearArrayRelleno(TAMANO);
		char caracter = pedirCaracter();
		int posicion = pedirPosicion(caracteres.length);

		insertarCaracter(caracteres, caracter, posicion);
		mostrarArray(caracteres);
	}

	public static void main(String[] args) {
		new Ejercicio3().show();
	}

}
