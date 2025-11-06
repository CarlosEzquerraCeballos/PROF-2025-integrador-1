package es.upm.grise.prof.curso2025.integrador1;

public class SaldoNegativoException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public SaldoNegativoException() {
		super("La cuenta no puede estar en descubierto");
	}

}
