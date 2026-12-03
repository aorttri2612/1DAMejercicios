package arraysUnidimensionales;

public class Ejercicio4 {
	public void mostrarApariciones(int[] numeros, int buscado) {
		StringBuilder posiciones = new StringBuilder();
		int veces = 0;

		for (int i = 0; i < numeros.length; i++) {
			if (numeros[i] == buscado) {
				if (veces > 0) {
					posiciones.append(",");
				}
				posiciones.append(i + 1);
				veces++;
			}
		}

		if (veces == 0) {
			ConsoleIO.writelnf("El número %d no se encuentra en el array.", buscado);
		} else {
			ConsoleIO.writelnf("Las posiciones que contienen el valor %d son: %s.", buscado, posiciones);
			ConsoleIO.writelnf("El número %d se encuentra %d %s en el array.", buscado, veces,
					veces == 1 ? "vez" : "veces");
		}
	}

	public void show() {
		int[] numeros = { 1, 5, 4, 5, 1 };

		mostrarApariciones(numeros, 5);
		ConsoleIO.writeln();
		mostrarApariciones(numeros, 4);
		ConsoleIO.writeln();
		mostrarApariciones(numeros, 9);
	}

	public static void main(String[] args) {
		new Ejercicio4().show();
	}

}
