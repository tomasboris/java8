package com.banco;

public class Empleado {
    private String nombre;
    private String apellidoPaterno;
    private double salarioMensual;

    public Empleado (String nombre, String apellidoPaterno, double salarioMensual){
        this.nombre = nombre;
        this.apellidoPaterno = apellidoPaterno;
        if (salarioMensual < 0){
            this.salarioMensual = 0;
        }else {
            this.salarioMensual = salarioMensual;
        }
    }

    //ahora los metodos get y set
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    public void setSalarioMensual(double salarioMensual) {
        this.salarioMensual = salarioMensual;
    }
    public static void main(String[] args) {
        Empleado empleado1 = new Empleado("Tomas","Castro",12000);
        Empleado empleado2 = new Empleado("Ana","Gomez",9000);
        System.out.println("Salario anuela de: " + empleado1.getNombre() + " : " + (empleado1.getSalarioMensual()*12));
        System.out.println("Salario anuela de: " + empleado2.getNombre() + " : " + (empleado2.getSalarioMensual()*12));
        System.out.println("Aumento del 10% de salario");
        empleado1.setSalarioMensual(empleado1.getSalarioMensual()*1.1);
        empleado2.setSalarioMensual(empleado2.getSalarioMensual()*1.1);
        System.out.println("Nuevo salario anuela de: " + empleado1.getNombre() + " : " + (empleado1.getSalarioMensual()*12));
        System.out.println("Nuevo salario anuela de: " + empleado2.getNombre() + " : " + (empleado2.getSalarioMensual()*12));

    }
    
}
