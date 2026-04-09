/**
 * Clase abstracta que representa la base de cualquier vehículo del concesionario.
 * Gestiona los atributos comunes y el conteo global de stock.
 */
public abstract class Coche {

	private String matricula;
	private String color;
	private String modelo;
	private double precio;
	private int kilometros;

	// Atributo estático para que sea compartido por todas las instancias (conteo global)
	
	public static int numCochesStock = 0;

	// // Incrementamos el stock aquí para evitar repetición de código en las clases hijas

	public Coche(String matricula, String color, String modelo, double precio, int kilometros) {
		this.matricula = matricula;
		this.color = color;
		this.modelo = modelo;
		this.precio = precio;
		this.kilometros = kilometros;

		// Incrementamos el contador cada vez que se crea un coche.

		numCochesStock++;

	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public int getKilometros() {
		return kilometros;
	}

	public void setKilometros(int kilometros) {
		this.kilometros = kilometros;
	}

	// Solo getter para consultas, no setter para evitar que alguien desde fuera lo
	// pueda cambiar.
	public static int getNumCochesStock() {
		return numCochesStock;
	}

	@Override
	public String toString() {
		return "Coche [matricula=" + matricula + ", color=" + color + ", modelo=" + modelo + ", precio=" + precio
				+ ", kilometros=" + kilometros + "]";
	}

}
