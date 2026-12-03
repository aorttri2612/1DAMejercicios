package bucleFor;

import java.util.Scanner;

public class Ejercicio5 {

	double n1, n2;
	int i;
	Scanner sc = new Scanner(System.in);

	public void doubleAndHalve() {
		System.out.println("Introduce un número entero positivo n1: ");
		n1 = sc.nextInt();
		System.out.println("Introduce un número entero positivo n2: ");
		n2 = sc.nextInt();

		for (i = 1; n1 <= n2; i++) {
			n1 = n1 * 2;
			n2 = n2 / 2;
			System.out.printf("Vuelta %d: n1 = %.2f, n2 = %.2f%n", i, n1, n2);
		}
	}

	public void show() {
		doubleAndHalve();
	}

	public static void main(String[] args) {
		new Ejercicio5().show();
	}
}