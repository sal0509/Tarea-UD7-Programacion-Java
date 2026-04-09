
public class CocheKm0 extends Coche implements Alquilable {

	// Llamada al constructor de la superclase para inicializar atributos comunes
	
	public CocheKm0(String matricula, String color, String modelo, double precio, int kilometros) {
		super(matricula, color, modelo, precio, kilometros);

	}

	@Override
	public void alquilar() {

		System.out.println("Coche KM 0 alquilado");

	}

	// Sobrescritura del método para aportar la implementación específica de esta subclase
	
	@Override
	public String toString() {
		return "Coche Km0 -> " + super.toString();
	}
}
