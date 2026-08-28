package ec.edu.uce.lsparedes;

import ec.edu.uce.lsparedes.excepciones.MisErroresException;

public class Utilidades {

	public static final int MAX_RECURSOS = 100;

	private static int contadorCodigo = 1000;

	private Utilidades() {

	}

	public static int generarCodigoUnico() {
		return contadorCodigo++;

	}

	public static void validarCadenasVacias(String texto) throws MisErroresException {
		if (texto == null || texto.trim().isEmpty()) {
			throw new MisErroresException("La cadena esta vacia");
		}
	}

	public static int generarAleatorio(int min, int max) {

		int numAleatorio = (int) (Math.random() * (max - min + 1) + min);
		return numAleatorio;

	}

}
