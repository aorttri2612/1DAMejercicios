package usoThis.ejercicio2;

import java.util.Scanner;

import getYSet.ejercicio1.ConsoleIO;

public class Main {

	private ConsoleIO io;

	public Main(ConsoleIO io) {
		this.io = io;
	}

	public void run() {
		Person ana = new Person("Ana", 30, 1.65f, "teacher");
		ana.setSalary(1500.0);
		Person luis = new Person("Luis", 28, 1.80f, "engineer");
		luis.setSalary(2000.0);

		io.writeln("--- Sueldos iniciales ---");
		show(ana);
		show(luis);

		ana.addSalary(luis);
		io.writeln("--- Tras ana.addSalary(luis) ---");
		show(ana);

		ana.doubleSalary();
		io.writeln("--- Tras ana.doubleSalary() ---");
		show(ana);
	}

	public void show(Person person) {
		io.writef("%s | edad: %d | sueldo: %.2f%n", person.getName(), person.getAge(), person.getSalary());
	}

	public static void main(String[] args) {
		Scanner keyboard = new Scanner(System.in);
		new Main(new ConsoleIO(keyboard)).run();
		keyboard.close();
	}
}
