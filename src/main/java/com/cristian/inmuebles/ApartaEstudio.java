package com.cristian.inmuebles;

// Clase concreta que representa un apartaestudio
public class ApartaEstudio extends Departamento {

    // Constructor de ApartaEstudio (siempre 1 habitación)
    public ApartaEstudio(int id, int area, String direccion, int numBanos, double valorAdministracion) {
        super(id, area, direccion, 1, numBanos, valorAdministracion);
    }

    // Calcula valor de compra
    @Override
    public void calcularValorCompra() {
        this.valorCompra = area * 200;
    }

    // Muestra información del apartaestudio
    @Override
    public String toString() {
        return super.toString() + ", Apartaestudio, Valor Administración: " + valorAdministracion;
    }
}