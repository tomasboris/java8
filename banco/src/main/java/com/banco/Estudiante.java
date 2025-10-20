package com.banco;

public class Estudiante {
    private String nombre;
    private double promedio;

    public Estudiante(String nombre, double promedio) {
        this.nombre = nombre;
        if(promedio < 0 || promedio > 100) {
            throw new IllegalArgumentException("El promedio debe estar entre 0 y 100");
        }else{
            this.promedio = promedio;
        }
        
    }
    //metodo obtener calificaciones del estudiante
    public String obtenerCalificacionesEstudiante(){
        String calificacion = "";
        if(promedio >= 90){
            calificacion = "A";
        } else if (promedio >= 80) {
            calificacion = "B";
        } else if (promedio >= 70) {
            calificacion = "C";
        } else if (promedio >= 60) {
            calificacion = "D";
        } else {
            calificacion = "F";
        }
        return calificacion;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }
    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante("Juan", 95);
        System.out.println("Nombre: " + estudiante.getNombre());
        System.out.println("Promedio: " + estudiante.getPromedio());
        System.out.println("Calificación: " + estudiante.obtenerCalificacionesEstudiante());
    }

}
