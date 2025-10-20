package com.banco;

public class Fecha {
    private int mes;
    private int dia;
    private int anio;

    public Fecha (int mes, int dia, int anio){
        if (mes < 1 || mes > 12){
            this.mes = 1;
        }else {
            this.mes = mes;
        }
        if (dia < 1 || dia > 31){
            this.dia = 1;
        }else {
            this.dia = dia;
        }
        if (anio < 0){
            this.anio = 0;
        }else {
            this.anio = anio;
        }
    }
    //metodo mostrar fecha
    public String mostrarFecha(){
        return this.dia + "/" + this.mes + "/" + this.anio;
    }
    // Metodos get y set

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }
    public static void main(String[] args) {
        Fecha fecha1 = new Fecha(2,30,2023);
        System.out.println("Fecha 1: " + fecha1.mostrarFecha());
        Fecha fecha2 = new Fecha(13,32,-2023);
        System.out.println("Fecha 2: " + fecha2.mostrarFecha());
    }
    
}
