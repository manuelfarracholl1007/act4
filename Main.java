package actividad4Manu;

import actividad4.Cliente;

public class Main {
	public static void main(String[] args) {
		
		Cliente cliente1 = new Cliente(48796903, "Lisandro", "Cequeira", 1176180732, "licha23@gmail.com", "Carrillo",
				"CABA", 1234, 3241, 'A', "Visa", 16482450, "Base", 80000.0, 15000.0);


		System.err.println("------------------");
		
		cliente1.setNombre("Manuel");
		cliente1.setApellido("Farracholl");
		cliente1.setSaldoEnCuenta(cliente1.getSaldoEnCuenta() + 5000);
		cliente1.setSaldoEnCuenta(cliente1.getSaldoEnCuenta() * 1.10);
		cliente1.setSaldoEnCuenta(cliente1.getSaldoEnCuenta() - cliente1.getDeudaTarjeta());
		
		cliente1.mostrarDatos();


		
		
	}
}
