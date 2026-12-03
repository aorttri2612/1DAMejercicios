package arraysUnidimensionales;

import java.util.Arrays;

public class Ejercicio3 {
	public void modificarArray(int[] numeros) {
		if (numeros.length > 0) {
			numeros[0] = 99;
		}
	}

	public void show() {
		int[] numeros = { 1, 2, 3, 4, 5 };
		int[] copiaOriginal = numeros.clone();

		ConsoleIO.writef("Antes de llamar al procedimiento:   %s%n", Arrays.toString(numeros));
		modificarArray(numeros);
		ConsoleIO.writef("Después de llamar al procedimiento: %s%n", Arrays.toString(numeros));

		boolean modificado = !Arrays.equals(numeros, copiaOriginal);
		ConsoleIO.writelnf("¿Se ha modificado el array en el código que hizo la llamada? %s", modificado ? "Sí" : "No");
	}

	public static void main(String[] args) {
		new Ejercicio3().show();
	}
}
