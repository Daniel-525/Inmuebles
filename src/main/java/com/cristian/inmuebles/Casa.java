package com.cristian.inmuebles;

// Clase abstracta que representa casas
public abstract class Casa extends Vivienda {
    protected int numPisos; // Cantidad de pisos de la casa

    // Constructor de la casa
    public Casa(int id, int area, String direccion, int numHabitaciones, int numBanos, int numPisos) {
        super(id, area, direccion, numHabitaciones, numBanos); // Llama al constructor de Vivienda
        this.numPisos = numPisos;
    }
}