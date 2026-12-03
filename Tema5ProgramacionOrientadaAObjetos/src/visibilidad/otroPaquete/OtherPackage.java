package visibilidad.otroPaquete;

import visibilidad.Visibility;

public class OtherPackage {

	private Visibility visibility;

	public OtherPackage(Visibility visibility) {
		this.visibility = visibility;
	}

	// 3. Clase en otro paquete: solo se ve public
	public void testOtherPackage() {
		// visibility.privateMethod(); // ERROR: private access
		// visibility.packageMethod(); // ERROR: packageMethod() is not public in Visibility; cannot be accessed from outside package
		visibility.publicMethod();
	}
}
