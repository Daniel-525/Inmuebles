package com.cristian.inmuebles;

// Clase abstracta base para todos los inmuebles
public abstract class Inmueble {
    protected int id; // Identificador único del inmueble
    protected int area; // Área en metros cuadrados
    protected String direccion; // Dirección del inmueble
    protected double valorCompra; // Valor de compra calculado

    // Constructor para inicializar los atributos del inmueble
    public Inmueble(int id, int area, String direccion) {
        this.id = id;
        this.area = area;
        this.direccion = direccion;
    }

    // Método abstracto para calcular el valor de compra según tipo de inmueble
    public abstract void calcularValorCompra();

    // Método toString para mostrar información del inmueble
    @Override
    public String toString() {
        return "ID: " + id + ", Area: " + area + "m², Direccion: " + direccion + ", Valor Compra: $" + valorCompra;
    }
}
