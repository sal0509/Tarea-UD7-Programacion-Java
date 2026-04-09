
public class CocheNuevo extends Coche implements Vendible {

	private int garantia;

	// Llamada al constructor de la superclase para inicializar atributos comunes
	
	public CocheNuevo(String matricula, String color, String modelo, double precio, int kilometros, int garantia) {
		super(matricula, color, modelo, precio, kilometros);
		this.garantia = garantia;

	}

	public int getGarantia() {
		return garantia;
	}

	public void setGarantia(int garantia) {
		this.garantia = garantia;
	}

	@Override
	public void vender() {

		System.out.println("Coche nuevo vendido");

	}

	// Sobrescritura del método para aportar la implementación específica de esta subclase
	
	@Override
	public String toString() {
		return super.toString() + ", Garantía: " + garantia + " meses";
	}
}
