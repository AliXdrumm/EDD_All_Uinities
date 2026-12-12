/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lista_doblemente_enlazada_alsuper;

/**
 *
 * @author HP
 */
public class ClienteDoble {
 String nombre;
    int numArticulos;
    int precio;
    ClienteDoble siguiente; // Apunta al que está atrás
    ClienteDoble anterior;  // Apunta al que está adelante

    public ClienteDoble(String nombre, int numArticulos, int precio) {
        this.nombre = nombre;
        this.numArticulos = numArticulos;
        this.siguiente = null;
        this.anterior = null;
        this.precio = precio;
    }   
}
