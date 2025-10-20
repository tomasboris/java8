package com.banco;

public class Main {
    public static void main(String[] args) {
        System.out.println("Clase cuenta bancaria");

        Cuenta cuenta1 = new Cuenta("Tomas",100000);
        Cuenta cuenta2 = new Cuenta("Maria",8);
        System.out.println("El nombre de la cuenta es: " + cuenta1.obtenerNombre());
        System.out.println("El saldo de la cuenta es: " + cuenta1.getSaldo());
        System.out.println("El nombre de la cuenta es: " + cuenta2.obtenerNombre());
        System.out.println("El saldo de la cuenta es: " + cuenta2.getSaldo());
        System.out.println("Haga un deposito a Tomas");
        cuenta1.depositar(40000);
        System.out.println("Nuevo monto de Tomas es : "+ cuenta1.getSaldo());
        System.out.println("Vamos a retirar dinero a Tomas");
        cuenta1.retirar(20000);
        System.out.println("El nuevo saldo de Tomas es : "+ cuenta1.getSaldo());

    }
}