/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lista_doblemente_enlazada_alsuper;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Lista_Doblemente_Enlazada_Alsuper {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner (System.in);
        FilaSupermercadoDoble caja = new FilaSupermercadoDoble();
        int valor;
        do{
            System.out.println("-------------FILA DE ALSUPER-------------");
            System.out.println("1.Agregar a la fila");
            System.out.println("2.Atender a cliente");
            System.out.println("3.Ver la fila");
            System.out.println("4.Salir");
        valor = input.nextInt();
        
        switch (valor){
            case 1:
                input.nextLine();
                System.out.println("Nombre del cliente:");
                String nombre = input.nextLine();
                System.out.println("Cantidad de productos:");
                int productos = input.nextInt();
                System.out.println("Precio por los productos:");
                int precio = input.nextInt();
                caja.llegarCliente(nombre, productos, precio);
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
