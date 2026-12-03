package practiceArrays;

public class Libro {

	String Titulo;
	int cant;

	public Libro(String titulo, int cant) {
		super();
		Titulo = titulo;
		this.cant = cant;
	}

	@Override
	public String toString() {
		return "Libro [Titulo=" + Titulo + ", cant=" + cant + "]";
	}

}
