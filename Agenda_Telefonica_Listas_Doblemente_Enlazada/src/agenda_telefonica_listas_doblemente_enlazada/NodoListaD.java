/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenda_telefonica_listas_doblemente_enlazada;

/**
 *
 * @author HP
 */
public class NodoListaD {
public Object info;
public NodoListaD Izq;
public NodoListaD Der;

public NodoListaD(NodoListaD Izq, Object Dato) {
        this.Izq = Izq;
        this.info = Dato;
        this.Der = null;
    }

    public NodoListaD(NodoListaD Izq, Object Dato, NodoListaD Der) {
        this.Izq = Izq;
        this.info = Dato;
        this.Der = Der;
    }
    public NodoListaD(Object Dato) {
        this.info = Dato;
        this.Izq = null;
        this.Der = null;
    }

}
