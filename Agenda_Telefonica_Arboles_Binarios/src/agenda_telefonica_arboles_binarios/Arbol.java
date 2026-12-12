/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenda_telefonica_arboles_binarios;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.io.*;
/**
 *
 * @author HP
 */
public class Arbol {
        
private NodoArbol raiz; 
 //contruir un arbol vacio 
 public Arbol() 
 { 
  raiz = null; 
 } 
 //insertar un nuevo nodo en el arbol de busqueda binaria 
 public synchronized void insertarNodo(Contacto valorInsertar) 
 { 
  if(raiz == null) 
        raiz = new NodoArbol(valorInsertar); //crea nodo raiz 
  else 
              raiz.insertar(valorInsertar); // llama al metodo insertar 
 } 
 //--------------- EMPEZAR EL RECORRIDO EN PREORDEN----------------------- 
 public synchronized void recorridoPreorden() 
 { 
  ayudantePreorden(raiz); 
 } 
 //metodo recursivo para recorrido en preorden 
 private void ayudantePreorden(NodoArbol nodo) 
 { 
  if (nodo == null) 
   return; 
 
  System.out.println(nodo.datos + " "); // mostrar datos del nodo 
  ayudantePreorden(nodo.nodoizquierdo); //recorre subarbol izquierdo 
  ayudantePreorden(nodo.nododerecho); //recorre subarbol derecho 
 } 
 //--------------EMPEZAR RECORRIDO INORDEN----------------------------------- 
 public synchronized void recorridoInorden() 
 { 
  ayudanteInorden(raiz); 
 } 
 // metodo recursivo para recorrido inorden 
 private void ayudanteInorden(NodoArbol nodo) 
 { 
  if (nodo == null) 
   return; 
 
  ayudanteInorden(nodo.nodoizquierdo); 
  System.out.println(nodo.datos + " "); 
  ayudanteInorden(nodo.nododerecho); 
 } 
 
 //-----------------------------EMPEZAR RECORRIDO POSORDEN--------------------------------- 
 public synchronized void recorridoPosorden() 
 { 
  ayudantePosorden(raiz); 
 } 
 //metodo recursivo para recorrido posorden 
 private void ayudantePosorden(NodoArbol nodo) 
 { 
  if (nodo == null) 
   return; 
  ayudantePosorden(nodo.nodoizquierdo); 
  ayudantePosorden(nodo.nododerecho); 
  System.out.println(nodo.datos + " "); 
 }
 // --------Método auxiliar para recolectar todos los contactos en una lista (recorrido inorden)--------------
public void recolectarContactos(NodoArbol nodo, List<Contacto> lista) {
    if (nodo == null) return;
    recolectarContactos(nodo.nodoizquierdo, lista);
    lista.add(nodo.datos);
    recolectarContactos(nodo.nododerecho, lista);
}

// Obtener todos los contactos como lista
public List<Contacto> obtenerTodosLosContactos() {
    List<Contacto> lista = new ArrayList<>();
    recolectarContactos(raiz, lista);
    return lista;
}

// Buscar por Apellido Paterno
public List<Contacto> buscarPorApPaterno(String apPaterno) {
    List<Contacto> encontrados = new ArrayList<>();
    for (Contacto c : obtenerTodosLosContactos()) {
        if (c.getApPaterno().equalsIgnoreCase(apPaterno)) {
            encontrados.add(c);
        }
    }
    return encontrados;
}

// Buscar por Apellido Materno
public List<Contacto> buscarPorApMaterno(String apMaterno) {
    List<Contacto> encontrados = new ArrayList<>();
    for (Contacto c : obtenerTodosLosContactos()) {
        if (c.getApMaterno().equalsIgnoreCase(apMaterno)) {
            encontrados.add(c);
        }
    }
    return encontrados;
}

// Buscar por Número
public Contacto buscarPorNumero(String numero) {
    for (Contacto c : obtenerTodosLosContactos()) {
        if (c.getNumero().equals(numero)) {
            return c;
        }
    }
    return null;
}
 public Contacto buscarPorNombre(String nombre) {
        NodoArbol resultado = buscarRecursivo(raiz, nombre);
        return (resultado != null) ? resultado.datos : null;
    }

    private NodoArbol buscarRecursivo(NodoArbol actual, String nombre) {
        if (actual == null) {
            return null;
        }
        int comparacion = nombre.compareToIgnoreCase(actual.datos.getNombre());
        if (comparacion == 0) {
            return actual;
        } else if (comparacion < 0) {
            return buscarRecursivo(actual.nodoizquierdo, nombre);
        } else {
            return buscarRecursivo(actual.nododerecho, nombre);
        }
    }
    
