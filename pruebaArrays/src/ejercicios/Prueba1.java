package ejercicios;

public class Prueba1 {
// se puede poner = en un arrays si lo limitas
	public void show() {
		int[] grades = { 8, 7, 9 };
		for (int i = 0; i <= (grades.length - 1); i++) {
			System.out.printf("Nota en el índice %d: %d\n", i, grades[i]);
		}
	}

	public static void main(String[] args) {
		new Prueba1().show();
	}
}