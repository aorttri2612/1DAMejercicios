package constructores.ejercicio2;

import java.util.Scanner;

import getYSet.ejercicio1.ConsoleIO;

public class Main {

	private ConsoleIO io;

	public Main(ConsoleIO io) {
		this.io = io;
	}

	public void run() {
		Person person = new Person("Ana", 25, 1.65f, "teacher");

		show(person);
	}

	public void show(Person person) {
		ConsoleIO.writef("Nombre: %s%nEdad: %d%nAltura: %.2f%nTrabajo: %s%n", person.getName(), person.getAge(),
				person.getHeight(), person.getWork());
	}

	public static void main(String[] args) {
		Scanner keyboard = new Scanner(System.in);
		new Main(new ConsoleIO(keyboard)).run();
		keyboard.close();
	}
}
