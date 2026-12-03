package getYSet.ejercicio2;

import java.util.Scanner;

import getYSet.ejercicio1.ConsoleIO;

public class Main {
	private static final ConsoleIO console = new ConsoleIO(new Scanner(System.in));

	/** Muestra todos los datos de la persona. */
	public void mostrarDatos(Person person) {
		ConsoleIO.writelnf("Nombre:   %s", person.getName());
		ConsoleIO.writelnf("Edad:     %d años", person.getAge());
		ConsoleIO.writelnf("Altura:   %.2f m", person.getHeight());
		ConsoleIO.writelnf("Trabajo:  %s", person.getWork());
	}

	/** Solicita al usuario nuevos datos y se los asigna a la persona. */
	public void pedirDatos(Person person) {
		ConsoleIO.write("Introduce el nuevo nombre: ");
		person.setName(console.readStringNonEmpty());

		ConsoleIO.write("Introduce la nueva edad: ");
		person.setAge(console.readIntInRange(0, 150));

		ConsoleIO.write("Introduce la nueva altura (en metros): ");
		person.setHeight(console.readFloatGreaterThan(0));

		ConsoleIO.write("Introduce el nuevo trabajo: ");
		person.setWork(console.readStringNonEmpty());
	}

	public void show() {
		// Crea una persona con unos datos iniciales
		Person person = new Person();
		person.setName("Carlos");
		person.setAge(30);
		person.setHeight(1.75f);
		person.setWork("Albañil");

		ConsoleIO.writeln("Datos de la persona:");
		mostrarDatos(person);

		ConsoleIO.writeln();
		pedirDatos(person);

		ConsoleIO.writeln();
		ConsoleIO.writeln("Nuevos datos de la persona:");
		mostrarDatos(person);
	}

	public static void main(String[] args) {
		new Main().show();
	}
}
