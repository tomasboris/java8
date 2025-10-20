package com.banco;

public class Cuenta {
    private String nombre;
    private double saldo;

    public Cuenta(String nombre, double saldo){
        this.nombre = nombre;
        if (saldo > 0){
            this.saldo = saldo;
        }

    }
    //con esto cambio el nombre
    public void establecerNombre(String nombre){
        this.nombre = nombre;
    }
    public String obtenerNombre(){
        return nombre;
    }
    public void setSaldo(double saldo){
        this.saldo = saldo;
    }
    public double getSaldo(){
        return saldo;
        
    }
    //metodo para depositar dinero 
    public void depositar(double montoDeposito){
        if(montoDeposito >0){
            this.saldo = this.saldo + montoDeposito;
        }
    }
    //metodo para retirar dinero
    public void retirar(double montoRetiro){
        if(montoRetiro > 0 && montoRetiro <= this.saldo){
            this.saldo = this.saldo - montoRetiro;
        }
    }
   
    
}
