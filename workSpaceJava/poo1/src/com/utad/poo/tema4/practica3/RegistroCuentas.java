package com.utad.poo.tema4.practica3;
import java.util.List;
import java.util.ArrayList;

public class RegistroCuentas {

	private List<CuentaPersonal> cuentas;
	
	public RegistroCuentas() {
		this.cuentas= new ArrayList<CuentaPersonal>();
	}

	public Boolean insertarCuenta(CuentaPersonal cuenta) {
		
		return this.cuentas.add(cuenta);
	}

	public Boolean borrarCuenta(CuentaPersonal cuenta) {
		Boolean resultadoBorrar = false;
		for(CuentaPersonal cuentaBuscada : this.cuentas) {
			if(cuentaBuscada.equals(cuenta)) {
				this.cuentas.remove(cuenta);
			}
		}
		return resultadoBorrar;
	}
	
	public CuentaPersonal obtenerCuenta(Integer numeroCuenta) {
	    for (CuentaPersonal cuenta : this.cuentas) {
	        if (cuenta.getNumeroCuenta().equals(numeroCuenta)) {
	            return cuenta;
	        }
	    }
	    return null;
	}

}
