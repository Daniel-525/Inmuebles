package com.cristian.inmuebles;

// Clase abstracta para locales (comerciales u oficinas)
public abstract class Local extends Inmueble {
    protected String ubicacion; // Puede ser "interno" o "a la calle"

    // Constructor de Local
    public Local(int id, int area, String direccion, String ubicacion) {
        super(id, area, direccion); // Llama al constructor de Inmueble
        this.ubicacion = ubicacion;
    }
}