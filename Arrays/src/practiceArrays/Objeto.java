package practiceArrays;

import java.util.Arrays;

public class Objeto {

	public static void main(String[] args) {

		Libro libro = new Libro("harry Potter", 300);
		Libro libro1 = new Libro("harry Potter1", 301);

		Libro[] libros;
		libros = new Libro[2];
		libros[0] = libro;
		libros[1] = libro1;

		int[] a;
		int[] b = { 3, 4, 5, 6, 7, 8 };
		a = b;
		System.out.println(Arrays.toString(b));// [3, 4, 5, 6, 7, 8]
		a[0] = 1;
		System.out.println(Arrays.toString(b));// [1, 4, 5, 6, 7, 8]

	}

}
