/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lista_doblemente_enlazada_alsuper;

/**
 *
 * @author HP
 */
public class FilaSupermercadoDoble {
    private ClienteDoble frente; // Primer cliente en la fila
    private ClienteDoble fin;    // Último cliente en la fila

    public FilaSupermercadoDoble() {
        this.frente = null;
        this.fin = null;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    // 1. LLEGA UN CLIENTE (Se añade al final)
    public void llegarCliente(String nombre, int numArticulos, int precio) {
   ClienteDoble nuevoCliente = new ClienteDoble(nombre, numArticulos, precio);
        
        if (estaVacia()) {
            frente = nuevoCliente;
            fin = nuevoCliente;
        } else {
            // Enlaces clave para la lista doble:
            fin.siguiente = nuevoCliente; // El antiguo fin apunta al nuevo hacia adelante
            nuevoCliente.anterior = fin;  // El nuevo cliente apunta al antiguo fin hacia atrás
            fin = nuevoCliente;           // El nuevo cliente ahora es el fin oficial
        }
        System.out.println(nombre + " se ha formado en la fila.");
    }

    // 2. SE ATIENDE A UN CLIENTE (Se quita del frente)
    public void atenderCliente() {
        if (estaVacia()) {
            System.out.println("No hay clientes en la fila.");
            return;
        }
        
        System.out.println("Atendiendo en caja a: " + frente.nombre + " Cantidad de productos: " + frente.numArticulos + " Precio por todo: " + frente.precio);
        
        frente = frente.siguiente; // El frente avanza al siguiente
        
        if (frente == null) {
            fin = null; // Si la fila se quedó vacía, el fin también se limpia
        } else {
            frente.anterior = null; // Cortamos el puente con el cliente que ya se fue
        }
    }

    // 3. MOSTRAR FILA (Del frente al fin)
    public void mostrarFila() {
        if (estaVacia()) {
            System.out.println("La fila está vacía.");
            return;
        }
        
        ClienteDoble actual = frente;
        System.out.print("[FRENTE] <-> ");
        while (actual != null) {
            System.out.print("[" + actual.nombre + "] <-> ");
            actual = actual.siguiente;
        }
        System.out.println("[FIN]");
    }

    // (Opcional por si el profe pide recorrerla al revés usando 'anterior')
    public void mostrarFilaAlreves() {
        if (estaVacia()) return;
        
        ClienteDoble actual = fin;
        System.out.print("[FIN (desde atrás)] <-> ");
        while (actual != null) {
            System.out.print("[" + actual.nombre + "] <-> ");
            actual = actual.anterior; // Viajamos usando el apuntador anterior
        }
        System.out.println("[FRENTE]");
    }
}
