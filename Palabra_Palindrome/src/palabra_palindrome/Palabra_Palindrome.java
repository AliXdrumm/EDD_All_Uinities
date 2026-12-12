/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package palabra_palindrome;

import java.util.Scanner;

//Practica de la palabra palindrome//

/**
 *
 * @author HP
 */
public class Palabra_Palindrome {

 public static PilaLinea pila1; 
   public static Scanner input = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        // TODO code application logic here
           // se crea el objeto pila1 de la clase Pilalineal 
        pila1 = new PilaLinea(); 
        menu(); 
    }
    
       // procedimiento para presentar menu de operaciones
    
    
    /*TAREA:
    Como es la transformacion infija a una transformacion postfija
    Hacer un programa que me diga que si una palabra es palindrome o no*/
    
    
    public static void menu() throws Exception { 
        int op; 
        do { 
            System.out.println("M E N U  PILAS"); 
            System.out.println("1.-INSERTAR UNA PALABRA/LETRA EN LA PILA"); 
            System.out.println("2.-SACAR UN ELEMENTO DE LA PILA"); 
            System.out.println("3.-MOSTRAR PILA"); 
            System.out.println("4.-OBSERVAR SI ES PALÍNDROME");
            System.out.println("5.-SALIR"); 
            System.out.println("-----------------------------------------------------------"); 
            op = input.nextInt(); 
            switch (op) { 
                case 1: 
                    insertar(); 
                    break; 
                case 2: 
                    retirar(); 
                    break; 
                case 3: 
                    mostrarPila(); 
                    break; 
                case 4:
                    palabraPalindrome();
                    break;
            } 
        } while (op != 5); 
    } 
 
    public static void insertar() throws Exception { 
        String v; 
        System.out.print("Dame la letra/palabra insertar en la pila: "); 
        input.nextLine();
        v = input.nextLine(); 
        pila1.insertar(v); 
    } 
 
    public static void retirar() throws Exception { 
        String v; 
        v = pila1.quitar(); 
        System.out.println("elemento retirado de la pila==> " + v); 
    } 
 
    public static void mostrarPila() { 
        System.out.println("MOSTRANDO LA PILA"); 
        pila1.mostrar(); 
    } 
    public static void palabraPalindrome() throws Exception{
        /*En esta parte unicamente solo necesito identificar si es una palabra, osea si escribió 
        "oso" en el apartado "insertar()", me diga si es palindrome*/
if (pila1.pilaVacia()) {
            System.out.println("--> La pila está vacía. Inserta una palabra primero (Opción 1).");
            return;
        }

        // Sacamos la frase/palabra que fue insertada al final en la pila
        String palabra = pila1.quitar();
        System.out.println("Evaluando elemento recuperado de la pila: \"" + palabra + "\"");

        // Convertimos a minúsculas y eliminamos TODOS los espacios internos y externos
        String limpia = palabra.toLowerCase().replaceAll("\\s+", "");
        String invertida = "";

        // Leemos desde el último carácter hacia el primero
        for (int i = limpia.length() - 1; i >= 0; i--) {
            invertida += limpia.charAt(i);
        }

        if (limpia.equals(invertida)) {
            System.out.println("-> La frase \"" + palabra + "\" ES palíndromo.");
        } else {
            System.out.println("-> La frase \"" + palabra + "\" NO es palíndromo.");
        }
    }
    public static void FormarPalabraPalindrome() throws Exception{
    /*En este apartado, si el usuario introduce Las letras "O, S, O" en el apartado "insertar()"
     me tiene que decir al sacarlas y juntarlas ver si forma una palabra palindrome*/
if (pila1.pilaVacia()) {
            System.out.println("--> La pila está vacía. Inserta una palabra primero (Opción 1).");
            return;
        }

        // Sacamos la frase/palabra que fue insertada al final en la pila
        String palabra = pila1.quitar();
        System.out.println("Evaluando elemento recuperado de la pila: \"" + palabra + "\"");

        // Convertimos a minúsculas y eliminamos TODOS los espacios internos y externos
        String limpia = palabra.toLowerCase().replaceAll("\\s+", "");
        String invertida = "";

        // Leemos desde el último carácter hacia el primero
        for (int i = limpia.length() - 1; i >= 0; i--) {
            invertida += limpia.charAt(i);
        }

        if (limpia.equals(invertida)) {
            System.out.println("-> La frase \"" + palabra + "\" ES palíndromo.");
        } else {
            System.out.println("-> La frase \"" + palabra + "\" NO es palíndromo.");
        }
    }
}

