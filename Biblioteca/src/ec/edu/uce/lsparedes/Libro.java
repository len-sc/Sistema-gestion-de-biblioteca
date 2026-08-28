package ec.edu.uce.lsparedes;

public class Libro extends RecursoBiblioteca {

	private int numeroPaginas;
	
	public Libro(int codigo, String titulo, String autor, boolean disponible, int numeroPrestamos,
			int numeroDePaginas) {
		super(codigo, titulo, autor, disponible, numeroPrestamos);
		this.numeroPaginas = numeroDePaginas;

	}

	public Libro() {

	}

	@Override
	public void prestar() {
		if (this.disponible) {
			disponible = false;
			numeroPrestamos += 1;
			int duracion = Utilidades.generarAleatorio(7, 15);
			System.out.println("Prestamo realizado con exito, tienes " + duracion + " dias para devolver el recurso");
		}

	}
	
	@Override
	public void mostrarInformacion() {
		super.mostrarInformacion();
		System.out.println("Numero de paginas: " + this.numeroPaginas);
		System.out.println();
	}

	
	public int getNumeroPaginas() {
		return numeroPaginas;
	}

	
	public void setNumeroPaginas(int numeroPaginas) {
		this.numeroPaginas = numeroPaginas;
	}
	
	
}
