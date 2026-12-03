package excepciones;

import java.util.Scanner;

public class Main {

	private ConsoleIO io;

	public Main(ConsoleIO io) {
		this.io = io;
	}

	public void run() {
		io.writeln("--- Productos válidos ---");
		testValid();

		io.writeln("--- Invariante: creación ---");
		tryCreate(0, (byte) 5, 10.0);
		tryCreate(1001, (byte) 5, 10.0);
		tryCreate(10, (byte) -1, 10.0);
		tryCreate(10, (byte) 5, -3.5);

		io.writeln("--- Invariante: métodos ---");
		testInvalidMethods();
	}

	public void show(Producto producto) {
		io.writelnf("%s", producto.toString());
	}

	private void testValid() {
		try {
			Producto first = new Producto(10, (byte) 5, 19.99);
			Producto second = new Producto();
			show(first);
			show(second);

			io.writelnf("Modelo del primero: %d", first.getModel());

			first.setPrice(24.5);
			show(first);

			first.decreaseStock(2);
			show(first);

			io.writelnf("%s", first.introduce());
			io.writelnf("%s", second.introduce());
		} catch (Exception e) {
			io.writelnfColor(ConsoleIO.RED, "Error inesperado: %s", e.getMessage());
		}
	}

	private void tryCreate(int model, byte stock, double price) {
		try {
			show(new Producto(model, stock, price));
		} catch (IllegalArgumentException e) {
			io.writelnfColor(ConsoleIO.RED, "Error de modelo o stock: %s", e.getMessage());
		} catch (Exception e) {
			io.writelnfColor(ConsoleIO.RED, "Error de precio: %s", e.getMessage());
		}
	}

	private void testInvalidMethods() {
		try {
			Producto producto = new Producto(50, (byte) 3, 9.99);

			try {
				producto.setPrice(-1);
			} catch (Exception e) {
				io.writelnfColor(ConsoleIO.RED, "Error de precio: %s", e.getMessage());
			}

			try {
				producto.decreaseStock(10);
			} catch (IllegalArgumentException e) {
				io.writelnfColor(ConsoleIO.RED, "Error de stock: %s", e.getMessage());
			}

			try {
				producto.decreaseStock(-2);
			} catch (IllegalArgumentException e) {
				io.writelnfColor(ConsoleIO.RED, "Error de stock: %s", e.getMessage());
			}

			// El producto sigue siendo correcto tras los errores
			show(producto);
		} catch (Exception e) {
			io.writelnfColor(ConsoleIO.RED, "Error inesperado: %s", e.getMessage());
		}
	}

	public static void main(String[] args) {
		Scanner keyboard = new Scanner(System.in);
		new Main(new ConsoleIO(keyboard)).run();
		keyboard.close();
	}
}