    private NodoArbol eliminarRecursivo(NodoArbol actual, String nombre) {
        if (actual == null) return null;

        int comparacion = nombre.compareToIgnoreCase(actual.datos.getNombre());

        if (comparacion < 0) {
            actual.nodoizquierdo = eliminarRecursivo(actual.nodoizquierdo, nombre);
        } else if (comparacion > 0) {
            actual.nododerecho = eliminarRecursivo(actual.nododerecho, nombre);
        } else {
            // Caso 1: Nodo sin hijos (hoja) o con un solo hijo
            if (actual.nodoizquierdo == null) {
                return actual.nododerecho;
            } else if (actual.nododerecho == null) {
                return actual.nodoizquierdo;
            }

            // Caso 2: Nodo con dos hijos (se reemplaza por el sucesor inorden: el menor del subárbol derecho)
            actual.datos = encontrarMenor(actual.nododerecho);
            actual.nododerecho = eliminarRecursivo(actual.nododerecho, actual.datos.getNombre());
        }
        return actual;
    }
    private Contacto encontrarMenor(NodoArbol nodo) {
        while (nodo.nodoizquierdo != null) {
            nodo = nodo.nodoizquierdo;
        }
        return nodo.datos;
    }
    
 public boolean borrarNodo(String nombre){
  if(buscarPorNombre(nombre) == null){
      System.out.println("Contacto no existente");
      return false;
  }
  raiz = eliminarRecursivo(raiz, nombre);
        return true;
 }
 // Recorrido Preorden (Raíz -> Izquierdo -> Derecho)
    public List<Contacto> obtenerPreorden() {
        List<Contacto> lista = new ArrayList<>();
        ayudantePreordenLista(raiz, lista);
        return lista;
    }
    private void ayudantePreordenLista(NodoArbol nodo, List<Contacto> lista) {
        if (nodo == null) return;
        lista.add(nodo.datos);
        ayudantePreordenLista(nodo.nodoizquierdo, lista);
        ayudantePreordenLista(nodo.nododerecho, lista);
    }

    // Recorrido Inorden (Izquierdo -> Raíz -> Derecho)
    public List<Contacto> obtenerInorden() {
        List<Contacto> lista = new ArrayList<>();
        ayudanteInordenLista(raiz, lista);
        return lista;
    }
    private void ayudanteInordenLista(NodoArbol nodo, List<Contacto> lista) {
        if (nodo == null) return;
        ayudanteInordenLista(nodo.nodoizquierdo, lista);
        lista.add(nodo.datos);
        ayudanteInordenLista(nodo.nododerecho, lista);
    }

    // Recorrido Postorden (Izquierdo -> Derecho -> Raíz)
    public List<Contacto> obtenerPostorden() {
        List<Contacto> lista = new ArrayList<>();
        ayudantePostordenLista(raiz, lista);
        return lista;
    }
    private void ayudantePostordenLista(NodoArbol nodo, List<Contacto> lista) {
        if (nodo == null) return;
        ayudantePostordenLista(nodo.nodoizquierdo, lista);
        ayudantePostordenLista(nodo.nododerecho, lista);
        lista.add(nodo.datos);
    }
    // NUEVO: Guardar todos los contactos del árbol en un archivo de texto
    public void guardarEnArchivo(String nombreArchivo) {
        List<Contacto> lista = obtenerTodosLosContactos();
        try (PrintWriter pw = new PrintWriter(new FileWriter(nombreArchivo))) {
            for (Contacto c : lista) {
                pw.println(c.getNombre() + "," + c.getApPaterno() + "," + c.getApMaterno() + "," + c.getNumero());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar los contactos en el archivo: " + e.getMessage());
        }
    }

    //Cargar los contactos desde el archivo de texto al iniciar
    public void cargarDesdeArchivo(String nombreArchivo) {
        File archivo = new File(nombreArchivo);
        if (!archivo.exists()) {
            return; // Si el archivo no existe todavía, no hace nada
        }
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes.length == 4) {
                    Contacto c = new Contacto(partes[0], partes[1], partes[2], partes[3]);
                    insertarNodo(c); // Los inserta en el árbol binario
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar los contactos del archivo: " + e.getMessage());
        }
    }
}//fin clase árbol