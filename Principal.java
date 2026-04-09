
public class Principal {

	public static void main(String[] args) {

		CocheNuevo cn = new CocheNuevo("2563GFR", "Rojo", "Ferrari", 200000, 0, 36);
		CocheSegundaMano csm = new CocheSegundaMano("5263DSP", "Gris", "Seat Ibiza", 5000, 120000, "Juan Pérez");
		CocheKm0 ck = new CocheKm0("7439JRP", "Azul", "Renault Clio", 15000, 10);

		cn.vender();
		csm.vender();
		ck.alquilar();

		System.out.println("------------------------------------------");

		System.out.println(cn);
		System.out.println(csm);
		System.out.println(ck);

		System.out.println("------------------------------------------");

		System.out.println("Número total de coches en stock: " + Coche.getNumCochesStock());
	}

}
