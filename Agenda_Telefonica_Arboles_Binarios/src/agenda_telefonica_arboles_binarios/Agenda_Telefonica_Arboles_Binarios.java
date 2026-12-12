/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package agenda_telefonica_arboles_binarios;

import java.util.Scanner;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
/**
 *
 * @author HP
 */
public class Agenda_Telefonica_Arboles_Binarios {

    /**
     * @param args the command line arguments
     */
    public static Scanner input = new Scanner (System.in);
    public static Arbol arbol = new Arbol();
    public static Contacto contacto = new Contacto();
    private static final String ARCHIVO_CONTACTOS = "contactos.txt";
    public static void main(String[] args) {
        // TODO code application logic here
     arbol.cargarDesdeArchivo(ARCHIVO_CONTACTOS);
        Menu();
    }
public static void Menu(){
    int opcion;
    do{
    System.out.println("\n----------------AGENDA TELEFONICA------------------");
    System.out.println("1.-Crear contacto nuevo");
    System.out.println("2.-Ver contactos");
    System.out.println("3.-Borrar contacto");
    System.out.println("4.-Buscar contacto");
    System.out.println("5.-Ordenar");
    System.out.println("6.-Modificar contacto");
    System.out.println("7.-Salir");
    System.out.println("---------------------------------------------------");
    opcion = input.nextInt();
    input.nextLine();

    switch (opcion){
        case 1:
            crearContacto();
            arbol.guardarEnArchivo(ARCHIVO_CONTACTOS);
            break;
            
        case 2:
            int v;
            System.out.println("¿En qué recorrido quieres ver la agenda?");
            System.out.println("1.- Preorden\n2.- Inorden\n3.- Postorden");
            v = input.nextInt();
            input.nextLine(); // Limpiar búfer
            
            if(v == 1){
                arbol.recorridoPreorden();
                System.out.println();
            } else if(v == 2){
                arbol.recorridoInorden();
                System.out.println();
            } else if(v == 3){ // Corregido: ya no está anidado en elif
                arbol.recorridoPosorden();
                System.out.println();
            } else {
                System.out.println("Opcion de recorrido invalida.");
            }
            break;
            
        case 3:
            arbol.recorridoPreorden();
            System.out.println("----------------------------------------");
            System.out.println("Escribe el nombre del contacto a eliminar: ");
            String nom = input.nextLine();
              if (!nom.isEmpty()) {
              if(arbol.borrarNodo(nom)) {
             arbol.guardarEnArchivo(ARCHIVO_CONTACTOS); // Guarda cambios tras borrar
              }
                } else {
               System.out.println("El nombre no puede estar vacío.");
              }
            break;
            
        case 4:
            int valo;
            System.out.println("Opciones para buscar:");
            System.out.println("1. Buscar por nombre");
            System.out.println("2. Buscar por apellido paterno");
            System.out.println("3. Buscar por apellido materno");
            System.out.println("4. Buscar por número");
            valo = input.nextInt();
            input.nextLine(); // Limpiar búfer
            
            if(valo == 1){
                System.out.println("Ingresa el nombre del contacto: ");
                String d = input.nextLine();
                Contacto c = arbol.buscarPorNombre(d);
                if(c != null){
                    System.out.println(c);
                }else{
                    System.out.println("Contacto no existente");
                }
            } else if (valo == 2) {
                System.out.print("Ingrese el apellido paterno: ");
                String ap = input.nextLine();
                List<Contacto> encontrados = arbol.buscarPorApPaterno(ap);
                imprimirLista(encontrados);
            } else if (valo == 3) {
                System.out.print("Ingrese el apellido materno: ");
                String am = input.nextLine();
                List<Contacto> encontrados = arbol.buscarPorApMaterno(am);
                imprimirLista(encontrados);
            } else if (valo == 4) {
                System.out.print("Ingrese el numero telefonico: ");
                String num = input.nextLine();
                Contacto c = arbol.buscarPorNumero(num);
                if (c != null) System.out.println(c);
                else System.out.println("Numero no encontrado.");
            }
            break;
            
        case 5:
            System.out.println("Seleccione la opcion a ordenar: ");
            System.out.println("1. Ordenar por nombre");
            System.out.println("2. Ordenar por apellido paterno");
            System.out.println("3. Ordenar por apellido materno");
            System.out.println("4. Ordenar por número");
            valo = input.nextInt();
            input.nextLine(); // Limpiar búfer
            
            List<Contacto> listaContactos = arbol.obtenerTodosLosContactos();

            if (valo == 1) {
                arbol.recorridoInorden(); // Ya ordenado por nombre en el ABB
                System.out.println();
            } else if (valo == 2) {
                listaContactos.sort(Comparator.comparing(Contacto::getApPaterno, String.CASE_INSENSITIVE_ORDER));
                imprimirLista(listaContactos);
            } else if (valo == 3) {
                listaContactos.sort(Comparator.comparing(Contacto::getApMaterno, String.CASE_INSENSITIVE_ORDER));
                imprimirLista(listaContactos);
            } else if (valo == 4) {
                listaContactos.sort(Comparator.comparing(Contacto::getNumero));
                imprimirLista(listaContactos);
            }
            break;
            
        case 6:
            arbol.recorridoPreorden();
            System.out.println("----------------------------------------");
            System.out.println("Introduce el nombre del contacto a modificar:");
                    String nombreBuscar = input.nextLine();
                    Contacto contactoEncontrado = arbol.buscarPorNombre(nombreBuscar);

                    if (contactoEncontrado != null) {
                        System.out.println("Contacto actual: " + contactoEncontrado);
                        System.out.println("------Selecciona la opcion que vas a modificar-----");
                        System.out.println("1.- Nombre");
                        System.out.println("2.- Apellido Paterno");
                        System.out.println("3.- Apellido materno");
                        System.out.println("4.- Numero");
                        int d = input.nextInt(); 
                        input.nextLine(); 
                        
                        if (d == 1) {
                            System.out.print("Ingresa el nuevo nombre: ");
                            String nNom = input.nextLine();
                            arbol.borrarNodo(contactoEncontrado.getNombre());
                            contactoEncontrado.setNombre(nNom);
                            arbol.insertarNodo(contactoEncontrado);
                            System.out.println("Nombre modificado con exito.");
                        } else if (d == 2) {
                            System.out.print("Ingresa el nuevo apellido paterno: ");
                            contactoEncontrado.setApPaterno(input.nextLine());
                            System.out.println("Apellido paterno modificado con exito.");
                        } else if (d == 3) {
                            System.out.print("Ingresa el nuevo apellido materno: ");
                            contactoEncontrado.setApMaterno(input.nextLine());
                            System.out.println("Apellido materno modificado con exito.");
                        } else if (d == 4) {
                            System.out.print("Ingresa el nuevo numero: ");
                            contactoEncontrado.setNumero(input.nextLine());
                            System.out.println("Numero modificado con exito.");
                        } else {
                            System.out.println("Opcion de modificación invalida.");
                            break;
                        }
                        arbol.guardarEnArchivo(ARCHIVO_CONTACTOS); // Guarda cambios tras modificar
                    } else {
                        System.out.println("No se encontro ningun contacto con ese nombre.");
                    }
            break;
    }
    }while(opcion != 7);
}
    public static void crearContacto(){
    String nombre, apePat, apeMat, numero;
    
    System.out.println("Nombre del contacto:");
    nombre = input.nextLine();
    
    System.out.println("Apellido paterno del contacto:");
    apePat = input.nextLine();
    
    System.out.println("Apellido materno del contacto:");
    apeMat = input.nextLine();
    
    System.out.println("Numero de telefono del contacto:");
    numero = input.nextLine();

    Contacto nuevoContacto = new Contacto(nombre, apePat, apeMat, numero);
    arbol.insertarNodo(nuevoContacto);
    System.out.println("Contacto guardado con exito.");
    }
    public static void imprimirLista(List<Contacto> lista) {
        if (lista.isEmpty()) {
            System.out.println("No se encontraron registros.");
        } else {
            for (Contacto c : lista) {
                System.out.println(c);
            }
        }
    }
}