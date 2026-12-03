package records;

import java.util.Scanner;

import getYSet.ejercicio1.ConsoleIO;

public class GestionProductos {

	private ConsoleIO io;

	public GestionProductos(ConsoleIO io) {
		this.io = io;
	}

	public void run() {
		Producto camiseta = new Producto(1, "Camiseta", 19.99);
		Producto zapatillas = new Producto(2, "Zapatillas", 59.90);
		Producto gorra = new Producto(3, "Gorra", 12.50);

		io.writeln("--- Productos ---");
		show(camiseta);
		show(zapatillas);
		show(gorra);

		io.writeln("--- Descuentos ---");
		show(zapatillas.aplicarDescuento(20));
		show(gorra.aplicarDescuento(50));

		io.writeln("--- Datos inválidos ---");
		tryCreate(0, "Mesa", 10.0);
		tryCreate(5, "", 10.0);
		tryCreate(6, null, 10.0);
		tryCreate(7, "Silla", -1.0);
		tryDiscount(camiseta, -5);
		tryDiscount(camiseta, 150);
	}

	public void show(Producto producto) {
		io.writelnf("%s", producto.toString());
	}

	private void tryCreate(int id, String nombre, double precio) {
		try {
			show(new Producto(id, nombre, precio));
		} catch (IllegalArgumentException e) {
			io.writelnfColor(ConsoleIO.RED, "Error al crear producto: %s", e.getMessage());
		}
	}

	private void tryDiscount(Producto producto, double porcentaje) {
		try {
			show(producto.aplicarDescuento(porcentaje));
		} catch (IllegalArgumentException e) {
			io.writelnfColor(ConsoleIO.RED, "Error al aplicar descuento: %s", e.getMessage());
		}
	}

	public static void main(String[] args) {
		Scanner keyboard = new Scanner(System.in);
		new GestionProductos(new ConsoleIO(keyboard)).run();
		keyboard.close();
	}
}
