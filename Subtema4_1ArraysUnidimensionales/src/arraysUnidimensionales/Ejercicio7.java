package arraysUnidimensionales;

public class Ejercicio7 {
	public void mostrarHistograma(int[] numeros) {
		int[] frecuencias = new int[10];

		for (int numero : numeros) {
			if (numero < 0 || numero > 9) {
				throw new IllegalArgumentException("Los números deben estar comprendidos entre 0 y 9.");
			}
			frecuencias[numero]++;
		}

		for (int valor = 0; valor < frecuencias.length; valor++) {
			ConsoleIO.writelnf("%d: %s", valor, "*".repeat(frecuencias[valor]));
		}
	}

	public void show() {
		int[] numeros = { 6, 4, 4, 1, 9, 7, 5, 6, 4, 2, 3, 9, 5, 6, 4 };

		mostrarHistograma(numeros);
	}

	public static void main(String[] args) {
		new Ejercicio7().show();
	}
}
