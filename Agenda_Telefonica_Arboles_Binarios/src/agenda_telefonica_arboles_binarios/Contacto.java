/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenda_telefonica_arboles_binarios;

/**
 *
 * @author HP
 */
public class Contacto {
    public String nombre;
    public String apPaterno;
    public String apMaterno;
    public String numero;

        public Contacto() {
        this.nombre = " ";
        this.apPaterno = " ";
        this.apMaterno = " ";
        this.numero = " ";
    }
    public Contacto(String nombre, String apPaterno, String apMaterno, String numero) {
        this.nombre = nombre;
        this.apPaterno = apPaterno;
        this.apMaterno = apMaterno;
        this.numero = numero;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApPaterno() {
        return apPaterno;
    }

    public void setApPaterno(String apPaterno) {
        this.apPaterno = apPaterno;
    }

    public String getApMaterno() {
        return apMaterno;
    }

    public void setApMaterno(String apMaterno) {
        this.apMaterno = apMaterno;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "|Nombre = " + nombre + " |apPaterno = " + apPaterno + " |apMaterno = " + apMaterno + " |Numero = " + numero;
    }    
}
