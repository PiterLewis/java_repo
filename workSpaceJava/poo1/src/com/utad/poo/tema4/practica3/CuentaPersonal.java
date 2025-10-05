package com.utad.poo.tema4.practica3;

public class CuentaPersonal {
	
	public static Double DEF_SALDO=0.0;
	protected Integer numeroCuenta;
	protected String nombreCliente;
	protected Double saldo;
	
	public CuentaPersonal(Integer numeroCuenta,String nombreCliente) {
		this(numeroCuenta, nombreCliente, DEF_SALDO);
	}
	public CuentaPersonal(Integer numeroCuenta,String nombreCliente,Double saldo){
		this.nombreCliente=nombreCliente;
		this.numeroCuenta=numeroCuenta;
		this.saldo=saldo;
	}
	public Integer getNumeroCuenta() {
		return numeroCuenta;
	}
	public void setNumeroCuenta(Integer numeroCuenta) {
		this.numeroCuenta = numeroCuenta;
	}
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	public Double getSaldo() {
		return saldo;
	}
	public void setSaldo(Double saldo) {
		this.saldo = saldo;
	}
	@Override
	public String toString() {
		return "CuentaPersonal [numeroCuenta=" + this.nombreCliente  + ", nombreCliente=" + this.nombreCliente + ", saldo=" + this.saldo+ "]";
	}
	
	public void deposita(Double cantidad) {
		this.saldo += cantidad;
	}
	public void retira(Double cantidad) {
		if(this.saldo<cantidad) {
			System.out.println("La cantidad que quiere retirar es mayor a la cantidad que tiene");
		}else {
			this.saldo -= cantidad;
		}	
	}
	public void consultarAhorros() {
		System.out.println(this.toString());
	}
	
	@Override
	public boolean equals(Object otroObjeto) {
		boolean resultado = false;
		if(otroObjeto instanceof CuentaPersonal) {
			CuentaPersonal otraCuenta = (CuentaPersonal) otroObjeto;
			resultado = this.numeroCuenta.equals(otraCuenta.numeroCuenta);
		}
		return resultado;
	}
	
	
	
}