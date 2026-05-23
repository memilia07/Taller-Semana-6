/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clasepadel;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.Scanner;

public class GestorPadelTexto {

    private String nombreArchivo;
    private String rutaArchivo;
    private PartidoPadel registro;
    private Formatter salidaArchivo;
    private ArrayList<PartidoPadel> listaPartidos;

    public GestorPadelTexto(String n) {
        nombreArchivo = n;
        rutaArchivo = String.format("data/%s", obtenerNombreArchivo());
        listaPartidos = new ArrayList<>();
    }

    public void establecerNombreArchivo(String n) {
        nombreArchivo = n;
    }

    public String obtenerNombreArchivo() {
        return nombreArchivo;
    }

    public void establecerRegistro(PartidoPadel n) {
        registro = n;
    }

    public PartidoPadel obtenerRegistro() {
        return registro;
    }

    
    public void establecerLista() {
        listaPartidos = new ArrayList<>();
        File file = new File(rutaArchivo);

        try {
            Scanner archivo = new Scanner(file);

            while (archivo.hasNextLine()) {
                String linea = archivo.nextLine();

                
                Scanner separador = new Scanner(linea);
                separador.useDelimiter(";");

                String id = separador.next();
                String p1 = separador.next();
                String p2 = separador.next();
                String resultado = separador.next();

                PartidoPadel partido = new PartidoPadel(id, p1, p2, resultado);
                listaPartidos.add(partido);

                separador.close();
            }
            archivo.close();

        } catch (FileNotFoundException e) {
            System.err.println("Error al abrir el archivo para lectura: " + e.getMessage());
        }
    }

    public ArrayList<PartidoPadel> obtenerLista() {
        return listaPartidos;
    }

    public void guardarPartidosTexto(ArrayList<PartidoPadel> lista) {
        File file = new File(rutaArchivo);

        try {
            salidaArchivo = new Formatter(file);
            if (lista != null) {
                for (int i = 0; i < lista.size(); i++) {
                    establecerRegistro(lista.get(i));
                    establecerSalida();
                }
            }
            System.out.println("Partidos guardados con éxito en formato TEXTO (.txt)");
        } catch (FileNotFoundException e) {
            System.err.println("Error al crear el archivo de texto: " + e);
        } finally {
            cerrarArchivo();
        }
    }

    public void establecerSalida() {
        try {
            PartidoPadel p = obtenerRegistro();
            String cadenaRegistro = String.format("%s;%s;%s;%s",
                    p.getIdPersonas(),
                    p.getNombrePersona1(),
                    p.getNombrePersona2(),
                    p.getResultados());
            salidaArchivo.format("%s\n", cadenaRegistro);
        } catch (Exception e) {
            System.err.println("Error al escribir el partido: " + e);
        }
    }

    public void cerrarArchivo() {
        if (salidaArchivo != null) {
            salidaArchivo.close();
        }
    }
}
