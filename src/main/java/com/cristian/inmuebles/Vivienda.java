package com.cristian.inmuebles;

// Clase abstracta que representa viviendas (casas y departamentos)
public abstract class Vivienda extends Inmueble {
    protected int numHabitaciones; // Número de habitaciones
    protected int numBanos; // Número de baños

    // Constructor de la vivienda
    public Vivienda(int id, int area, String direccion, int numHabitaciones, int numBanos) {
        super(id, area, direccion); // Llama al constructor de Inmueble
        this.numHabitaciones = numHabitaciones;
        this.numBanos = numBanos;
    }
}