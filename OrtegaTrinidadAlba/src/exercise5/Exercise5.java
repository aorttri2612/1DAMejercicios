package exercise5;

import java.util.Scanner;

import userRequests.ConsoleIO;

public class Exercise5 {

	private ConsoleIO io = new ConsoleIO(new Scanner(System.in));

	public void show() {
		part1();
		part2();
		part3();
		part4();
		part5();
		part6();
	}

	public void part1() {
		io.writeln("Apartado 1 ");
		try {
			Room habitacion = new Room(101, (byte) 5, 75.87);
			io.writeln(String.format("El número de habitación es %d", habitacion.getNumber()));
			io.writeln(habitacion.creationOrderMessage());

			habitacion.reduceCapacity((byte) 2);
			io.writeln(String.format("Tras reducir 2 plazas, la capacidad es %d", habitacion.getCapacity()));

			habitacion.setNightlyRate(44.99);
			io.writeln(String.format("El nuevo precio por noche es %.2f", habitacion.getNightlyRate()));
		} catch (IllegalArgumentException e) {
			io.writelnError("Error: " + e.getMessage());
		}
	}

	public void part2() {
		io.writeln("Apartado 2 ");
		Room habitacion = new Room();
		io.writeln(habitacion.creationOrderMessage());
		io.writeln(habitacion);
		try {
			habitacion.setNightlyRate(0);
		} catch (IllegalArgumentException e) {
			io.writelnError("Error: " + e.getMessage());
		}
		io.writeln(habitacion);
	}

	public void part3() {
		io.writeln("Apartado 3 ");
		try {
			Room habitacion = new Room(301, (byte) 4, 55.93);
			io.writeln(habitacion);
		} catch (IllegalArgumentException e) {
			io.writelnError("Error: " + e.getMessage());
		}
	}

	public void part4() {
		io.writeln("Apartado 4 ");
		try {
			Room habitacion = new Room(175, (byte) 7, 105.25);
			io.writeln(habitacion);
		} catch (IllegalArgumentException e) {
			io.writelnError("Error: " + e.getMessage());
		}
	}

	public void part5() {
		io.writeln("Apartado 5 ");
		try {
			Room habitacion = new Room(175, (byte) 7, -45);
			io.writeln(habitacion);
		} catch (IllegalArgumentException e) {
			io.writelnError("Error: " + e.getMessage());
		}
	}

	public void part6() {
		io.writeln("Apartado 6 ");
		Room habitacion = null;
		try {
			habitacion = new Room(285, (byte) 4, 62.15);
			io.writeln(habitacion);
			io.writeln(habitacion.creationOrderMessage());

			habitacion.reduceCapacity((byte) -3);
		} catch (IllegalArgumentException e) {
			io.writelnError("Error: " + e.getMessage());
		}
		try {
			habitacion.reduceCapacity((byte) 5);
		} catch (IllegalArgumentException e) {
			io.writelnError("Error: " + e.getMessage());
		}
		io.writeln(habitacion);
	}

	public static void main(String[] args) {
		new Exercise5().show();
	}
}