/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica13_edd_s;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Practica13_EDD_S {

    /**
     * @param args the command line arguments
     */
     public static Scanner input = new Scanner(System.in); 
    public static Arbol arbol = new Arbol();
    public static void main(String[] args) {
        // TODO code application logic here
               menu(); 
    } 
 
    public static void menu() { 
        int op; 
        do { 
            System.out.println("\nM E N U  ARBOL BINARIO"); 
            System.out.println("1.-INSERTAR UN ELEMENTO EN ARBOL"); 
            System.out.println("2.-RECORRIDO PREORDEN"); 
            System.out.println("3.-RECORRIDO INORDEN"); 
            System.out.println("4.-RECORRIDO POSORDEN"); 
            System.out.println("5.-SALIR"); 
            System.out.println("Opcion--> "); 
            op = input.nextInt(); 
            switch (op) { 
                case 1: 
                    insertarArbolB(); 
                    break; 
                case 2: 
                    arbolPreorden(); 
                    break; 
                case 3: 
                    arbolInorden(); 
                    break; 
                case 4: 
                    arbolPosorden(); 
                    break; 
            } 
        } while (op != 5); 
    } 
 
     private static void insertarArbolB() { 
        int valor; 
        System.out.print("Dame el valor insertar en el arbol binario: "); 
        valor = input.nextInt(); 
        arbol.insertarNodo(valor); 
    } 
 
    private static void arbolPreorden() { 
        System.out.println("\n\nRecorrido preorden"); 
        arbol.recorridoPreorden(); 
    } 
 
    private static void arbolInorden() { 
        System.out.println("\n\nRecorrido inorden"); 
arbol.recorridoInorden(); 
} 
private static void arbolPosorden() { 
System.out.println("\n\nRecorrido posorden"); 
arbol.recorridoPosorden(); 
   }
}
    
