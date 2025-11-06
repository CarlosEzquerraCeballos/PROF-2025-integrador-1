package es.upm.grise.prof.curso2025.integrador1;

import java.util.ArrayList;
import java.util.List;

public class CuentaBancaria {
	
	String numeroCuenta;
	double saldoInicial;
	boolean admiteDescubierto;
	List<Operacion> operaciones;
	
	//
	// CUERPO DEL EXAMEN
	//
	
	public CuentaBancaria(String numeroCuenta, double saldoInicial) {
		this.numeroCuenta = numeroCuenta;
		this.saldoInicial = saldoInicial;
		this.admiteDescubierto = false;
		this.operaciones = new ArrayList<Operacion>();
		
	}
		
	public void addOperacion(Operacion operacion) throws OperacionNulaException, 
	OperacionDuplicadaException{
		// Si la operacion es nula, salta excepcion
		if (operacion == null) {
			throw new OperacionNulaException();
		}
		
		// Si ya existe una operacion con el mismo id, salta excepcion
		for (Operacion op: this.operaciones) {
			if (op.getId() == operacion.getId()) {
				throw new OperacionDuplicadaException();
			}
		}
		
		// Se anhade la operacion a la lista
		this.operaciones.add(operacion);
		
	}
	
	public double getSaldoActual() throws SaldoNegativoException{
		double saldo = this.saldoInicial;
		
		for (Operacion op: this.operaciones) {
			saldo += op.getImporte();
		}
		
		//si el saldo es negativo y el cliente no puede estar en descubierto, salta excepcion
		if (!this.admiteDescubierto && saldo < 0) {
			throw new SaldoNegativoException();
		}
		
		return saldo;
	}

}
