package com.utad.poo.tema4.practica3;

import practica3.Fecha;

public class CuentaCheque extends CuentaPersonal{
	private Boolean numerosRojos;
	private Double comisionUsoChequera;
	private Double comisionSaldoInsuficiente;
	public static final Double COMISION_CHEQUERA_DEF = 0.5;
	public static final Double COMISION_SALDO_INS_DEF = 0.005;
	
	public CuentaCheque(Integer numeroCuenta, String nombreCliente) {
		this(numeroCuenta, nombreCliente, CuentaCheque.COMISION_CHEQUERA_DEF, 
				CuentaCheque.COMISION_SALDO_INS_DEF, CuentaPersonal.DEF_SALDO);
		
	}
	public CuentaCheque(Integer numeroCuenta, String nombreCliente,
						Double comisionSaldoInsuficiente, Double comisionUsoChequera, Double saldo){
		super(numeroCuenta, nombreCliente);
		this.comisionSaldoInsuficiente= comisionSaldoInsuficiente;
		this.comisionUsoChequera= comisionUsoChequera;
		/*
		if(super.saldo>0) {
			this.numerosRojos = true;
		}else {
			this.numerosRojos = false;
			}
		
		 */
		this.numerosRojos = super.saldo < 0;
		}
		
		public void comisionChequera() {
			
			if(new Fecha().getDia().equals(1)) {
				super.saldo -= super.saldo*this.comisionUsoChequera;
			}
		}
		
		@Override
		public void retira(Double cantidad) {
			//si el saldo es menor que la cantidad
			if(super.saldo < cantidad) {
				super.saldo -= super.saldo * this.comisionSaldoInsuficiente;
			}else {
				super.saldo-= cantidad;
			}
			
		}
		
		public void deposita(Double cantidad) {
			super.saldo+= cantidad;
			if(super.saldo > 0) {
				this.numerosRojos = false;
			}
		}
		@Override
		public String toString() {
		    return super.toString() + " [Cuenta Cheque] Comisión de uso de la chequera: " + comisionUsoChequera +
		           ", Comisión de saldo insuficiente: " + comisionSaldoInsuficiente + ", cuenta en rojo: " + numerosRojos;
		}

		
		public Boolean getNumerosRojos() {
			return numerosRojos;
		}
		public Double getComisionUsoChequera() {
			return comisionUsoChequera;
		}
		public Double getComisionSaldoInsuficiente() {
			return comisionSaldoInsuficiente;
		}
		
		public void setComisionUsoChequera(Double comisionUsoChequera) {
			this.comisionUsoChequera = comisionUsoChequera;
		}
		public void setComisionSaldoInsuficiente(Double comisionSaldoInsuficiente) {
			this.comisionSaldoInsuficiente = comisionSaldoInsuficiente;
		}
		
		
		
		
}
