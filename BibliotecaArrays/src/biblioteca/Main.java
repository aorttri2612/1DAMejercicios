package biblioteca;

import java.util.Scanner;

public class Main {

	Libro[] mostrarLibro = new Libro[1];

	@SuppressWarnings("resource")
	public void show() {

		for (int i = 0; i < mostrarLibro.length; i++) {
			mostrarLibro[i] = new Libro();
			System.out.println("¿cuál es el código del libro?");
			Scanner sc = new Scanner(System.in);
			mostrarLibro[i].setCodigo(sc.nextInt());
			sc.nextLine();
			System.out.println("¿cuál es el autor del libro?");
			mostrarLibro[i].setAutor(sc.nextLine());
			sc.nextLine();
			System.out.println("¿cuál es el titulo del libro?");
			mostrarLibro[i].setTitulo(sc.nextLine());
			sc.nextLine();
			System.out.println("¿cuál es el precio del libro?");
			mostrarLibro[i].setPrecio(sc.nextInt());
			sc.nextLine();
			System.out.println("¿cuál es la disponibilidad del libro?");
			mostrarLibro[i].setDisponibilidad(sc.nextInt());
			sc.nextLine();
		}
	}

	public static void main(String[] args) {
		new Main().show();

	}

}
