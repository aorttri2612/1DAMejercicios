package practiceArrays;

import java.util.Arrays;
import java.util.Scanner;

public class Estudiantes {
	int[] grades = new int[5];

	public void show() {
		@SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);
		for (int i = 0; i < grades.length; i++) {
			System.out.printf("Introduce la nota del estudiante %d: ", i + 1);
			grades[i] = sc.nextInt();
		}
		notas(grades);
		System.out.println(Arrays.toString(grades));

	}

	public void notas(int[] grades) {
		for (int j = 0; j < grades.length; j++) {
			grades[j] += 5;
			if (grades[j] > 100) {
				grades[j] = 100;
			}
		}
	}

	public static void main(String[] args) {
		new Estudiantes().show();

	}

}
