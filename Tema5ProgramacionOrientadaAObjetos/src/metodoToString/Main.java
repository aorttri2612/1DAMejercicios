package metodoToString;

import java.util.Scanner;

public class Main {

	private ConsoleIO io;

	public Main(ConsoleIO io) {
		this.io = io;
	}

	public void run() {
		Person person = new Person();
		person.setName("Ana");
		person.setAge(25);
		person.setHeight(1.65f);
		person.setWork("teacher");

		show(person);
	}

	public void show(Person person) {
		io.writelnf("%s", person.toString());
	}

	public static void main(String[] args) {
		Scanner keyboard = new Scanner(System.in);
		new Main(new ConsoleIO(keyboard)).run();
		keyboard.close();
	}
}