/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examen_unidad_5;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Examen_Unidad_5 {

    /**
     * @param args the command line arguments
     */
    public static Scanner input = new Scanner (System.in);
    public static void main(String[] args) {
        // TODO code application logic here
        FilaSupermercado caja = new FilaSupermercado();
        int valor;
        do{
            System.out.println("-------------FILA DE ALSUPER-------------");
            System.out.println("1.Agregar cliente a la fila");
            System.out.println("2.Atender al cliente");
            System.out.println("3.Ver la fila");
            System.out.println("4.Salir");
            System.out.println("------------------------------------------------");
        valor = input.nextInt();
        
        switch (valor){
            case 1:
                input.nextLine();
                System.out.println("Nombre del cliente:");
                String nombre = input.nextLine();
                caja.llegarCliente(nombre);
                break;
            case 2:
                input.nextLine();
                caja.atenderCliente();
                break;
            case 3:
             input.nextLine();
             caja.mostrarFila();
                break;
        
        }
        }while(valor != 4);
    }
 }