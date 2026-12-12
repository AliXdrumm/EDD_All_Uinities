/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package agenda_telefonica_arboles_binarios;
import java.util.Comparator;
import javax.swing.JOptionPane;
import java.util.List;
/**
 *
 * @author HP
 */
public class VentanaAgenda extends javax.swing.JFrame {
private Arbol arbol = new Arbol();
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaAgenda.class.getName());

public VentanaAgenda() {
        initComponents();
        
        // Limpiar los textos de ejemplo de NetBeans
        jTextField1.setText("");
        jTextField2.setText("");
        jTextField3.setText("");
        jTextField4.setText("");

        // ==========================================
        // 1. CREAR CONTACTO NUEVO (jButton1)
        // ==========================================
        jButton1.addActionListener(evt -> {
            String nombre = jTextField1.getText().trim();
            String apPaterno = jTextField2.getText().trim();
            String apMaterno = jTextField3.getText().trim();
            String numero = jTextField4.getText().trim();

            if (!nombre.isEmpty() && !numero.isEmpty()) {
                Contacto nuevo = new Contacto(nombre, apPaterno, apMaterno, numero);
                arbol.insertarNodo(nuevo);
                jTextArea1.setText("¡Contacto guardado con éxito en el Árbol!\n");
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "El Nombre y el Número son obligatorios.");
            }
        });

        // ==========================================
        // 2. VER CONTACTOS / RECORRIDOS (jButton4)
        // ==========================================
        jButton4.addActionListener(evt -> {
            String[] opciones = {"Preorden", "Inorden", "Postorden"};
            int seleccion = JOptionPane.showOptionDialog(this, 
                "¿En qué recorrido quieres ver la agenda?", 
                "Ver Contactos", 
                JOptionPane.DEFAULT_OPTION, 
                JOptionPane.INFORMATION_MESSAGE, 
                null, opciones, opciones[1]);

            List<Contacto> lista = null;
            String titulo = "";

            if (seleccion == 0) {
                lista = arbol.obtenerPreorden();
                titulo = "--- RECORRIDO PREORDEN ---\n";
            } else if (seleccion == 1) {
                lista = arbol.obtenerInorden();
                titulo = "--- RECORRIDO INORDEN ---\n";
            } else if (seleccion == 2) {
                lista = arbol.obtenerPostorden();
                titulo = "--- RECORRIDO POSTORDEN ---\n";
            } else {
                return; // Si cancela
            }

            if (lista.isEmpty()) {
                jTextArea1.setText("La agenda está vacía.");
            } else {
                StringBuilder sb = new StringBuilder(titulo);
                for (Contacto c : lista) {
                    sb.append(c.toString()).append("\n");
                }
                jTextArea1.setText(sb.toString());
            }
        });

        // ==========================================
        // 3. BORRAR CONTACTO (jButton3)
        // ==========================================
        jButton3.addActionListener(evt -> {
            String nombreEliminar = jTextField1.getText().trim();
            if (!nombreEliminar.isEmpty()) {
                boolean eliminado = arbol.borrarNodo(nombreEliminar);
                if (eliminado) {
                    jTextArea1.setText("Contacto '" + nombreEliminar + "' eliminado correctamente.");
                    limpiarCampos();
                } else {
                    jTextArea1.setText("No se pudo eliminar: El contacto no existe.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Escribe el nombre del contacto en el campo 'Nombre' para eliminarlo.");
            }
        });

        // ==========================================
        // 4. BUSCAR CONTACTO (jButton2)
        // ==========================================
        jButton2.addActionListener(evt -> {
            String[] opciones = {"Buscar por Nombre", "Buscar por Apellido Paterno", "Buscar por Apellido Materno", "Buscar por Número"};
            String seleccion = (String) JOptionPane.showInputDialog(this, 
                "Seleccione el criterio de búsqueda:", 
                "Buscar Contacto", 
                JOptionPane.QUESTION_MESSAGE, 
                null, opciones, opciones[0]);

            if (seleccion != null) {
                if (seleccion.equals("Buscar por Nombre")) {
                    String nom = JOptionPane.showInputDialog(this, "Ingrese el nombre:");
                    if (nom != null && !nom.trim().isEmpty()) {
                        Contacto c = arbol.buscarPorNombre(nom.trim());
                        jTextArea1.setText(c != null ? "Encontrado:\n" + c : "Contacto no encontrado.");
                    }
                } else if (seleccion.equals("Buscar por Apellido Paterno")) {
                    String ap = JOptionPane.showInputDialog(this, "Ingrese el apellido paterno:");
                    if (ap != null && !ap.trim().isEmpty()) {
                        List<Contacto> encontrados = arbol.buscarPorApPaterno(ap.trim());
                        imprimirListaTexto(encontrados, "Resultados por Apellido Paterno:");
                    }
                } else if (seleccion.equals("Buscar por Apellido Materno")) {
                    String am = JOptionPane.showInputDialog(this, "Ingrese el apellido materno:");
                    if (am != null && !am.trim().isEmpty()) {
                        List<Contacto> encontrados = arbol.buscarPorApMaterno(am.trim());
                        imprimirListaTexto(encontrados, "Resultados por Apellido Materno:");
                    }
                } else if (seleccion.equals("Buscar por Número")) {
                    String num = JOptionPane.showInputDialog(this, "Ingrese el número telefónico:");
                    if (num != null && !num.trim().isEmpty()) {
                        Contacto c = arbol.buscarPorNumero(num.trim());
                        jTextArea1.setText(c != null ? "Encontrado:\n" + c : "Número no encontrado.");
                    }
                }
            }
        });

        // ==========================================
        // 5. ORDENAR (jButton5)
        // ==========================================
        jButton5.addActionListener(evt -> {
            String[] opciones = {"Nombre (Árbol Inorden)", "Apellido Paterno", "Apellido Materno", "Número"};
            int valo = JOptionPane.showOptionDialog(this, "Seleccione cómo desea ordenar:", "Ordenar Agenda", 
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, opciones, opciones[0]);

            List<Contacto> lista = arbol.obtenerTodosLosContactos();
            if (valo == 1) {
                lista.sort(Comparator.comparing(Contacto::getApPaterno, String.CASE_INSENSITIVE_ORDER));
                imprimirListaTexto(lista, "--- ORDENADO POR APELLIDO PATERNO ---");
            } else if (valo == 2) {
                lista.sort(Comparator.comparing(Contacto::getApMaterno, String.CASE_INSENSITIVE_ORDER));
                imprimirListaTexto(lista, "--- ORDENADO POR APELLIDO MATERNO ---");
            } else if (valo == 3) {
                lista.sort(Comparator.comparing(Contacto::getNumero));
                imprimirListaTexto(lista, "--- ORDENADO POR NÚMERO ---");
            } else {
                imprimirListaTexto(lista, "--- ORDENADO POR NOMBRE ---");
            }
        });

        // ==========================================
        // 6. MODIFICAR CONTACTO (jButton6)
        // ==========================================
        jButton6.addActionListener(evt -> {
            String nombreBuscar = JOptionPane.showInputDialog(this, "Ingrese el nombre exacto del contacto a modificar:");
            if (nombreBuscar != null && !nombreBuscar.trim().isEmpty()) {
                Contacto c = arbol.buscarPorNombre(nombreBuscar.trim());
                if (c != null) {
                    String nuevoNom = JOptionPane.showInputDialog(this, "Nuevo Nombre:", c.getNombre());
                    String nuevoApPat = JOptionPane.showInputDialog(this, "Nuevo Apellido Paterno:", c.getApPaterno());
                    String nuevoApMat = JOptionPane.showInputDialog(this, "Nuevo Apellido Materno:", c.getApMaterno());
                    String nuevoNum = JOptionPane.showInputDialog(this, "Nuevo Número:", c.getNumero());

                    arbol.borrarNodo(c.getNombre());
                    c.setNombre(nuevoNom);
                    c.setApPaterno(nuevoApPat);
                    c.setApMaterno(nuevoApMat);
                    c.setNumero(nuevoNum);
                    arbol.insertarNodo(c);

                    jTextArea1.setText("¡Contacto modificado con éxito!");
                } else {
                    JOptionPane.showMessageDialog(this, "Contacto no encontrado.");
                }
            }
        });
    }

    private void limpiarCampos() {
        jTextField1.setText("");
        jTextField2.setText("");
        jTextField3.setText("");
        jTextField4.setText("");
    }

    private void imprimirListaTexto(List<Contacto> lista, String titulo) {
        if (lista.isEmpty()) {
            jTextArea1.setText("No se encontraron registros.");
        } else {
            StringBuilder sb = new StringBuilder(titulo + "\n");
            for (Contacto c : lista) {
                sb.append(c.toString()).append("\n");
            }
            jTextArea1.setText(sb.toString());
        }
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Nombre: ");

        jLabel2.setText("Apellido Paterno: ");

        jLabel3.setText("Apellido Materno:");

        jLabel4.setText("Numero: ");

        jTextField1.setText("txtNombre");
        jTextField1.addActionListener(this::jTextField1ActionPerformed);

        jTextField2.setText("txtApPaterno");

        jTextField3.setText("txtApMaterno");

        jTextField4.setText("txtNumero");
        jTextField4.addActionListener(this::jTextField4ActionPerformed);

        jButton1.setText("Crear Contacto");

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jButton2.setText("Buscar Contacto");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setText("Borrar");

        jButton4.setText("Ver Contactos");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        jLabel5.setText("----------AGENDA TELEFONICA----------");

        jLabel6.setText("------Opciones------");

        jLabel7.setText("---Crear contactos---");

        jButton5.setText("Ordenar");

        jButton6.setText("Modificar");

        jLabel8.setText("\"Para borrar escriba primero el nombre del contacto en el apartado Nombre\"");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel8)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(220, 220, 220))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(105, 105, 105)
                                .addComponent(jLabel7))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(34, 34, 34)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(45, 45, 45)
                                        .addComponent(jLabel1)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jTextField1))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel2)
                                            .addComponent(jLabel3)
                                            .addComponent(jLabel4))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addGap(6, 6, 6)
                                                .addComponent(jButton1))
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                .addComponent(jTextField4, javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(jTextField3, javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(jTextField2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(88, 88, 88)
                                .addComponent(jButton4)
                                .addGap(15, 15, 15)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jButton3)
                                        .addGap(18, 18, 18)
                                        .addComponent(jButton2))
                                    .addComponent(jLabel6)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(148, 148, 148)
                                .addComponent(jButton5)
                                .addGap(37, 37, 37)
                                .addComponent(jButton6))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 882, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(28, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(11, 11, 11)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton1))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton4)
                            .addComponent(jButton3)
                            .addComponent(jButton2))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton5)
                            .addComponent(jButton6))
                        .addGap(43, 43, 43)
                        .addComponent(jLabel8)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jTextField4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField4ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
