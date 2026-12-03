package arraysMultidimensionales;

import java.util.Arrays;

public class Ejercicio2 {
	public double elementoMayor(double[][][] datos) {
		double mayor = Double.NEGATIVE_INFINITY;

		for (double[][] plano : datos) {
			for (double[] fila : plano) {
				for (double elemento : fila) {
					if (elemento > mayor) {
						mayor = elemento;
					}
				}
			}
		}

		return mayor;
	}

	public void show() {
		double[][][] datos = { { { 1.5, 2.5 }, { 3.0, -4.2 } }, { { 7.8, 0.1 }, { 5.5, 6.6 } },
				{ { 9.9, 1.1 }, { 2.2, 3.3 } } };

		ConsoleIO.writef("Array: %s%n", Arrays.deepToString(datos));
		ConsoleIO.writelnf("Elemento mayor: %.1f", elementoMayor(datos));
	}

	public static void main(String[] args) {
		new Ejercicio2().show();
	}
}
