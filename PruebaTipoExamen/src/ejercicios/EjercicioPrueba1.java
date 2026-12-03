package ejercicios;

import java.util.Arrays;

import recorrido.ConsoleIO;

public class EjercicioPrueba1 {

	public void show(int arrayent[]) {

		for (int i = 0; i < arrayent.length; i++) {
			arrayent[0] = 1;

		}
		ConsoleIO.writef("array: %s", Arrays.toString(arrayent));
	}

	public static void main(String[] args) {
		int arrayent[] = new int[] { 8, 7, 9 };
		new EjercicioPrueba1().show(arrayent);
	}

}
