package com.cristian.inmuebles;

import com.cristian.inmuebles.*; // Importa todas las clases del paquete modelo

// Clase principal para probar los inmuebles
public class Main {
    public static void main(String[] args) {

        // Creamos un objeto CasaRural
        CasaRural cr = new CasaRural(1, 120, "Ruta 5, Km 20", 3, 2, 2, 80, 1500);
        cr.calcularValorCompra(); // Calcula su valor

        // Creamos un objeto CasaUrbana en conjunto cerrado
        CasaUrbana cu = new CasaUrbana(2, 150, "Av. Central 123", 4, 3, 2, true, 100, true);
        cu.calcularValorCompra(); // Calcula su valor

        // Creamos un ApartaEstudio
        ApartaEstudio ae = new ApartaEstudio(3, 45, "Calle 10 #5-20", 1, 50);
        ae.calcularValorCompra();

        // Creamos un Departamento Familiar
        DepartamentoFamiliar df = new DepartamentoFamiliar(4, 90, "Calle 20 #10-50", 3, 2, 80);
        df.calcularValorCompra();

        // Creamos un Local Comercial
        LocalComercial lc = new LocalComercial(5, 60, "Centro Comercial Plaza", "a la calle", "Plaza Central");
        lc.calcularValorCompra();

        // Creamos una Oficina
        Oficina of = new Oficina(6, 100, "Edificio Gobierno", "interno", true);
        of.calcularValorCompra();

        // Mostramos todos los inmuebles en consola
        System.out.println(cr);
        System.out.println(cu);
        System.out.println(ae);
        System.out.println(df);
        System.out.println(lc);
        System.out.println(of);
    }
}