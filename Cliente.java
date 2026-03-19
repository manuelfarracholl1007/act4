package actividad4Manu;

public class Cliente {
	
	//Identidad
		int numeroDNI;
		String nombre;
		String apellido;
		
		//Contacto
		int telefono;
		String email;
		String direccion;
		String localidad;
		int codigoPostal;
		
		//Seguridad
		int claveSeguridad;
		
		//Categoria
		char claseCliente;
		
		//Tarjeta
		String tipoTarjeta;
		int numeroTarjeta;
		
		
		//Billetera
		String tipoBilletera;
		
		//Cuenta
		double saldoEnCuenta;
		double deudaTarjeta;
		

		public Cliente(int numeroDNI, String nombre, String apellido, int telefono, String email, String direccion,
				String localidad, int codigoPostal, int claveSeguridad, char claseCliente, String tipoTarjeta,
				int numeroTarjeta, String tipoBilletera, double saldoEnCuenta, double deudaTarjeta) {
			
			this.numeroDNI = numeroDNI;
			this.nombre = nombre;
			this.apellido = apellido;
			this.telefono = telefono;
			this.email = email;
			this.direccion = direccion;
			this.localidad = localidad;
			this.codigoPostal = codigoPostal;
			this.claveSeguridad = claveSeguridad;
			this.claseCliente = claseCliente;
			this.tipoTarjeta = tipoTarjeta;
			this.numeroTarjeta = numeroTarjeta;
			this.tipoBilletera = tipoBilletera;
			this.saldoEnCuenta = saldoEnCuenta;
			this.deudaTarjeta = deudaTarjeta;
		}
		
		public int getNumeroDNI() {
			return numeroDNI;
		}
		public void setNumeroDNI(int numeroDNI) {
			this.numeroDNI = numeroDNI;
		}
		public String getNombre() {
			return nombre;
		}
		public void setNombre(String nombre) {
			this.nombre = nombre;
		}
		public String getApellido() {
			return apellido;
		}
		public void setApellido(String apellido) {
			this.apellido = apellido;
		}
		public int getTelefono() {
			return telefono;
		}
		public void setTelefono(int telefono) {
			this.telefono = telefono;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getDireccion() {
			return direccion;
		}
		public void setDireccion(String direccion) {
			this.direccion = direccion;
		}
		public String getLocalidad() {
			return localidad;
		}
		public void setLocalidad(String localidad) {
			this.localidad = localidad;
		}
		public int getCodigoPostal() {
			return codigoPostal;
		}
		public void setCodigoPostal(int codigoPostal) {
			this.codigoPostal = codigoPostal;
		}
		public int getClaveSeguridad() {
			return claveSeguridad;
		}
		public void setClaveSeguridad(int claveSeguridad) {
			this.claveSeguridad = claveSeguridad;
		}
		public char getClaseCliente() {
			return claseCliente;
		}
		public void setClaseCliente(char claseCliente) {
			this.claseCliente = claseCliente;
		}
		public String getTipoTarjeta() {
			return tipoTarjeta;
		}
		public void setTipoTarjeta(String tipoTarjeta) {
			this.tipoTarjeta = tipoTarjeta;
		}
		public int getNumeroTarjeta() {
			return numeroTarjeta;
		}
		public void setNumeroTarjeta(int numeroTarjeta) {
			this.numeroTarjeta = numeroTarjeta;
		}
		public String getTipoBilletera() {
			return tipoBilletera;
		}
		public void setTipoBilletera(String tipoBilletera) {
			this.tipoBilletera = tipoBilletera;
		}
		public double getSaldoEnCuenta() {
			return saldoEnCuenta;
		}
		public void setSaldoEnCuenta(double saldoEnCuenta) {
			this.saldoEnCuenta = saldoEnCuenta;
		}
		public double getDeudaTarjeta() {
			return deudaTarjeta;
		}
		public void setDeudaTarjeta(double deudaTarjeta) {
			this.deudaTarjeta = deudaTarjeta;
		}
		
		public String obtenerDatos() {
			return "Cliente [\nnumeroDNI=" + numeroDNI + " \nnombre=" + nombre + " \napellido=" + apellido + " \ntelefono="
					+ telefono + " \nemail=" + email + " \ndireccion=" + direccion + " \nlocalidad=" + localidad
					+ "\ncodigoPostal=" + codigoPostal + " \nclaveSeguridad=" + claveSeguridad + " \nclaseCliente="
					+ claseCliente + " \ntipoTarjeta=" + tipoTarjeta + " \nnumeroTarjeta=" + numeroTarjeta
					+ " \ntipoBilletera=" + tipoBilletera + " \nsaldoEnCuenta=" + saldoEnCuenta + " \ndeudaTarjeta="
					+ deudaTarjeta + "\n]";
		}
		
		public void mostrarDatos() {
			
			System.out.println(obtenerDatos());
			
		}
}
