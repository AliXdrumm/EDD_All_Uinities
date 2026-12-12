/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package palabra_al_reves;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Palabra_Al_Reves {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner (System.in);

        System.out.println("Introduce la palabra que quieras voltear:");
        String texto = input.nextLine();
        
        // --- 1. Invertir el orden de las palabras ---
        String[] palabras = texto.split(" ");
        PilaArreglo pilaPalabras = new PilaArreglo(palabras.length);
        
        // Metemos cada palabra a la pila
        for (String p : palabras) {
            pilaPalabras.push(p);
        }
        
        // Sacamos las palabras (saldrán en orden inverso)
        StringBuilder resultadoPalabras = new StringBuilder();
        while (!pilaPalabras.estaVacia()) {
            resultadoPalabras.append(pilaPalabras.pop()).append(" ");
        }
        System.out.println("Palabras invertidas: " + resultadoPalabras.toString().trim());
        // Resultado: Alan llamo me Hola

        // --- 2. Invertir todos los caracteres de la cadena ---
        PilaArreglo pilaChars = new PilaArreglo(texto.length());
        for (int i = 0; i < texto.length(); i++) {
            pilaChars.push(String.valueOf(texto.charAt(i)));
        }
        
        StringBuilder resultadoChars = new StringBuilder();
        while (!pilaChars.estaVacia()) {
            resultadoChars.append(pilaChars.pop());
        }
        System.out.println("Caracteres invertidos: " + resultadoChars.toString());
        // Resultado: nalA omall em aloH
    }
    }
    
    class PilaArreglo {
    private String[] arreglo;
    private int top; 
    private int capacidad;

    // Constructor para inicializar la pila
    public PilaArreglo(int capacidad) {
        this.capacidad = capacidad;
        this.arreglo = new String[capacidad];
        this.top = -1; 
    }

    public boolean estaVacia() {
        return top == -1;
    }

    public boolean estaLlena() {
        return top == capacidad - 1;
    }

    public void push(String elemento) {
        if (estaLlena()) {
            System.out.println("Desbordamiento de pila (Overflow)");
            return;
        }
        arreglo[++top] = elemento; 
    }

    public String pop() {
        if (estaVacia()) {
            System.out.println("Subdesbordamiento de pila (Underflow)");
            return null;
        }
        return arreglo[top--]; 
    }

    }  

