/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lista_simple_enlazada_alsuper;

/**
 *
 * @author HP
 */
public class Cliente {
    String nombre;
    int precio;
    int numArticulos;
    Cliente siguiente;
    

    public Cliente(String nombre, int numArticulos, int precio) {
        this.nombre = nombre;
        this.numArticulos = numArticulos;
        this.siguiente = null;
        this.precio = precio;
    }
}

