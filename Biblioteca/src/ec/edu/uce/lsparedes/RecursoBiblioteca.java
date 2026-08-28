
package ec.edu.uce.lsparedes;

public abstract class RecursoBiblioteca {

	private int codigo;
	private String titulo;
	private String autor;
	protected boolean disponible;
	protected int numeroPrestamos;

	public RecursoBiblioteca(int codigo, String titulo, String autor, boolean disponible, int numeroPrestamos) {
		super();
		this.codigo = codigo;
		this.titulo = titulo;
		this.autor = autor;
		this.disponible = disponible;
		this.numeroPrestamos = numeroPrestamos;
	}

	public RecursoBiblioteca() {

	}

	public abstract void prestar();

	public void devolver() {
		this.disponible = true;
	}

	public void mostrarInformacion() {
		System.out.println("INFORMACION DEL RECURSO ");
		System.out.println("Tipo de recurso: " + this.getClass().getSimpleName());
		System.out.println("Codigo del recurso: " + this.codigo + "\n" + "Titulo del recurso: " + this.titulo + "\n"
				+ "Autor del recurso: " + this.autor + "\n" 
				+ "Nro de prestamos: " + this.numeroPrestamos);
		if (this.disponible == true) {
			System.out.println("Estado del recurso: Disponible");
		}else {
			System.out.println("Estado del recurso: Prestado");
		}
			
		
		

	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public boolean isDisponible() {
		return disponible;
	}

	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}

	public int getNumeroPrestamos() {
		return numeroPrestamos;
	}

	public void setNumeroPrestamos(int numeroPrestamos) {
		this.numeroPrestamos = numeroPrestamos;
	}

}
