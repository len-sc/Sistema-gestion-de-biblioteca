package ec.edu.uce.lsparedes;

public class Revista extends RecursoBiblioteca {

	private int numeroEdicion;

	public Revista(int codigo, String titulo, String autor, boolean disponible, int numeroPrestamos,
			int numeroEdicion) {
		super(codigo, titulo, autor, disponible, numeroPrestamos);
		this.numeroEdicion = numeroEdicion;

	}

	public Revista() {

	}

	@Override
	public void prestar() {
		if (this.disponible) {
			disponible = false;
			numeroPrestamos += 1;
			int duracion = Utilidades.generarAleatorio(3, 7);
			System.out.println("Prestamo realizado con exito, tienes " + duracion + " dias para devolver el recurso");
		}

	}
	
	@Override
	public void mostrarInformacion() {
		super.mostrarInformacion();
		System.out.println("Numero de edicion: " + this.numeroEdicion);
		System.out.println();
	}

	public int getNumeroEdicion() {
		return numeroEdicion;
	}

	public void setNumeroEdicion(int numeroEdicion) {
		this.numeroEdicion = numeroEdicion;
	}

}
