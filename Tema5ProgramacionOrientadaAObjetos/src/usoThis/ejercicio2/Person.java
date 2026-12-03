package usoThis.ejercicio2;

public class Person {

	private String name;
	private int age;
	private float height;
	private String work;
	private double salary;


	// Constructor por defecto: reutiliza el constructor con parámetros usando this(...)
	public Person() {
		this("unnamed", 0, 0.0f, "unemployment");
	}

	// Constructor con parámetros
	public Person(String name, int age, float height, String work) {
		this.name = name;
		this.age = age;
		this.height = height;
		this.work = work;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public float getHeight() {
		return height;
	}

	public void setHeight(float height) {
		this.height = height;
	}

	public String getWork() {
		return work;
	}

	public void setWork(String work) {
		this.work = work;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	// Suma al sueldo de esta persona el sueldo de la persona recibida
	public void addSalary(Person other) {
		this.salary += other.getSalary();
	}

	// Dobla el sueldo reutilizando addSalary y this
	public void doubleSalary() {
		addSalary(this);
	}

	@Override
	public String toString() {
		return String.format("Person [name=%s, age=%d, height=%.2f, work=%s, salary=%.2f]", name, age, height, work, salary);
	}
}
