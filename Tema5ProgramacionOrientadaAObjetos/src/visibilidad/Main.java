package visibilidad;

import java.util.Scanner;

import getYSet.ejercicio1.ConsoleIO;
import visibilidad.otroPaquete.OtherPackage;

public class Main {

	private ConsoleIO io;

	public Main(ConsoleIO io) {
		this.io = io;
	}

	public void run() {
		Visibility visibility = new Visibility(io);

		io.writeln("--- 1. Misma clase ---");
		visibility.testSameClass();

		io.writeln("--- 2. Mismo paquete ---");
		new SamePackage(visibility).testSamePackage();

		io.writeln("--- 3. Otro paquete ---");
		new OtherPackage(visibility).testOtherPackage();
	}

	public static void main(String[] args) {
		Scanner keyboard = new Scanner(System.in);
		new Main(new ConsoleIO(keyboard)).run();
		keyboard.close();
	}
}
