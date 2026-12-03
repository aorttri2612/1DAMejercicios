package visibilidad;

import getYSet.ejercicio1.ConsoleIO;

public class Visibility {

	private ConsoleIO io;

	public Visibility(ConsoleIO io) {
		this.io = io;
	}

	private void privateMethod() {
		io.writelnf("Se ha ejecutado el método %s", "private");
	}

	// Sin modificador: visibilidad de paquete (friendly)
	void packageMethod() {
		io.writelnf("Se ha ejecutado el método %s", "friendly (paquete)");
	}

	public void publicMethod() {
		io.writelnf("Se ha ejecutado el método %s", "public");
	}

	// 1. Misma clase: se ven los tres
	public void testSameClass() {
		privateMethod();
		packageMethod();
		publicMethod();
	}
}
