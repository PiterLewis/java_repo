package com.utad.poo.tema4.practica3;

import practica3.Fecha;

public class CuentaAhorros extends CuentaPersonal{

	private Fecha fechaVencimiento;
	private Double interesMensual;
	
	public CuentaAhorros(Integer numeroCuenta, String nombreCliente,
		Double interesMensual, Fecha fechavencimiento) {
	
		super(numeroCuenta, nombreCliente, CuentaPersonal.DEF_SALDO);
		this.fechaVencimiento = fechavencimiento;
		this.interesMensual = interesMensual;
		
	}
	
	@Override
	public String toString() {
	    return super.toString() + " [Cuenta de ahorros] Fecha de vencimiento: " + fechaVencimiento + ", Porcentaje de interés mensual: " + interesMensual;
	}

	
	
	public void insertarInteres() {
		
		if(new Fecha().getDia().equals(1)) {
			super.saldo += super.saldo*this.interesMensual;
			
		}
	}
	public void retira(Double cantidad, Fecha fecha) {
	    if (fecha.equals(fechaVencimiento)) {
	        super.retira(cantidad);
	    } else {
	        System.out.println("Solo se puede retirar el dinero en la fecha de vencimiento.");
	    }
	}

	
	
	
}