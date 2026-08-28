package ec.edu.uce.lsparedes;

public class LibroDigital extends RecursoBiblioteca {

	private int pesoArchivoMB;

	public LibroDigital(int codigo, String titulo, String autor, boolean disponible, int numeroPrestamos,
			int pesoArchivoMB) {
		super(codigo, titulo, autor, disponible, numeroPrestamos);
		this.pesoArchivoMB = pesoArchivoMB;

	}

	public LibroDigital() {

	}

	@Override
	public void prestar() {
		numeroPrestamos += 1;
		int carga = Utilidades.generarAleatorio(95, 100);
		System.out.println("DESCARGANDO..." + carga+"%");
		System.out.println("DESCARGADO");

	}
	
	@Override
	public void mostrarInformacion() {
		super.mostrarInformacion();
		System.out.println("Peso del archivo: " + this.pesoArchivoMB);
		System.out.println();
	}

	public int getPesoArchivoMB() {
		return pesoArchivoMB;
	}

	public void setPesoArchivoMB(int pesoArchivoMB) {
		this.pesoArchivoMB = pesoArchivoMB;
	}

}
