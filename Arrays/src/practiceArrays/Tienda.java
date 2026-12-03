package practiceArrays;

import java.util.Arrays;
import java.util.Scanner;

public class Tienda {
	int[] product = new int[10];

	public void show() {
		@SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);

		for (int i = 0; i < product.length; i++) {
			System.out.printf("Introduce el numero %d: ", i + 1);
			product[i] = sc.nextInt();
		}
		System.out.printf("Productos originales: %s%n", Arrays.toString(product));
		System.out.println(Arrays.toString(ordenarProductos(product)));
		System.out.println(Arrays.toString(ordenarParcialmente(product)));
		System.out.printf("Productos que cuestan 500 o más: %d%n", calcularPrecio(product));
		System.out.println(Arrays.toString(mostrar3mayores(product)));

	}

	public int[] ordenarProductos(int[] product) {

		Arrays.sort(product);
		return product;

	}

	public int[] ordenarParcialmente(int[] product) {

		product = Arrays.copyOfRange(product, 3, 8);
		return product;

	}

	public int calcularPrecio(int[] product) {
		int count = 0;
		for (int k = 0; k < product.length; k++) {
			if (product[k] >= 500) {
				count++;
			}
		}
		return count;

	}

	public int[] mostrar3mayores(int[] product) {
		Arrays.sort(product);
		product = Arrays.copyOfRange(product, 7, 10);
		return product;

	}

	public static void main(String[] args) {
		new Tienda().show();

	}

}
