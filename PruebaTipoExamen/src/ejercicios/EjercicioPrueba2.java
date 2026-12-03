package ejercicios;

import java.util.Arrays;

import recorrido.ConsoleIO;

public class EjercicioPrueba2 {

	int array[] = new int[] { 1, 5, 4, 5, 1 };

	public void show() {
		countNumbersArray(array, 5);

	}

	public void countNumbersArray(int arrayent[], int num) {
		num = 5;
		int count = 0;
		int ArrayguardarNum[] = new int[2];

		for (int i = 0; i < arrayent.length; i++) {

			if (arrayent[i] == num) {
				ArrayguardarNum[count] = i;
				count++;

			}

		}
		ConsoleIO.writef("Las posiciones que contienen el valor %d son: %s%n", num,
				Arrays.toString(ArrayguardarNum).replace("[", "").replace("]", ""));
		ConsoleIO.writef("El número %d se encuentra en el array %d veces", num, count);

	}

	public static void main(String[] args) {
		new EjercicioPrueba2().show();

	}

}
