package com.cristian.inmuebles;

// Clase concreta que representa casas urbanas
public class CasaUrbana extends Casa {
    private boolean conjuntoCerrado; // Indica si la casa está en un conjunto cerrado
    private double valorAdministracion; // Valor de administración si es conjunto cerrado
    private boolean tieneAreasVerdes; // Indica si tiene áreas comunes como piscina o canchas

    // Constructor de CasaUrbana
    public CasaUrbana(int id, int area, String direccion, int numHabitaciones, int numBanos,
                      int numPisos, boolean conjuntoCerrado, double valorAdministracion, boolean tieneAreasVerdes) {
        super(id, area, direccion, numHabitaciones, numBanos, numPisos); // Llama al constructor de Casa
        this.conjuntoCerrado = conjuntoCerrado;
        this.valorAdministracion = valorAdministracion;
        this.tieneAreasVerdes = tieneAreasVerdes;
    }

    // Calcula valor de compra según tipo de casa urbana
    @Override
    public void calcularValorCompra() {
        if (conjuntoCerrado) {
            this.valorCompra = area * 350; // Valor por m² en conjunto cerrado
        } else {
            this.valorCompra = area * 400; // Valor por m² si es independiente
        }
    }

    // Muestra información completa de la casa urbana
    @Override
    public String toString() {
        String tipo = conjuntoCerrado ? "Conjunto cerrado" : "Independiente";
        return super.toString() + ", Tipo: " + tipo + ", Valor Administración: " + valorAdministracion +
                ", Tiene Áreas Verdes: " + tieneAreasVerdes;
    }
}
