package arraysMultidimensionales;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsoleIO {
	// Códigos ANSI para los colores del texto
	public static final String RESET = "\u001B[0m";
	public static final String RESET_TEXT = "\u001B[39m";
	public static final String BLACK = "\u001B[30m";
	public static final String RED = "\u001B[31m";
	public static final String GREEN = "\u001B[32m";
	public static final String YELLOW = "\u001B[33m";
	public static final String BLUE = "\u001B[34m";
	public static final String MAGENTA = "\u001B[35m";
	public static final String CYAN = "\u001B[36m";
	public static final String WHITE = "\u001B[37m";

	private Scanner keyboard;

	public ConsoleIO(Scanner keyboard) {
		this.keyboard = keyboard;
	}

	/* ================= MÉTODOS DE SALIDA ================= */

	public static void write(String text) {
		System.out.print(text);
	}

	public static void writeln(String text) {
		System.out.println(text);
	}

	public void writeColor(String text, String color) {
		System.out.print(color + text + RESET_TEXT);
	}

	public void writelnColor(String text, String color) {
		System.out.println(color + text + RESET_TEXT);
	}

	public static void write(int value) {
		System.out.print(value);
	}

	public void writeln(int value) {
		System.out.println(value);
	}

	public void writeColor(int value, String color) {
		System.out.print(color + value + RESET_TEXT);
	}

	public void writelnColor(int value, String color) {
		System.out.println(color + value + RESET_TEXT);
	}

	public void write(double value) {
		System.out.print(value);
	}

	public void writeln(double value) {
		System.out.println(value);
	}

	public void writeColor(double value, String color) {
		System.out.print(color + value + RESET_TEXT);
	}

	public void writelnColor(double value, String color) {
		System.out.println(color + value + RESET_TEXT);
	}

	public void write(char value) {
		System.out.print(value);
	}

	public void writeln(char value) {
		System.out.println(value);
	}

	public void writeColor(char value, String color) {
		System.out.print(color + value + RESET_TEXT);
	}

	public void writelnColor(char value, String color) {
		System.out.println(color + value + RESET_TEXT);
	}

	public void write(boolean value) {
		System.out.print(value);
	}

	public void writeln(boolean value) {
		System.out.println(value);
	}

	public void writeColor(boolean value, String color) {
		System.out.print(color + value + RESET_TEXT);
	}

	public void writelnColor(boolean value, String color) {
		System.out.println(color + value + RESET_TEXT);
	}

	public void write(long value) {
		System.out.print(value);
	}

	public void writeln(long value) {
		System.out.println(value);
	}

	public void writeColor(long value, String color) {
		System.out.print(color + value + RESET_TEXT);
	}

	public void writelnColor(long value, String color) {
		System.out.println(color + value + RESET_TEXT);
	}

	public void write(float value) {
		System.out.print(value);
	}

	public void writeln(float value) {
		System.out.println(value);
	}

	public void writeColor(float value, String color) {
		System.out.print(color + value + RESET_TEXT);
	}

	public void writelnColor(float value, String color) {
		System.out.println(color + value + RESET_TEXT);
	}

	public void write(Object value) {
		System.out.print(value);
	}

	public void writeln(Object value) {
		System.out.println(value);
	}

	public void writeColor(Object value, String color) {
		System.out.print(color + value + RESET_TEXT);
	}

	public void writelnColor(Object value, String color) {
		System.out.println(color + value + RESET_TEXT);
	}

	public static void writelnf(String format, Object... args) {
		System.out.printf(format + "%n", args);
	}

	public void writefColor(String color, String format, Object... args) {
		System.out.print(color + String.format(format, args) + RESET_TEXT);
	}

	public void writelnfColor(String color, String format, Object... args) {
		System.out.println(color + String.format(format, args) + RESET_TEXT);
	}

	public static void writeln() {
		System.out.println();
	}

	public static void writef(String format, Object... args) {
		System.out.printf(format, args);
	}

	// Restablece el color del texto y del fondo
	public void writeReset() {
		System.out.print(RESET);
	}

	// Restablece solo el color del texto
	public void writeResetText() {
		System.out.print(RESET_TEXT);
	}

	public void writeError(Object value) {
		System.err.print(value);
	}

	public void writelnError(Object value) {
		System.err.println(value);
	}

	public void writefError(String format, Object... args) {
		System.err.printf(format, args);
	}

	/* ================= MÉTODOS DE ENTRADA ================= */
	// Limpiar el teclado
	private void cleanInput() {
		keyboard.nextLine();
	}

	/* === INT === */
	public int readInt() {
		int value = 0;
		boolean error;
		do {
			try {
				value = keyboard.nextInt();
				error = false;
			} catch (InputMismatchException e) {
				System.err.print("¡Error! Eso no es un número entero. Inténtalo de nuevo: ");
				error = true;
			} finally {
				cleanInput();
			}
		} while (error);
		return value;
	}

	public int readInt(String message) {
		write(message);
		return readInt();
	}

	public int readIntLessThan(int upperBound) {
		int value = readInt();
		while (value >= upperBound) {
			System.err.printf("¡Error! El número debe ser menor que %d. Inténtalo de nuevo: ", upperBound);
			value = readInt();
		}
		return value;
	}

	public int readIntLessThan(String message, int upperBound) {
		write(message);
		return readIntLessThan(upperBound);
	}

	public int readIntLessOrEqualThan(int upperBound) {
		int value = readInt();
		while (value > upperBound) {
			System.err.printf("¡Error! El número debe ser menor o igual que %d. Inténtalo de nuevo: ", upperBound);
			value = readInt();
		}
		return value;
	}

	public int readIntLessOrEqualThan(String message, int upperBound) {
		write(message);
		return readIntLessOrEqualThan(upperBound);
	}

	public int readIntGreaterThan(int lowerBound) {
		int value = readInt();
		while (value <= lowerBound) {
			System.err.printf("¡Error! El número debe ser mayor que %d. Inténtalo de nuevo: ", lowerBound);
			value = readInt();
		}
		return value;
	}

	public int readIntGreaterThan(String message, int lowerBound) {
		write(message);
		return readIntGreaterThan(lowerBound);
	}

	public int readIntGreaterOrEqualThan(int lowerBound) {
		int value = readInt();
		while (value < lowerBound) {
			System.err.printf("¡Error! El número debe ser mayor o igual que %d. Inténtalo de nuevo: ", lowerBound);
			value = readInt();
		}
		return value;
	}

	public int readIntGreaterOrEqualThan(String message, int lowerBound) {
		write(message);
		return readIntGreaterOrEqualThan(lowerBound);
	}

	// Rango [lowerBound, upperBound): lowerBound incluido, upperBound excluido
	public int readIntInRange(int lowerBound, int upperBound) {
		int value = readInt();
		while (value < lowerBound || value >= upperBound) {
			System.err.printf("¡Error! El número debe estar en el rango [%d, %d). Inténtalo de nuevo: ", lowerBound,
					upperBound);
			value = readInt();
		}
		return value;
	}

	public int readIntInRange(String message, int lowerBound, int upperBound) {
		write(message);
		return readIntInRange(lowerBound, upperBound);
	}

	/* === BYTE === */
	public byte readByte() {
		byte value = 0;
		boolean error;
		do {
			try {
				value = keyboard.nextByte();
				error = false;
			} catch (InputMismatchException e) {
				System.err.print("¡Error! Eso no es un número byte. Inténtalo de nuevo: ");
				error = true;
			} finally {
				cleanInput();
			}
		} while (error);
		return value;
	}

	public byte readByte(String message) {
		write(message);
		return readByte();
	}

	public byte readByteLessThan(byte upperBound) {
		byte value = readByte();
		while (value >= upperBound) {
			System.err.printf("¡Error! El número debe ser menor que %d. Inténtalo de nuevo: ", upperBound);
			value = readByte();
		}
		return value;
	}

	public byte readByteLessThan(String message, byte upperBound) {
		write(message);
		return readByteLessThan(upperBound);
	}

	public byte readByteLessOrEqualThan(byte upperBound) {
		byte value = readByte();
		while (value > upperBound) {
			System.err.printf("¡Error! El número debe ser menor o igual que %d. Inténtalo de nuevo: ", upperBound);
			value = readByte();
		}
		return value;
	}

	public byte readByteLessOrEqualThan(String message, byte upperBound) {
		write(message);
		return readByteLessOrEqualThan(upperBound);
	}

	public byte readByteGreaterThan(byte lowerBound) {
		byte value = readByte();
		while (value <= lowerBound) {
			System.err.printf("¡Error! El número debe ser mayor que %d. Inténtalo de nuevo: ", lowerBound);
			value = readByte();
		}
		return value;
	}

	public byte readByteGreaterThan(String message, byte lowerBound) {
		write(message);
		return readByteGreaterThan(lowerBound);
	}

	public byte readByteGreaterOrEqualThan(byte lowerBound) {
		byte value = readByte();
		while (value < lowerBound) {
			System.err.printf("¡Error! El número debe ser mayor o igual que %d. Inténtalo de nuevo: ", lowerBound);
			value = readByte();
		}
		return value;
	}

	public byte readByteGreaterOrEqualThan(String message, byte lowerBound) {
		write(message);
		return readByteGreaterOrEqualThan(lowerBound);
	}

	// Rango [lowerBound, upperBound): lowerBound incluido, upperBound excluido
	public byte readByteInRange(byte lowerBound, byte upperBound) {
		byte value = readByte();
		while (value < lowerBound || value >= upperBound) {
			System.err.printf("¡Error! El número debe estar en el rango [%d, %d). Inténtalo de nuevo: ", lowerBound,
					upperBound);
			value = readByte();
		}
		return value;
	}

	public byte readByteInRange(String message, byte lowerBound, byte upperBound) {
		write(message);
		return readByteInRange(lowerBound, upperBound);
	}

	/* === SHORT === */
	public short readShort() {
		short value = 0;
		boolean error;
		do {
			try {
				value = keyboard.nextShort();
				error = false;
			} catch (InputMismatchException e) {
				System.err.print("¡Error! Eso no es un número short. Inténtalo de nuevo: ");
				error = true;
			} finally {
				cleanInput();
			}
		} while (error);
		return value;
	}

	public short readShort(String message) {
		write(message);
		return readShort();
	}

	public short readShortLessThan(short upperBound) {
		short value = readShort();
		while (value >= upperBound) {
			System.err.printf("¡Error! El número debe ser menor que %d. Inténtalo de nuevo: ", upperBound);
			value = readShort();
		}
		return value;
	}

	public short readShortLessThan(String message, short upperBound) {
		write(message);
		return readShortLessThan(upperBound);
	}

	public short readShortLessOrEqualThan(short upperBound) {
		short value = readShort();
		while (value > upperBound) {
			System.err.printf("¡Error! El número debe ser menor o igual que %d. Inténtalo de nuevo: ", upperBound);
			value = readShort();
		}
		return value;
	}

	public short readShortLessOrEqualThan(String message, short upperBound) {
		write(message);
		return readShortLessOrEqualThan(upperBound);
	}

	public short readShortGreaterThan(short lowerBound) {
		short value = readShort();
		while (value <= lowerBound) {
			System.err.printf("¡Error! El número debe ser mayor que %d. Inténtalo de nuevo: ", lowerBound);
			value = readShort();
		}
		return value;
	}

	public short readShortGreaterThan(String message, short lowerBound) {
		write(message);
		return readShortGreaterThan(lowerBound);
	}

	public short readShortGreaterOrEqualThan(short lowerBound) {
		short value = readShort();
		while (value < lowerBound) {
			System.err.printf("¡Error! El número debe ser mayor o igual que %d. Inténtalo de nuevo: ", lowerBound);
			value = readShort();
		}
		return value;
	}

	public short readShortGreaterOrEqualThan(String message, short lowerBound) {
		write(message);
		return readShortGreaterOrEqualThan(lowerBound);
	}

	// Rango [lowerBound, upperBound): lowerBound incluido, upperBound excluido
	public short readShortInRange(short lowerBound, short upperBound) {
		short value = readShort();
		while (value < lowerBound || value >= upperBound) {
			System.err.printf("¡Error! El número debe estar en el rango [%d, %d). Inténtalo de nuevo: ", lowerBound,
					upperBound);
			value = readShort();
		}
		return value;
	}

	public short readShortInRange(String message, short lowerBound, short upperBound) {
		write(message);
		return readShortInRange(lowerBound, upperBound);
	}

	/* === LONG === */
	public long readLong() {
		long value = 0;
		boolean error;
		do {
			try {
				value = keyboard.nextLong();
				error = false;
			} catch (InputMismatchException e) {
				System.err.print("¡Error! Eso no es un número long. Inténtalo de nuevo: ");
				error = true;
			} finally {
				cleanInput();
			}
		} while (error);
		return value;
	}

	public long readLong(String message) {
		write(message);
		return readLong();
	}

	public long readLongLessThan(long upperBound) {
		long value = readLong();
		while (value >= upperBound) {
			System.err.printf("¡Error! El número debe ser menor que %d. Inténtalo de nuevo: ", upperBound);
			value = readLong();
		}
		return value;
	}

	public long readLongLessThan(String message, long upperBound) {
		write(message);
		return readLongLessThan(upperBound);
	}

	public long readLongLessOrEqualThan(long upperBound) {
		long value = readLong();
		while (value > upperBound) {
			System.err.printf("¡Error! El número debe ser menor o igual que %d. Inténtalo de nuevo: ", upperBound);
			value = readLong();
		}
		return value;
	}

	public long readLongLessOrEqualThan(String message, long upperBound) {
		write(message);
		return readLongLessOrEqualThan(upperBound);
	}

	public long readLongGreaterThan(long lowerBound) {
		long value = readLong();
		while (value <= lowerBound) {
			System.err.printf("¡Error! El número debe ser mayor que %d. Inténtalo de nuevo: ", lowerBound);
			value = readLong();
		}
		return value;
	}

	public long readLongGreaterThan(String message, long lowerBound) {
		write(message);
		return readLongGreaterThan(lowerBound);
	}

	public long readLongGreaterOrEqualThan(long lowerBound) {
		long value = readLong();
		while (value < lowerBound) {
			System.err.printf("¡Error! El número debe ser mayor o igual que %d. Inténtalo de nuevo: ", lowerBound);
			value = readLong();
		}
		return value;
	}

	public long readLongGreaterOrEqualThan(String message, long lowerBound) {
		write(message);
		return readLongGreaterOrEqualThan(lowerBound);
	}

	// Rango [lowerBound, upperBound): lowerBound incluido, upperBound excluido
	public long readLongInRange(long lowerBound, long upperBound) {
		long value = readLong();
		while (value < lowerBound || value >= upperBound) {
			System.err.printf("¡Error! El número debe estar en el rango [%d, %d). Inténtalo de nuevo: ", lowerBound,
					upperBound);
			value = readLong();
		}
		return value;
	}

	public long readLongInRange(String message, long lowerBound, long upperBound) {
		write(message);
		return readLongInRange(lowerBound, upperBound);
	}

	/* === DOUBLE === */
	public double readDouble() {
		double value = 0;
		boolean error;
		do {
			try {
				value = keyboard.nextDouble();
				error = false;
			} catch (InputMismatchException e) {
				System.err.print("¡Error! Eso no es un número decimal. Inténtalo de nuevo: ");
				error = true;
			} finally {
				cleanInput();
			}
		} while (error);
		return value;
	}

	public double readDouble(String message) {
		write(message);
		return readDouble();
	}

	public double readDoubleLessThan(double upperBound) {
		double value = readDouble();
		while (value >= upperBound) {
			System.err.printf("¡Error! El número debe ser menor que %f. Inténtalo de nuevo: ", upperBound);
			value = readDouble();
		}
		return value;
	}

	public double readDoubleLessThan(String message, double upperBound) {
		write(message);
		return readDoubleLessThan(upperBound);
	}

	public double readDoubleLessOrEqualThan(double upperBound) {
		double value = readDouble();
		while (value > upperBound) {
			System.err.printf("¡Error! El número debe ser menor o igual que %f. Inténtalo de nuevo: ", upperBound);
			value = readDouble();
		}
		return value;
	}

	public double readDoubleLessOrEqualThan(String message, double upperBound) {
		write(message);
		return readDoubleLessOrEqualThan(upperBound);
	}

	public double readDoubleGreaterThan(double lowerBound) {
		double value = readDouble();
		while (value <= lowerBound) {
			System.err.printf("¡Error! El número debe ser mayor que %f. Inténtalo de nuevo: ", lowerBound);
			value = readDouble();
		}
		return value;
	}

	public double readDoubleGreaterThan(String message, double lowerBound) {
		write(message);
		return readDoubleGreaterThan(lowerBound);
	}

	public double readDoubleGreaterOrEqualThan(double lowerBound) {
		double value = readDouble();
		while (value < lowerBound) {
			System.err.printf("¡Error! El número debe ser mayor o igual que %f. Inténtalo de nuevo: ", lowerBound);
			value = readDouble();
		}
		return value;
	}

	public double readDoubleGreaterOrEqualThan(String message, double lowerBound) {
		write(message);
		return readDoubleGreaterOrEqualThan(lowerBound);
	}

	// Rango [lowerBound, upperBound): lowerBound incluido, upperBound excluido
	public double readDoubleInRange(double lowerBound, double upperBound) {
		double value = readDouble();
		while (value < lowerBound || value >= upperBound) {
			System.err.printf("¡Error! El número debe estar en el rango [%f, %f). Inténtalo de nuevo: ", lowerBound,
					upperBound);
			value = readDouble();
		}
		return value;
	}

	public double readDoubleInRange(String message, double lowerBound, double upperBound) {
		write(message);
		return readDoubleInRange(lowerBound, upperBound);
	}

	/* === FLOAT === */
	public float readFloat() {
		float value = 0;
		boolean error;
		do {
			try {
				value = keyboard.nextFloat();
				error = false;
			} catch (InputMismatchException e) {
				System.err.print("¡Error! Eso no es un número float. Inténtalo de nuevo: ");
				error = true;
			} finally {
				cleanInput();
			}
		} while (error);
		return value;
	}

	public float readFloat(String message) {
		write(message);
		return readFloat();
	}

	public float readFloatLessThan(float upperBound) {
		float value = readFloat();
		while (value >= upperBound) {
			System.err.printf("¡Error! El número debe ser menor que %f. Inténtalo de nuevo: ", upperBound);
			value = readFloat();
		}
		return value;
	}

	public float readFloatLessThan(String message, float upperBound) {
		write(message);
		return readFloatLessThan(upperBound);
	}

	public float readFloatLessOrEqualThan(float upperBound) {
		float value = readFloat();
		while (value > upperBound) {
			System.err.printf("¡Error! El número debe ser menor o igual que %f. Inténtalo de nuevo: ", upperBound);
			value = readFloat();
		}
		return value;
	}

	public float readFloatLessOrEqualThan(String message, float upperBound) {
		write(message);
		return readFloatLessOrEqualThan(upperBound);
	}

	public float readFloatGreaterThan(float lowerBound) {
		float value = readFloat();
		while (value <= lowerBound) {
			System.err.printf("¡Error! El número debe ser mayor que %f. Inténtalo de nuevo: ", lowerBound);
			value = readFloat();
		}
		return value;
	}

	public float readFloatGreaterThan(String message, float lowerBound) {
		write(message);
		return readFloatGreaterThan(lowerBound);
	}

	public float readFloatGreaterOrEqualThan(float lowerBound) {
		float value = readFloat();
		while (value < lowerBound) {
			System.err.printf("¡Error! El número debe ser mayor o igual que %f. Inténtalo de nuevo: ", lowerBound);
			value = readFloat();
		}
		return value;
	}

	public float readFloatGreaterOrEqualThan(String message, float lowerBound) {
		write(message);
		return readFloatGreaterOrEqualThan(lowerBound);
	}

	// Rango [lowerBound, upperBound): lowerBound incluido, upperBound excluido
	public float readFloatInRange(float lowerBound, float upperBound) {
		float value = readFloat();
		while (value < lowerBound || value >= upperBound) {
			System.err.printf("¡Error! El número debe estar en el rango [%f, %f). Inténtalo de nuevo: ", lowerBound,
					upperBound);
			value = readFloat();
		}
		return value;
	}

	public float readFloatInRange(String message, float lowerBound, float upperBound) {
		write(message);
		return readFloatInRange(lowerBound, upperBound);
	}

	/* === STRING === */
	public String readString() {
		return keyboard.nextLine();
	}

	public String readString(String message) {
		write(message);
		return readString();
	}

	// Cadena de como máximo maxLength caracteres
	public String readString(int maxLength) {
		String input = readString();
		while (input.length() > maxLength) {
			System.err.printf("¡Error! La cadena no puede tener más de %d caracteres. Inténtalo de nuevo: ", maxLength);
			input = readString();
		}
		return input;
	}

	public String readString(String message, int maxLength) {
		write(message);
		return readString(maxLength);
	}

	// Cadena que no puede estar vacía
	public String readStringNonEmpty() {
		String input = readString().trim();
		while (input.isEmpty()) {
			System.err.print("¡Error! No puedes dejarlo vacío. Inténtalo de nuevo: ");
			input = readString().trim();
		}
		return input;
	}

	public String readStringNonEmpty(String message) {
		write(message);
		return readStringNonEmpty();
	}

	/* === CHAR === */
	// Si se introduce más de un carácter (o ninguno), se vuelve a pedir
	public char readChar() {
		String input = readString();
		while (input.length() != 1) {
			System.err.print("¡Error! Debes introducir un solo carácter. Inténtalo de nuevo: ");
			input = readString();
		}
		return input.charAt(0);
	}

	public char readChar(String message) {
		write(message);
		return readChar();
	}

	// Carácter de un conjunto permitido
	public char readCharInOptions(char... options) {
		while (true) {
			char c = readChar();
			for (char option : options) {
				if (Character.toLowerCase(c) == Character.toLowerCase(option)) {
					return c;
				}
			}
			System.err.printf("¡Error! Introduce uno de estos caracteres: %s: ", Arrays.toString(options));
		}
	}

	public char readCharInOptions(String message, char... options) {
		write(message);
		return readCharInOptions(options);
	}

	/* === BOOLEAN === */
	public boolean readBooleanUsingChar(char affirmativeValue, char negativeValue) {
		while (true) {
			char c = Character.toLowerCase(readChar());
			if (c == Character.toLowerCase(affirmativeValue)) {
				return true;
			}
			if (c == Character.toLowerCase(negativeValue)) {
				return false;
			}
			System.err.printf("¡Error! Introduce \"%c\" para sí o \"%c\" para no: ", affirmativeValue, negativeValue);
		}
	}

	public boolean readBooleanUsingChar(String message, char affirmativeValue, char negativeValue) {
		write(message);
		return readBooleanUsingChar(affirmativeValue, negativeValue);
	}
}
