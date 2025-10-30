package com.cristian.inmuebles;

// Clase abstracta para departamentos
public abstract class Departamento extends Vivienda {
    protected double valorAdministracion; // Valor de administración mensual

    // Constructor del departamento
    public Departamento(int id, int area, String direccion, int numHabitaciones, int numBanos, double valorAdministracion) {
        super(id, area, direccion, numHabitaciones, numBanos); // Llama a constructor de Vivienda
        this.valorAdministracion = valorAdministracion;
    }
}
