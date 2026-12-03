package practiceArrays;

import java.util.Scanner;

public class EjercicioNotas {
	int[] grades = new int[5];
	int sum, passed, failed;

	public void show() {
		double average;
		@SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);
		for (int i = 0; i < grades.length; i++) {
			System.out.printf("Introduce la nota del estudiante %d: ", i + 1);
			grades[i] = sc.nextInt();
			sum += grades[i];

			if (grades[i] >= 70) {
				passed++;
			} else {
				failed++;
			}
		}

		average = (double) sum / grades.length;

		System.out.printf("La media general es: %.2f%n", average);
		System.out.printf("Estudiantes aprobados: %d%n", passed);
		System.out.printf("Estudiantes suspendidos: %d%n", failed);
	}

	public static void main(String[] args) {
		new EjercicioNotas().show();
	}
}