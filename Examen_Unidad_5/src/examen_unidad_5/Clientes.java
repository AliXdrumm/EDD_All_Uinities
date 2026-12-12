/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen_unidad_5;

/**
 *
 * @author HP
 */
public class Clientes {
     String nombre;

    Clientes siguiente;
    Clientes anterior;

    public Clientes(String nombre) {
        this.nombre = nombre;
        this.siguiente = null;
        this.anterior = null;
    } 
}