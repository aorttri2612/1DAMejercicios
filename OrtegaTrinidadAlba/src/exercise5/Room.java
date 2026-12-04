package exercise5;

public class Room {
	private static int count = 0; // para contar los numbers se q esta mal ponerlo en statico pero sino no me da tiempo ha hacer los demas

	private int number;
	private byte capacity;
	private double nightlyRate;

	public Room(int number, byte capacity, double nightlyRate) {
		setNumber(number);
		setCapacity(capacity);
		setNightlyRate(nightlyRate);
	}

	public Room() {
		this(1, (byte) 1, 15.55);
	}

	private void validateNumber(int number) {
		if (number < 1 || number > 300) {
			throw new IllegalArgumentException("El número de la habitación debe estar entre 1 y 300");
		}
	}

	private void validateCapacity(byte capacity) {
		if (capacity < 1 || capacity > 6) {
			throw new IllegalArgumentException("La capacidad debe estar entre 1 y 6 personas");
		}
	}

	private void validateRate(double nightlyRate) {
		if (nightlyRate <= 0) {
			throw new IllegalArgumentException("El precio por noche debe ser mayor que 0");
		}
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		validateNumber(number);
		this.number = number;
	}

	public byte getCapacity() {
		return capacity;
	}

	public void setCapacity(byte capacity) {
		validateCapacity(capacity);
		this.capacity = capacity;
	}

	public double getNightlyRate() {
		return nightlyRate;
	}

	public void setNightlyRate(double nightlyRate) {
		validateRate(nightlyRate);
		this.nightlyRate = nightlyRate;
	}


	public void reduceCapacity(byte seats) {
		if (seats < 0) {
			throw new IllegalArgumentException("No se puede reducir una cantidad de plazas negativa");
		}
		if (seats > capacity) {
			throw new IllegalArgumentException("No se pueden reducir más plazas de las que hay");
		}
		capacity -= seats;
	}

	public String creationOrderMessage() {
		count++;
		return String.format("Soy la habitación creada %d", count);
	}

	@Override
	public String toString() {
		String personas = (capacity == 1) ? "persona" : "personas";
		return String.format("Habitación: %d con capacidad de %d %s y con precio por noche de %.2f",
				number, capacity, personas, nightlyRate);
	}
}