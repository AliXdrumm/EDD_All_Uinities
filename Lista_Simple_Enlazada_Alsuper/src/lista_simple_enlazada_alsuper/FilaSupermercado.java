/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lista_simple_enlazada_alsuper;

/**
 *
 * @author HP
 */
public class FilaSupermercado {
     private Cliente frente;
    private Cliente fin;    

    public FilaSupermercado() {
        this.frente = null;
        this.fin = null;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    // Encolar: Agregar un cliente al final de la fila (Llegada a caja)
    public void llegarCliente(String nombre, int numArticulos, int precio) {
        Cliente nuevoCliente = new Cliente(nombre, numArticulos, precio);
        
        if (estaVacia()) {
            frente = nuevoCliente;
            fin = nuevoCliente;
        } else {
            fin.siguiente = nuevoCliente; 
            fin = nuevoCliente;           
        }
        System.out.println(nombre + " se ha formado en la fila.");
    }

    // Desencolar: Atender al cliente que está al frente
    public void atenderCliente() {
        if (estaVacia()) {
            System.out.println("No hay clientes en la fila del Alsuper.");
            return;
        }
        
        System.out.println("Atendiendo a: " + frente.nombre + " (" + frente.numArticulos + " artículos) y " + frente.precio + " Cantidad del monto");
        frente = frente.siguiente; // El frente avanza al siguiente cliente
        
        if (frente == null) { 
            fin = null;
        }
    }

    public void mostrarFila() {
        if (estaVacia()) {
            System.out.println("La fila está vacía.");
            return;
        }
        
        Cliente actual = frente;
        System.out.print("Fila actual en caja [FRENTE] <- ");
        while (actual != null) {
            System.out.print("[" + actual.nombre + "] <- ");
            actual = actual.siguiente;
        }
        System.out.println("[FIN]");
    }
}
