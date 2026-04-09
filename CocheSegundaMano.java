
public class CocheSegundaMano extends Coche implements Vendible {

	private String antiguoDuenho;
	
	// Llamada al constructor de la superclase para inicializar atributos comunes

	public CocheSegundaMano(String matricula, String color, String modelo, double precio, int kilometros,
			String antiguoDuenho) {
		super(matricula, color, modelo, precio, kilometros);
		this.antiguoDuenho = antiguoDuenho;
	}

	public String getAntiguoDuenho() {
		return antiguoDuenho;
	}

	public void setAntiguoDuenho(String antiguoDuenho) {
		this.antiguoDuenho = antiguoDuenho;
	}

	@Override
	public void vender() {

		System.out.println("Coche de segunda mano vendido");

	}

	// Sobrescritura del método para aportar la implementación específica de esta subclase
	
	@Override
	public String toString() {
		return super.toString() + ". Antiguo Dueño: " + antiguoDuenho;
	}
}
