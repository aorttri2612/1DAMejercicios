package constructores.ejercicio3;

import java.util.Scanner;

import getYSet.ejercicio1.ConsoleIO;

public class Main {

	private ConsoleIO io;

	public Main(ConsoleIO io) {
		this.io = io;
	}

	public void run() {
		int enrollmentNumber = io.readIntGreaterThan("Número de matrícula: ", 0);
		String name = io.readStringNonEmpty("Nombre: ");
		double grade1 = readGrade("Nota 1: ");
		double grade2 = readGrade("Nota 2: ");

		Student student = new Student(enrollmentNumber, name);
		student.setGrades(grade1, grade2);

		show(student);
	}

	// Nota entre 0 y 10, ambos incluidos (el rango de ConsoleIO excluye el límite
	// superior)
	private double readGrade(String message) {
		return io.readDoubleInRange(message, 0, Math.nextUp(10.0));
	}

	public void show(Student student) {
		io.writelnf("%s", student);
		io.writef("Nota media: %.2f%n", student.getAverage());
	}

	public static void main(String[] args) {
		Scanner keyboard = new Scanner(System.in);
		new Main(new ConsoleIO(keyboard)).run();
		keyboard.close();
	}
}
