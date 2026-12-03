package excepciones;

public class Producto {

	// Contador de productos creados (compartido por todos los productos)
	private static int created = 0;

	private int model;
	private byte stock;
	private double price;
	private int order;

	// Constructor con parámetros: valida el invariante antes de crear el producto
	public Producto(int model, byte stock, double price) throws Exception {
		setModel(model);
		setStock(stock);
		setPrice(price);
		created++;
		this.order = created;
	}

	// Constructor por defecto
	public Producto() throws Exception {
		this(1, (byte) 0, 0.0);
	}

	// Visible solo para las clases del mismo paquete
	int getModel() {
		return model;
	}

	// Visible también para clases de otros paquetes
	public void setPrice(double price) throws Exception {
		if (price < 0) {
			throw new Exception("El precio debe ser mayor o igual a 0");
		}
		this.price = price;
	}

	private void setModel(int model) {
		if (model < 1 || model > 1000) {
			throw new IllegalArgumentException("El modelo debe estar entre 1 y 1000");
		}
		this.model = model;
	}

	private void setStock(byte stock) {
		if (stock < 0) {
			throw new IllegalArgumentException("El stock debe ser mayor o igual a 0");
		}
		this.stock = stock;
	}

	// Disminuye el stock en la cantidad recibida
	public void decreaseStock(int quantity) {
		if (quantity < 0) {
			throw new IllegalArgumentException("La cantidad a disminuir debe ser mayor o igual a 0");
		}
		if (quantity > stock) {
			throw new IllegalArgumentException(
					"No hay stock suficiente: hay " + stock + " y se quieren quitar " + quantity);
		}
		this.stock -= quantity;
	}

	public String introduce() {
		return String.format("Soy el producto número %d", order);
	}

	@Override
	public String toString() {
		return String.format("Producto [model=%d, stock=%d, price=%.2f]", model, stock, price);
	}
}
