package com.cristian.inmuebles;

// Clase concreta para locales comerciales
public class LocalComercial extends Local {
    private String centroComercial; // Centro comercial donde está ubicado

    // Constructor de LocalComercial
    public LocalComercial(int id, int area, String direccion, String ubicacion, String centroComercial) {
        super(id, area, direccion, ubicacion); // Llama al constructor de Local
        this.centroComercial = centroComercial;
    }

    // Calcula valor de compra
    @Override
    public void calcularValorCompra() {
        this.valorCompra = area * 400;
    }

    // Muestra información del local comercial
    @Override
    public String toString() {
        return super.toString() + ", Local Comercial, Centro Comercial: " + centroComercial + ", Ubicación: " + ubicacion;
    }
}
