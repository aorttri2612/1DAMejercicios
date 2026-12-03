package getYSet.ejercicio1;

import java.util.Scanner;

public class Main {

	private static final ConsoleIO console = new ConsoleIO(new Scanner(System.in));

	public void show() {
		// Crea una persona (con un nombre inicial para que no sea null)
		Person person = new Person();
		person.setName("Carlos");

		ConsoleIO.writelnf("Nombre: %s", person.getName());

		ConsoleIO.write("Introduce un nuevo nombre: ");
		person.setName(console.readStringNonEmpty());

		ConsoleIO.writelnf("Nuevo nombre: %s", person.getName());
	}

	public static void main(String[] args) {
		new Main().show();
	}
}
