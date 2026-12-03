package arraysUnidimensionales;

import java.util.Arrays;

public class Ejercicio6 {
	public int[] ordenarBurbuja(int[] numeros) {
		int[] ordenado = Arrays.copyOf(numeros, numeros.length);

		// En cada pasada, el mayor de los elementos no ordenados llega al final
		for (int pasada = 0; pasada < ordenado.length - 1; pasada++) {
			for (int j = 0; j < ordenado.length - 1 - pasada; j++) {
				if (ordenado[j] > ordenado[j + 1]) {
					int auxiliar = ordenado[j];
					ordenado[j] = ordenado[j + 1];
					ordenado[j + 1] = auxiliar;
				}
			}
		}

		return ordenado;
	}

	public void show() {
		int[] numeros = { 5, 3, 8, 4, 2 };

		ConsoleIO.writef("Entrada: %s%n", Arrays.toString(numeros));
		ConsoleIO.writef("Salida:  %s%n", Arrays.toString(ordenarBurbuja(numeros)));
	}

	public static void main(String[] args) {
		new Ejercicio6().show();
	}
}