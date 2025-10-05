package com.utad.poo.tema4.practica3;
import practica3.Fecha;

public class PruebaCuentas {
    public static void main(String[] args) {
        CuentaPersonal cuentaDePaco = new CuentaPersonal(1, "Paco", 10.0);
        CuentaPersonal cuentaDeJose = new CuentaAhorros(2, "Jose", 2.0, new Fecha(31, 12, 2022));
        CuentaPersonal cuentaDePilar = new CuentaCheque(3, "Pilar", 30.0, 0.05, 3.0);
        RegistroCuentas registroDeCuentas = new RegistroCuentas();

        registroDeCuentas.insertarCuenta(cuentaDePaco);
        registroDeCuentas.insertarCuenta(cuentaDeJose);
        registroDeCuentas.insertarCuenta(cuentaDePilar);

        CuentaPersonal cuentaDeBusqueda;

        // Operaciones con la cuenta de Jose
        cuentaDeBusqueda = registroDeCuentas.obtenerCuenta(2);
        System.out.println("Cuenta de " + cuentaDeBusqueda.getNombreCliente() + " antes de operar \n" + cuentaDeBusqueda);
        cuentaDeBusqueda.deposita(20.0);
        cuentaDeBusqueda.retira(30.0);
        System.out.println("Cuenta de " + cuentaDeBusqueda.getNombreCliente() + " después de operar \n" + cuentaDeBusqueda);

        // Operaciones con la cuenta de Pilar
        cuentaDeBusqueda = registroDeCuentas.obtenerCuenta(3);
        System.out.println("Cuenta de " + cuentaDeBusqueda.getNombreCliente() + " antes de operar \n" + cuentaDeBusqueda);
        cuentaDeBusqueda.deposita(20.0);
        cuentaDeBusqueda.retira(60.0);
        System.out.println("Cuenta de " + cuentaDeBusqueda.getNombreCliente() + " después de operar \n" + cuentaDeBusqueda);
    }
}
