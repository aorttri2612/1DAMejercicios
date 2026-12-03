package constructores.ejercicio3;

public class Student {

	private int enrollmentNumber;
	private String name;
	private double grade1;
	private double grade2;

	public Student(int enrollmentNumber, String name) {
		this.enrollmentNumber = enrollmentNumber;
		this.name = name;
	}

	// Registra las dos notas del alumno
	public void setGrades(double grade1, double grade2) {
		this.grade1 = grade1;
		this.grade2 = grade2;
	}

	// Devuelve la nota media
	public double getAverage() {
		return (grade1 + grade2) / 2;
	}

	@Override
	public String toString() {
		return String.format("Student [enrollmentNumber=%d, name=%s, grade1=%.2f, grade2=%.2f, average=%.2f]",
				enrollmentNumber, name, grade1, grade2, getAverage());
	}
}
