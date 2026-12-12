/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package agenda_telefonica_listas_doblemente_enlazada;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Agenda_Telefonica_Listas_Doblemente_Enlazada {

    /**
     * @param args the command line arguments
     */
    public static Scanner input = new Scanner (System.in);
    public static void main(String[] args) {
        // TODO code application logic here
        ListaD lista = new ListaD();
        int opcion;
        do{
System.out.println("----------------AGENDA TELEFONICA------------------");
System.out.println("1.-Crear contacto nuevo");
System.out.println("2.-Ver contactos");
System.out.println("3.-Borrar contacto");
System.out.println("4.-Buscar contacto por nombre");
System.out.println("5.-Buscar contacto por numero");
System.out.println("6.-Ordenar por apellido Paterno");
System.out.println("7.-Ordenar por apellido Materno");
System.out.println("8.-Ordenar por numero de teléfono");
System.out.println("9.-Ordenar por nombre");
System.out.println("10.-Modificar contacto");
System.out.println("11.-Salir");
System.out.println("---------------------------------------------");
        opcion = input.nextInt(); 
        
        switch (opcion){
            case 1:
          input.nextLine();
        System.out.println("Introduzca el numero del contacto:");
        String num = input.nextLine();
        System.out.println("Introduzca el Nombre del contacto:");
        String nom = input.nextLine();
        System.out.println("Introduzca el Apellido paterno del contacto:");
        String apPat = input.nextLine();
        System.out.println("Introduzca el Apellido materno del contacto:");
        String apMat = input.nextLine();
        Contacto nuevoContacto = new Contacto(num, nom, apPat, apMat);
                    lista.insertarAlFrente(nuevoContacto);
                break;
                
            case 2:
        lista.despliegaLista();
                break;
                
            case 3:
                 input.nextLine();
                 System.out.println("-------------------LISTA DE CONTACTOS------------------");
                 lista.despliegaLista();
                System.out.println("Escribe el nombre del contacto que quieras borrar:");
                String borrar = input.nextLine();
                lista.eliminarPorNombre(borrar);
                break;
                
            case 4:
                input.nextLine();
System.out.print("Escribe el nombre del contacto que deseas buscar: ");
    String nombreBuscado = input.nextLine();
    boolean encontrado = lista.mostrarporNombre(nombreBuscado);
    if (!encontrado) {
        System.out.println("-------------------Contacto no existente---------------------------");
    }
                break;
            case 5:
                input.nextLine();
            System.out.print("Escribe el número de teléfono que deseas buscar: ");
                    String numBuscado = input.nextLine();
                    boolean encNum = lista.buscarPorNumero(numBuscado);
                    if (!encNum) {
                        System.out.println("-------------------Número no existente---------------------------");
                    }
                break;
            case 6:
             lista.ordenarPorApellidoPaterno();
                break;
            case 7:
            lista.ordenarPorApellidoMaterno();
                break;
            case 8:
            lista.ordenarPorTelefono();
                break;
            case 9:
            lista.ordenarPorNombre();
                break;
            case 10:
             lista.despliegaLista();
                    System.out.print("Introduce el número de orden del contacto a modificar: ");
                    int posMod = input.nextInt() - 1;
                    input.nextLine(); // Limpiar buffer
                    
                    Contacto contactoMod = lista.obtenerContactoEn(posMod);
                    if (contactoMod != null) {
                        System.out.println("-----------------¿Qué desea modificar?----------------");
                        System.out.println("1.- Número");
                        System.out.println("2.- Nombre");
                        System.out.println("3.- Apellido paterno");
                        System.out.println("4.- Apellido materno");
                        System.out.print("Seleccione una opción: ");
                        int selec = input.nextInt();
                        input.nextLine();
                        
                        switch (selec) {
                            case 1:
                                System.out.print("Introduce el nuevo número: ");
                                contactoMod.setTelefono(input.nextLine());
                                break;
                            case 2:
                                System.out.print("Introduce el nuevo nombre: ");
                                contactoMod.setNombre(input.nextLine());
                                break;
                            case 3:
                                System.out.print("Introduce el nuevo apellido paterno: ");
                                contactoMod.setApPaterno(input.nextLine());
                                break;
                            case 4:
                                System.out.print("Introduce el nuevo apellido materno: ");
                                contactoMod.setApMaterno(input.nextLine());
                                break;
                            default:
                                System.out.println("Opción inválida.");
                        }
                        System.out.println("--------------MODIFICACIÓN EXITOSA--------------");
                    } else {
                        System.out.println("-------------------Contacto no encontrado---------------------------");
                    }
                break;
        }
        }while(opcion != 11);
    }
}
