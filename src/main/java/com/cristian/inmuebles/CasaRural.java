package com.cristian.inmuebles;

// Clase concreta que representa casas rurales
public class CasaRural extends Casa {
    private double distanciaCapital; // Distancia a la capital
    private double altitud; // Altitud sobre el nivel del mar

    // Constructor de CasaRural
    public CasaRural(int id, int area, String direccion, int numHabitaciones, int numBanos,
                     int numPisos, double distanciaCapital, double altitud) {
        super(id, area, direccion, numHabitaciones, numBanos, numPisos); // Llama a constructor de Casa
        this.distanciaCapital = distanciaCapital;
        this.altitud = altitud;
    }

    // Método para calcular el valor de compra
    @Override
    public void calcularValorCompra() {
        this.valorCompra = area * 200; // Valor por metro cuadrado específico de casas rurales
    }

    // Método toString para mostrar información completa
    @Override
    public String toString() {
        return super.toString() + ", Distancia a la capital: " + distanciaCapital + "km, Altitud: " + altitud + "m";
    }
}