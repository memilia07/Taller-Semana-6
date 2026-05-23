/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clasepadel;
import java.io.Serializable;


public class PartidoPadel implements Serializable {
    private static final long serialVersionUID = 1L;



   private String idPersonas;
   private String nombrePersona1;
   private String nombrePersona2;
   private String resultados;


    public PartidoPadel(String idPersonas, String nombrePersona1, String nombrePersona2, String resultados) {
        this.idPersonas = idPersonas;
        this.nombrePersona1 = nombrePersona1;
        this.nombrePersona2 = nombrePersona2;
        this.resultados = resultados;
    }

    public String getIdPersonas() {
        return idPersonas;
    }

    public void setIdPersonas(String idPersonas) {
        this.idPersonas = idPersonas;
    }

    public String getNombrePersona1() {
        return nombrePersona1;
    }

    public void setNombrePersona1(String nombrePersona1) {
        this.nombrePersona1 = nombrePersona1;
    }

    public String getNombrePersona2() {
        return nombrePersona2;
    }

    public void setNombrePersona2(String nombrePersona2) {
        this.nombrePersona2 = nombrePersona2;
    }

    public String getResultados() {
        return resultados;
    }

    public void setResultados(String resultados) {
        this.resultados = resultados;
    }
   
   
}
