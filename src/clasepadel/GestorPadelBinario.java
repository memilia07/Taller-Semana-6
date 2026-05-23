/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clasepadel;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;


public class GestorPadelBinario {

    private String nombreArchivo;
    private String rutaArchivo;
    private ArrayList<PartidoPadel> listaPartidos;

    public GestorPadelBinario(String n) {
        nombreArchivo = n;
        rutaArchivo = String.format("data/%s", obtenerNombreArchivo());
    }

    public String obtenerNombreArchivo() {
        return nombreArchivo;
    }

    
    public void escribirPartidos(ArrayList<PartidoPadel> lista) {
        File file = new File(rutaArchivo);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(lista);
            System.out.println("Partidos guardados con éxito en formato BINARIO (.dat)");
        } catch (IOException e) {
            System.err.println("Error al escribir el archivo binario: " + e);
        }
    }

    public void establecerLista() {
        listaPartidos = new ArrayList<>();
        File file = new File(rutaArchivo);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            listaPartidos = (ArrayList<PartidoPadel>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al leer el archivo binario: " + e);
        }
    }

    public ArrayList<PartidoPadel> obtenerLista() {
        return listaPartidos;
    }
}