// LÓGICA DE BUSCAR CONTACTO
        String[] opciones = {"Buscar por Nombre", "Buscar por Apellido Paterno", "Buscar por Apellido Materno", "Buscar por Número"};
        String seleccion = (String) JOptionPane.showInputDialog(this, 
            "Seleccione el criterio de búsqueda:", 
            "Buscar Contacto", 
            JOptionPane.QUESTION_MESSAGE, 
            null, opciones, opciones[0]);

        if (seleccion != null) {
            if (seleccion.equals("Buscar por Nombre")) {
                String nom = JOptionPane.showInputDialog(this, "Ingrese el nombre:");
                if (nom != null && !nom.trim().isEmpty()) {
                    Contacto c = arbol.buscarPorNombre(nom.trim());
                    jTextArea1.setText(c != null ? "Encontrado:\n" + c : "Contacto no encontrado.");
                }
            } else if (seleccion.equals("Buscar por Apellido Paterno")) {
                String ap = JOptionPane.showInputDialog(this, "Ingrese el apellido paterno:");
                if (ap != null && !ap.trim().isEmpty()) {
                    List<Contacto> encontrados = arbol.buscarPorApPaterno(ap.trim());
                    imprimirListaTexto(encontrados, "Resultados por Apellido Paterno:");
                }
            } else if (seleccion.equals("Buscar por Apellido Materno")) {
                String am = JOptionPane.showInputDialog(this, "Ingrese el apellido materno:");
                if (am != null && !am.trim().isEmpty()) {
                    List<Contacto> encontrados = arbol.buscarPorApMaterno(am.trim());
                    imprimirListaTexto(encontrados, "Resultados por Apellido Materno:");
                }
            } else if (seleccion.equals("Buscar por Número")) {
                String num = JOptionPane.showInputDialog(this, "Ingrese el número telefónico:");
                if (num != null && !num.trim().isEmpty()) {
                    Contacto c = arbol.buscarPorNumero(num.trim());
                    jTextArea1.setText(c != null ? "Encontrado:\n" + c : "Número no encontrado.");
                }
            }
        }        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
// LÓGICA DE VER CONTACTOS
        String[] opciones = {"Preorden", "Inorden", "Postorden"};
        int seleccion = JOptionPane.showOptionDialog(this, 
            "¿En qué recorrido quieres ver la agenda?", 
            "Ver Contactos", 
            JOptionPane.DEFAULT_OPTION, 
            JOptionPane.INFORMATION_MESSAGE, 
            null, opciones, opciones[1]);

        List<Contacto> lista = arbol.obtenerTodosLosContactos();
        if (lista.isEmpty()) {
            jTextArea1.setText("La agenda está vacía.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        if (seleccion == 0) {
            sb.append("--- RECORRIDO PREORDEN ---\n");
            for (Contacto c : lista) sb.append(c.toString()).append("\n");
        } else if (seleccion == 1) {
            sb.append("--- RECORRIDO INORDEN (Ordenado por Nombre) ---\n");
            for (Contacto c : lista) sb.append(c.toString()).append("\n");
        } else if (seleccion == 2) {
            sb.append("--- RECORRIDO POSTORDEN ---\n");
            for (Contacto c : lista) sb.append(c.toString()).append("\n");
        }
        jTextArea1.setText(sb.toString());        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VentanaAgenda().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    // End of variables declaration//GEN-END:variables
}