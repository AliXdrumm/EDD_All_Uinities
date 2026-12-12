/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenda_telefonica_arboles_binarios;

/**
 *
 * @author HP
 */
public class NodoArbol {
NodoArbol nodoizquierdo;
    Contacto datos;
    NodoArbol nododerecho;

    public NodoArbol(Contacto datosNodo) {
        datos = datosNodo;
        nodoizquierdo = nododerecho = null;
    }

    public synchronized void insertar(Contacto valorInsertar) {
        // Compara alfabéticamente por el nombre del contacto
        if (valorInsertar.getNombre().compareToIgnoreCase(datos.getNombre()) < 0) {
            if (nodoizquierdo == null) {
                nodoizquierdo = new NodoArbol(valorInsertar);
            } else {
                nodoizquierdo.insertar(valorInsertar);
            }
        } else if (valorInsertar.getNombre().compareToIgnoreCase(datos.getNombre()) > 0) {
            if (nododerecho == null) {
                nododerecho = new NodoArbol(valorInsertar);
            } else {
                nododerecho.insertar(valorInsertar);
            }
        }
    }
}