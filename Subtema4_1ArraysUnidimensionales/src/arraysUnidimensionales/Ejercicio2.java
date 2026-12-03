package arraysUnidimensionales;

public class Ejercicio2 {
	public int multiplicar(int... numeros) {
		int producto = 1;
		for (int numero : numeros) {
			producto *= numero;
		}
		return producto;
	}

	public void show() {
		ConsoleIO.writelnf("multiplicar(2, 3, 4)    = %d", multiplicar(2, 3, 4));
		ConsoleIO.writelnf("multiplicar(5, 6)       = %d", multiplicar(5, 6));
		ConsoleIO.writelnf("multiplicar(7)          = %d", multiplicar(7));
		ConsoleIO.writelnf("multiplicar()           = %d", multiplicar());
	}

	public static void main(String[] args) {
		new Ejercicio2().show();
	}
}
