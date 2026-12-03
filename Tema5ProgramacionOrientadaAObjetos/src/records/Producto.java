package records;

public record Producto(int id, String nombre, double precio) {

	// Constructor canónico compacto con validaciones
	public Producto {
		if (id <= 0) {
			throw new IllegalArgumentException("El id debe ser un número positivo");
		}
		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre no puede ser nulo ni vacío");
		}
		if (precio < 0) {
			throw new IllegalArgumentException("El precio no puede ser negativo");
		}
	}

	// Devuelve un nuevo producto con el precio rebajado (redondeado a 2 decimales)
	public Producto aplicarDescuento(double porcentaje) {
		if (porcentaje < 0 || porcentaje > 100) {
			throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
		}
		double nuevoPrecio = Math.round(precio * (1 - porcentaje / 100) * 100) / 100.0;
		return new Producto(id, nombre, nuevoPrecio);
	}
}
