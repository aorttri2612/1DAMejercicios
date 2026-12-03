package practiceArrays;

import java.util.Arrays;
import java.util.Scanner;

public class EjercicioPrueba {
	int[] number = new int[10];

	public void show() {
		int mayor = 0;
		int menor = 0;

		@SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);

		for (int i = 0; i < number.length; i++) {
			System.out.printf("Introduce el numero %d: ", i + 1);
			number[i] = sc.nextInt();
			mayor = number[i];
			menor = number[i];
		}

		System.out.printf("Comprobar que se guarden los números: %s%n", Arrays.toString(number));
		for (int j = 0; j < number.length; j++) {
			if (number[j] > mayor) {
				mayor = number[j];
			} else {
				if (number[j] < menor) {
					menor = number[j];
				}
			}

		}
		System.out.println("El número mayor es: " + mayor);
		System.out.println("El número menor es: " + menor);

	}

	public static void main(String[] args) {
		new EjercicioPrueba().show();
	}

}
