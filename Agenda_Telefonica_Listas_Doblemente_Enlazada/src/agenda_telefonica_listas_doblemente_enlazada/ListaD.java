/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenda_telefonica_listas_doblemente_enlazada;

/**
 *
 * @author HP
 */
public class ListaD {
   public NodoListaD Primero, Ultimo, Nuevo, Aux, Pos, Ant;
   
   public ListaD() {
        Primero = null;
         Ultimo = null; 
         Nuevo = null; 
         Aux = null ;
         Pos = null; 
         Ant = null;
    }
public void insertarAlFrente(Contacto contacto) {
        if (Primero == null) {
            Primero = new NodoListaD(contacto);
            Ultimo = Primero;
        } else {
        
            Nuevo = new NodoListaD(Ultimo, contacto);
            Ultimo.Der = Nuevo;
            Ultimo = Nuevo;
        }
    }

    public boolean buscarPorNombre(String nombreBuscado) {
        Aux = Primero;
        boolean bandera = false;
        while (Aux != null && !bandera) {
            Contacto c = (Contacto) Aux.info;
            if (c.getNombre().equalsIgnoreCase(nombreBuscado)) {
                bandera = true;
            } else {
                Ant = Aux;
                Aux = Aux.Der;
                Pos = (Aux != null) ? Aux.Der : null; 
            }
        }
        return bandera;
    }

    public void despliegaLista() {
        Aux = Primero;
        if (Aux == null) {
            System.out.println("--------------Sin contactos registrados--------------");
            return;
        }
        System.out.println("----------------MIS CONTACTOS----------------");
        while (Aux != null) {
            System.out.println(Aux.info.toString()); 
            Aux = Aux.Der;
        }
    }
    // 3. Método para borrar un contacto por nombre (usando los 4 casos de lista doble)
    public void eliminarPorNombre(String nombreBuscado) {
        if (Primero == null) {
            System.out.println("--------------Sin contactos registrados--------------");
            return;
        }
        
        Aux = Primero;
        boolean encontrado = false;
        Ant = null;
        Pos = null;
        
        while (Aux != null && !encontrado) {
            Contacto c = (Contacto) Aux.info;
            if (c.getNombre().equalsIgnoreCase(nombreBuscado)) {
                encontrado = true;
            } else {
                Ant = Aux;
                Aux = Aux.Der;
                Pos = (Aux != null) ? Aux.Der : null;
            }
        }
        
        if (!encontrado) {
            System.out.println("-------------------Contacto no encontrado---------------------------");
        } else {
            // Aplicación de los 4 casos
            if (Primero == Ultimo) {
                Primero = Ultimo = null;
            } else if (Aux == Primero) {
                Primero = Aux.Der;
                Primero.Izq = null;
            } else if (Aux == Ultimo) {
                Ultimo = Ant;
                Ultimo.Der = null;
            } else {
                Ant.Der = Aux.Der;
                if (Aux.Der != null) {
                    Aux.Der.Izq = Ant;
                }
            }
            Aux = null;
            System.out.println("--------------Contacto eliminado exitosamente--------------");
        }
    }

    // 5. Método para buscar por número de teléfono
    public boolean buscarPorNumero(String numeroBuscado) {
        Aux = Primero;
        boolean bandera = false;
        while (Aux != null && !bandera) {
            Contacto c = (Contacto) Aux.info;
            if (c.getTelefono().equalsIgnoreCase(numeroBuscado)) {
                bandera = true;
                System.out.println("¡Contacto encontrado!\n" + c.toString());
            } else {
                Aux = Aux.Der;
            }
        }
        return bandera;
    }

    // 6. Ordenar por Apellido Paterno
    public void ordenarPorApellidoPaterno() {
        if (Primero == null || Primero == Ultimo) {
            System.out.println("--------------Sin suficientes contactos para ordenar--------------");
            return;
        }
        NodoListaD actual1 = Primero;
        while (actual1 != null) {
            NodoListaD actual2 = actual1.Der;
            while (actual2 != null) {
                Contacto c1 = (Contacto) actual1.info;
                Contacto c2 = (Contacto) actual2.info;
                if (c1.getApPaterno().compareToIgnoreCase(c2.getApPaterno()) > 0) {
                    Object temp = actual1.info;
                    actual1.info = actual2.info;
                    actual2.info = temp;
                }
                actual2 = actual2.Der;
            }
            actual1 = actual1.Der;
        }
        System.out.println("--------------ORDENACION POR APELLIDO PATERNO EXITOSA--------------");
        despliegaLista();
    }

