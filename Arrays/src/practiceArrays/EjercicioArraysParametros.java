package practiceArrays;

import java.util.Arrays;
import java.util.Scanner;

public class EjercicioArraysParametros {
	int[] numbers = new int[5];

	public void show() {
		@SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);
		for (int i = 0; i < numbers.length; i++) {
			System.out.printf("Introduce el número %d: ", i + 1);
			numbers[i] = sc.nextInt();
		}
		duplicarNumeros(numbers);
		System.out.println(Arrays.toString(numbers));
	}

	public void duplicarNumeros(int[] numbers) {

		for (int j = 0; j < numbers.length; j++) {
			numbers[j] *= 2;
		}

	}

	public static void main(String[] args) {
		new EjercicioArraysParametros().show();

	}

}
