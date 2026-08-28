package ec.edu.uce.lsparedes;

import java.util.InputMismatchException;
import java.util.Scanner;

import ec.edu.uce.lsparedes.excepciones.MisErroresException;

public class Principal {

	public static void main(String[] args) {

		RecursoBiblioteca[] recursos = new RecursoBiblioteca[Utilidades.MAX_RECURSOS];
		Scanner sc = new Scanner(System.in);
		int totalRegistrado = 0;
		int key = 0;

		do {

			try {
				System.out.println("===BIBLIOTECA===");
				System.out.println();
				System.out.println("1. Registrar Libro");
				System.out.println("2. Registrar Revista");
				System.out.println("3. Registrar Libro digital");
				System.out.println("4. Mostrar recursos registrados");
				System.out.println("5. Prestar recurso");
				System.out.println("6. Devolver recurso");
				System.out.println("7. Buscar recurso por código");
				System.out.println("8. Salir");

				key = sc.nextInt();
				sc.nextLine();

				switch (key) {
				case 1:

					if (totalRegistrado >= recursos.length) {
						throw new MisErroresException("No hay espacio en la biblioteca");
					}
					System.out.println("===REGISTRAR LIBRO===");
					int codigo = Utilidades.generarCodigoUnico();
					System.out.println("Ingrese el titulo del libro");
					String titulo = sc.nextLine();
					Utilidades.validarCadenasVacias(titulo);
					System.out.println("Ingrese el autor del libro");
					String autor = sc.nextLine();
					Utilidades.validarCadenasVacias(autor);
					boolean disponible = true;
					int numeroPrestamos = 0;
					System.out.println("Ingrese el nro de paginas");
					int numeroPaginas = sc.nextInt();
					sc.nextLine();
					if (numeroPaginas <= 0) {
						throw new MisErroresException("El número de páginas debe ser mayor a cero.");
					}
					recursos[totalRegistrado] = new Libro(codigo, titulo, autor, disponible, numeroPrestamos,
							numeroPaginas);
					totalRegistrado++;
					System.out.println("Libro registrado con exito");
					System.out.println("Codigo asignado: " + codigo);
					break;

				case 2:

					if (totalRegistrado >= recursos.length) {
						throw new MisErroresException("No hay espacio en la biblioteca");
					}
					System.out.println("===REGISTRAR REVISTA===");
					int codigoR = Utilidades.generarCodigoUnico();
					System.out.println("Ingrese el titulo del libro");
					String tituloR = sc.nextLine();
					Utilidades.validarCadenasVacias(tituloR);
					System.out.println("Ingrese el autor del libro");
					String autorR = sc.nextLine();
					Utilidades.validarCadenasVacias(autorR);
					boolean disponibleR = true;
					int numeroPrestamosR = 0;
					System.out.println("Ingrese el nro de edicion");
					int numeroEdicionR = sc.nextInt();
					sc.nextLine();
					if (numeroEdicionR <= 0) {
						throw new MisErroresException("El número de edicion debe ser mayor a cero.");
					}
					recursos[totalRegistrado] = new Revista(codigoR, tituloR, autorR, disponibleR, numeroPrestamosR,
							numeroEdicionR);
					totalRegistrado++;
					System.out.println("Libro registrado con exito");
					System.out.println("Codigo asignado: " + codigoR);
					break;

				case 3:
					if (totalRegistrado >= recursos.length) {
						throw new MisErroresException("No hay espacio en la biblioteca");
					}
					System.out.println("===REGISTRAR LIBRO DIGITAL===");

					int codigoD = Utilidades.generarCodigoUnico();
					System.out.println("Ingrese el titulo del libro");
					String tituloD = sc.nextLine();
					Utilidades.validarCadenasVacias(tituloD);
					System.out.println("Ingrese el autor del libro");
					String autorD = sc.nextLine();
					Utilidades.validarCadenasVacias(autorD);
					boolean disponibleD = true;
					int numeroPrestamosD = 0;
					System.out.println("Ingrese el peso del archivo en MB");
					int pesoMB = sc.nextInt();
					sc.nextLine();
					if (pesoMB <= 0) {
						throw new MisErroresException("El peso en MB debe ser mayor a cero.");
					}

					recursos[totalRegistrado] = new LibroDigital(codigoD, tituloD, autorD, disponibleD,
							numeroPrestamosD, pesoMB);
					totalRegistrado++;
					System.out.println("Libro registrado con exito");
					System.out.println("Codigo asignado: " + codigoD);
					break;

				case 4:
					System.out.println("===MOSTRAR INFORMACION===");

					for (int i = 0; i < totalRegistrado; i++) {

						recursos[i].mostrarInformacion();

					}
					break;

				case 5:
					System.out.println("===PRESTAR RECURSO===");
					System.out.println();
					System.out.println("Ingresa el codigo del recurso");
					int code = sc.nextInt();
					boolean flag = false;

					for (int i = 0; i < totalRegistrado; i++) {
						if (recursos[i].getCodigo() == code) {
							flag = true;
							if (recursos[i].isDisponible()) {
								recursos[i].prestar();
							} else {
								System.out.println("El recurso ya se ha prestado");
							}
							break;
						}
					}

					if (!flag) {
						System.out.println("El recurso no se ha encontrado");
					}

					break;

				case 6:
					System.out.println("===DEVOLVER RECURSO===");
					System.out.println();
					System.out.println("Ingresa el codigo del recurso");
					int code1 = sc.nextInt();
					boolean flag1 = false;

					for (int i = 0; i < totalRegistrado; i++) {
						if (recursos[i].getCodigo() == code1) {
							flag1 = true;
							if (!recursos[i].isDisponible()) {
								recursos[i].devolver();
								System.out.println("Se ha devuelto con exito");
							}
							break;
						}
					}

					if (!flag1) {
						System.out.println("El recurso esta en la biblioteca");
					}
					break;

				case 7:
					System.out.println("===BUSCAR RECURSO===");
					System.out.println();
					System.out.println("Ingrese el codigo del recurso a buscar");
					int code2 = sc.nextInt();
					boolean flag2 = false;

					for (int i = 0; i < totalRegistrado; i++) {
						if (recursos[i].getCodigo() == code2) {
							recursos[i].mostrarInformacion();
							flag2 = true;
							break;
						}
					}

					if (!flag2) {
						System.out.println("El recurso no se ha encontrado");
					}

					break;

				case 8:
					System.out.println("==SALIDA DEL SISTEMA==");
					System.out.println("Saliendo...");
					break;

				default:
					throw new MisErroresException("Opcion no valida");

				}

			} catch (MisErroresException e) {
				System.out.println(e.getMessage());

			} catch (InputMismatchException e) {
				System.out.println("Debe ingresar numeros, no letras");
				sc.nextLine();
			} catch (Exception e) {
				System.out.println("Ocurrio un error inesperado");
				sc.nextLine();
			}
		} while (key != 8);
		sc.close();

	}

}
