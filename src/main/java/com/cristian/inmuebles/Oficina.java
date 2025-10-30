package com.cristian.inmuebles;

// Clase concreta para oficinas
public class Oficina extends Local {
    private boolean esGobierno; // Indica si la oficina pertenece al gobierno

    // Constructor de Oficina
    public Oficina(int id, int area, String direccion, String ubicacion, boolean esGobierno) {
        super(id, area, direccion, ubicacion); // Llama al constructor de Local
        this.esGobierno = esGobierno;
    }

    // Calcula valor de compra
    @Override
    public void calcularValorCompra() {
        this.valorCompra = area * 450;
    }

    // Muestra información completa de la oficina
    @Override
    public String toString() {
        return super.toString() + ", Oficina, Es Gobierno: " + esGobierno + ", Ubicación: " + ubicacion;
    }
}