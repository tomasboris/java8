package com.suma;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       // Esto es la suma de dos numero 
       //uso la clase scanner primero 
       Scanner sc = new Scanner(System.in);
       int num1,num12,resultado;
       System.out.println("Introduce el primer numero");
       num1 = sc.nextInt();
       System.out.println("Introduce el segundo numero");
       num12 = sc.nextInt();
       resultado = num1 + num12;
       System.out.println("El resultado de la suma es " + resultado);
    }
}