/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clasepadel;

import java.util.ArrayList;

/**
 *
 * @author USER_ASUS
 */
public class Main {

    public static void main(String[] args) {
        ArrayList<PartidoPadel> listaPartidos = new ArrayList<>();

        listaPartidos.add(new PartidoPadel("P01", "Juan / Pedro", "Carlos / Luis", "6-4;6-2"));
        listaPartidos.add(new PartidoPadel("P02", "Ale Galán / Lebrón", "Tapia / Coello", "7-6;5-7;6-4"));
        listaPartidos.add(new PartidoPadel("P03", "María / Ana", "Sofía / Lucía", "6-1;6-0"));

        System.out.println("=== 1. GUARDANDO DATOS EN AMBOS FORMATOS ===");

        GestorPadelTexto gTexto = new GestorPadelTexto("partidos.txt");
        GestorPadelBinario gBinario = new GestorPadelBinario("partidos.dat");

        gTexto.guardarPartidosTexto(listaPartidos);
        gBinario.escribirPartidos(listaPartidos);

        System.out.println("\n=== 2. LEYENDO DESDE ARCHIVO TEXTO PLANO (.txt) ===");

        gTexto.establecerLista();
        ArrayList<PartidoPadel> listaDesdeTexto = gTexto.obtenerLista();

        for (int i = 0; i < listaDesdeTexto.size(); i++) {
            PartidoPadel p = listaDesdeTexto.get(i);
            System.out.println("[TXT] ID: " + p.getIdPersonas()
                    + " | Recuperado: " + p.getNombrePersona1()
                    + " y " + p.getNombrePersona2());
        }

        System.out.println("\n=== 3. LEYENDO DESDE ARCHIVO BINARIO (.dat) ===");

        gBinario.establecerLista();
        ArrayList<PartidoPadel> listaDesdeBinario = gBinario.obtenerLista();

        for (int i = 0; i < listaDesdeBinario.size(); i++) {
            PartidoPadel p = listaDesdeBinario.get(i);
            System.out.println("[DAT] ID: " + p.getIdPersonas()
                    + " | Recuperado: " + p.getNombrePersona1()
                    + " y " + p.getNombrePersona2());
        }
    }
}