    // 7. Ordenar por Apellido Materno
    public void ordenarPorApellidoMaterno() {
        if (Primero == null || Primero == Ultimo) {
            System.out.println("--------------Sin suficientes contactos para ordenar--------------");
            return;
        }
        NodoListaD actual1 = Primero;
        while (actual1 != null) {
            NodoListaD actual2 = actual1.Der;
            while (actual2 != null) {
                Contacto c1 = (Contacto) actual1.info;
                Contacto c2 = (Contacto) actual2.info;
                if (c1.getApMaterno().compareToIgnoreCase(c2.getApMaterno()) > 0) {
                    Object temp = actual1.info;
                    actual1.info = actual2.info;
                    actual2.info = temp;
                }
                actual2 = actual2.Der;
            }
            actual1 = actual1.Der;
        }
        System.out.println("--------------ORDENACION POR APELLIDO MATERNO EXITOSA--------------");
        despliegaLista();
    }

    // 8. Ordenar por Número de Teléfono
    public void ordenarPorTelefono() {
        if (Primero == null || Primero == Ultimo) {
            System.out.println("--------------Sin suficientes contactos para ordenar--------------");
            return;
        }
        NodoListaD actual1 = Primero;
        while (actual1 != null) {
            NodoListaD actual2 = actual1.Der;
            while (actual2 != null) {
                Contacto c1 = (Contacto) actual1.info;
                Contacto c2 = (Contacto) actual2.info;
                if (c1.getTelefono().compareToIgnoreCase(c2.getTelefono()) > 0) {
                    Object temp = actual1.info;
                    actual1.info = actual2.info;
                    actual2.info = temp;
                }
                actual2 = actual2.Der;
            }
            actual1 = actual1.Der;
        }
        System.out.println("--------------ORDENACION POR TELEFONO EXITOSA--------------");
        despliegaLista();
    }

    // 9. Ordenar por Nombre
    public void ordenarPorNombre() {
        if (Primero == null || Primero == Ultimo) {
            System.out.println("--------------Sin suficientes contactos para ordenar--------------");
            return;
        }
        NodoListaD actual1 = Primero;
        while (actual1 != null) {
            NodoListaD actual2 = actual1.Der;
            while (actual2 != null) {
                Contacto c1 = (Contacto) actual1.info;
                Contacto c2 = (Contacto) actual2.info;
                if (c1.getNombre().compareToIgnoreCase(c2.getNombre()) > 0) {
                    Object temp = actual1.info;
                    actual1.info = actual2.info;
                    actual2.info = temp;
                }
                actual2 = actual2.Der;
            }
            actual1 = actual1.Der;
        }
        System.out.println("--------------ORDENACION POR NOMBRE EXITOSA--------------");
        despliegaLista();
    }

    // Método auxiliar para obtener un contacto por su posición numérica (para modificar)
    public Contacto obtenerContactoEn(int index) {
        Aux = Primero;
        int contador = 0;
        while (Aux != null) {
            if (contador == index) {
                return (Contacto) Aux.info;
            }
            Aux = Aux.Der;
            contador++;
        }
        return null;
    }
 public boolean mostrarporNombre(String nombreBuscado) {
    Aux = Primero;
    boolean bandera = false;
    while (Aux != null && !bandera) {
        Contacto c = (Contacto) Aux.info;
        if (c.getNombre().equalsIgnoreCase(nombreBuscado)) {
            bandera = true;
            System.out.println("------------------CONTACTO ENCONTRADO------------------");
            System.out.println(c.toString()); // Imprime los datos formateados
            System.out.println("-------------------------------------------------------");
        } else {
            Ant = Aux;
            Aux = Aux.Der;
            Pos = (Aux != null) ? Aux.Der : null; 
        }
    }
    return bandera;
}
}
