package com.banco;

public class Factura {
    private String numeroPieza;
    private String descripcionPieza;
    private int cantidad;
    private double precio;

    public Factura (String numeroPieza,String descripcionPieza, int cantidad, double precio){
        this.numeroPieza = numeroPieza;
        this.descripcionPieza = descripcionPieza;
        this.cantidad = cantidad;
        this.precio = precio;
    }
    // Metodo obtener el monto de la factura
    public double obtenerMontoFactura(){
    double total = 0;
    total = this.cantidad * this.precio;
    if (total <= 0){
        return total = 0;
        }else {
            return total ;
        }
    }

    // Metodos get y setters
    public String getNumeroPieza() {
        return numeroPieza;
    }

    public void setNumeroPieza(String numeroPieza) {
        this.numeroPieza = numeroPieza;
    }

    public String getDescripcionPieza() {
        return descripcionPieza;
    }

    public void setDescripcionPieza(String descripcionPieza) {
        this.descripcionPieza = descripcionPieza;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    
}
    
    

