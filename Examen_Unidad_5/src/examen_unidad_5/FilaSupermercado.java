/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen_unidad_5;

/**
 *
 * @author HP
 */
public class FilaSupermercado {
     private Clientes frente;
    private Clientes fin;

    public FilaSupermercado() {
        this.frente = null;
        this.fin = null;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public void llegarCliente(String nombre) {
   Clientes nuevoCliente = new Clientes(nombre);
        
        if (estaVacia()) {
            frente = nuevoCliente;
            fin = nuevoCliente;
        } else {
            fin.siguiente = nuevoCliente; 
            nuevoCliente.anterior = fin;  
            fin = nuevoCliente; 
        }
        System.out.println(nombre + " se ha formado en la fila.");
    }

    public void atenderCliente() {
        if (estaVacia()) {
            System.out.println("No hay clientes en la fila.");
            return;
        }
        
        System.out.println("Atendiendo en caja a: " + frente.nombre);
        
        frente = frente.siguiente;
        
        if (frente == null) {
            fin = null; 
        } else {
            frente.anterior = null; 
        }
    }

    public void mostrarFila() {
        if (estaVacia()) {
            System.out.println("La fila está vacía.");
            return;
        }
        
        Clientes actual = frente;
        System.out.println("Inicio de la fila:");
        while (actual != null) {
            System.out.println("[" + actual.nombre + "]");
            actual = actual.siguiente;
        }
        System.out.println("Fin de la fila");
    }
}