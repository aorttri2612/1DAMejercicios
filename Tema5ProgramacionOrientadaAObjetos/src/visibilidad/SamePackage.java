package visibilidad;

public class SamePackage {

	private Visibility visibility;

	public SamePackage(Visibility visibility) {
		this.visibility = visibility;
	}

	// 2. Clase en el mismo paquete: se ven friendly y public
	public void testSamePackage() {
		// visibility.privateMethod(); // ERROR: privateMethod() has private access in Visibility
		visibility.packageMethod();
		visibility.publicMethod();
	}
}
