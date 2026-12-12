/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package palabra_palindrome;

/**
 *
 * @author HP
 */
public class PilaLinea {
    
private static final int TAMPILA = 49; // tamaño de la pila 
    private int cima; // apunta elemento cima de la pila 
    private String [] listaPila; //arreglo para almacenar datos de la pila enteros 
 
// constructor de la clase pilalineal 
    public PilaLinea() { 
        cima = -1; // condición de pila vacía 
        listaPila = new String[TAMPILA]; 
    }
    // procedimiento para insertar elemento 
    public void insertar(String letra) throws Exception { 
        if (pilaLlena()) { 
            throw new Exception("Desbordamiento pila"); 
        } 
//incrementar puntero cima y copia elemento 
        cima++; 
        listaPila[cima] = letra; 
    }
        // funcion para verificar si la pila esta llena 
    public boolean pilaLlena() { 
        return cima == TAMPILA - 1; 
    } 
    
    // funcion para retirar un elemento de la pila     
 public String quitar() throws Exception { 
        String aux; 
        if (pilaVacia()) { 
            throw new Exception("Pila vacía, no se puede extraer."); 
        } 
// guarda elemento de la cima 
        aux = listaPila[cima]; 
// decrementar cima y devolver elemento 
        cima--; 
        return aux; 
    } 
    // funsion para verificar si la pila esta vacia 
    public boolean pilaVacia() { 
        return cima == -1; 
    } 
     
    //procedimiento que muestra el contenido de la pila 
    public void mostrar() { 
        for (int i = cima; i >= 0; i--) { 
            System.out.println("Elemento en la pila [" + i + "]: " +listaPila[i]); 
        } 
    } 
}

