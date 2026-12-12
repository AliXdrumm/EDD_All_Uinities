/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenda_telefonica_listas_doblemente_enlazada;

/**
 *
 * @author HP
 */
public class Contacto {
    public String telefono;
    public String nombre;
    public String apPaterno;
    public String apMaterno;

        public Contacto() {
        this.telefono = " ";
        this.nombre = " ";
        this.apPaterno = " ";
        this.apMaterno = " ";
    }
    
    public Contacto(String telefono, String nombre, String apPaterno, String apMaterno) {
        this.telefono = telefono;
        this.nombre = nombre;
        this.apPaterno = apPaterno;
        this.apMaterno = apMaterno;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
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
    
    @Override
    public String toString() {
     return "| Telefono: " + telefono + " | Nombre: " + nombre + " | Apellido Paterno: " + apPaterno + " | Apellido Materno: " + apMaterno;
     }
    
    
}
