package com.cristian.inmuebles;

// Clase concreta para departamento familiar
public class DepartamentoFamiliar extends Departamento {

    // Constructor del departamento familiar
    public DepartamentoFamiliar(int id, int area, String direccion, int numHabitaciones, int numBanos, double valorAdministracion) {
        super(id, area, direccion, numHabitaciones, numBanos, valorAdministracion);
    }

    // Calcula valor de compra
    @Override
    public void calcularValorCompra() {
        this.valorCompra = area * 300;
    }

    // Muestra información completa
    @Override
    public String toString() {
        return super.toString() + ", Departamento Familiar, Valor Administración: " + valorAdministracion;
    }
}
