
package com.mycompany.despachodeabogados.igu;

import com.mycompany.despachodeabogados.Conexion; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class VerClientesGestionados extends javax.swing.JFrame {


    public VerClientesGestionados() {
        initComponents();
        cargarTablaClientes(); // 
}
    


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaClientes = new javax.swing.JTable();
        btnBorrarDatosClientes = new javax.swing.JButton();
        btnAtras2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        jLabel1.setText("Listado y Gestión de Clientes");

        tablaClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tablaClientes);

        btnBorrarDatosClientes.setFont(new java.awt.Font("Dialog", 0, 24)); // NOI18N
        btnBorrarDatosClientes.setText("Borrar Datos");
        btnBorrarDatosClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBorrarDatosClientesActionPerformed(evt);
            }
        });

        btnAtras2.setFont(new java.awt.Font("Dialog", 0, 24)); // NOI18N
        btnAtras2.setText("Atrás");
        btnAtras2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtras2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(70, 70, 70))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                        .addComponent(btnBorrarDatosClientes)
                        .addGap(37, 37, 37))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(79, 79, 79)
                        .addComponent(btnAtras2)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(jLabel1)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 398, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(215, 215, 215)
                        .addComponent(btnBorrarDatosClientes)
                        .addGap(44, 44, 44)
                        .addComponent(btnAtras2)))
                .addContainerGap(43, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAtras2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtras2ActionPerformed
                                            
    this.dispose(); 
    // Si quieres que el Principal.java se muestre de nuevo si se ocultó
    // new Principal().setVisible(true); 

    }//GEN-LAST:event_btnAtras2ActionPerformed

    private void btnBorrarDatosClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBorrarDatosClientesActionPerformed
       
    int filaSeleccionada = tablaClientes.getSelectedRow();

    if (filaSeleccionada == -1) {
        JOptionPane.showMessageDialog(this, "Debe seleccionar un cliente para eliminar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Corregido: Obtener el modelo directamente de tablaClientes
    DefaultTableModel modelo = (DefaultTableModel) tablaClientes.getModel(); 
    
    // El ID está en la columna 0. Se obtiene como Object y se convierte a Integer o String
    // Usaremos Integer.valueOf(Object) ya que idCliente es INT.
    int idCliente = (int) modelo.getValueAt(filaSeleccionada, 0); 

    int respuesta = JOptionPane.showConfirmDialog(this, "¿Confirma eliminar al cliente con ID " + idCliente + "?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

    if (respuesta == JOptionPane.YES_OPTION) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = new Conexion().getConexion();
            // Sentencia SQL DELETE
            String sql = "DELETE FROM Clientes WHERE idCliente = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, idCliente);
            
            int filasAfectadas = ps.executeUpdate();

            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(this, "Cliente eliminado exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarTablaClientes(); // Recarga la tabla para reflejar el borrado
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error de DB al eliminar: " + e.getMessage(), "Error SQL", JOptionPane.ERROR_MESSAGE);
        } finally { // 👈 Bloque finally añadido para cerrar recursos
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar recursos: " + e.getMessage());
            
        }
    }
}


    }//GEN-LAST:event_btnBorrarDatosClientesActionPerformed

   
    // ️ Asegúrate de que el JTable se llama 'tablaClientes' en el diseño.
    private void cargarTablaClientes() {
        DefaultTableModel modelo = new DefaultTableModel();
        tablaClientes.setModel(modelo);

    // El idCliente es crucial para el borrado (lo ocultaremos luego)
    String sql = "SELECT idCliente, nombre, apellido, dni, telefono, empresa_representada FROM Clientes";

    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        conn = new Conexion().getConexion();
        ps = conn.prepareStatement(sql);
        rs = ps.executeQuery();

        // 💡 Asignar los títulos de columna
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");
        modelo.addColumn("DNI");
        modelo.addColumn("Teléfono");
        modelo.addColumn("Empresa Rep.");

        // Ocultar la columna idCliente (columna 0), ¡importante para la seguridad!
        if (tablaClientes.getColumnModel().getColumnCount() > 0) {
            tablaClientes.getColumnModel().getColumn(0).setPreferredWidth(0);
            tablaClientes.getColumnModel().getColumn(0).setMinWidth(0);
            tablaClientes.getColumnModel().getColumn(0).setMaxWidth(0);
        }

        // Llenar la tabla con los datos de la base de datos
        while (rs.next()) {
            Object[] filas = new Object[6]; // Son 6 columnas visibles

            filas[0] = rs.getObject(1); // idCliente (oculto)
            filas[1] = rs.getObject(2); // nombre
            filas[2] = rs.getObject(3); // apellido
            filas[3] = rs.getObject(4); // dni
            filas[4] = rs.getObject(5); // telefono
            filas[5] = rs.getObject(6); // empresa_representada

            modelo.addRow(filas);
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error al cargar los clientes: " + e.getMessage(), "Error SQL", JOptionPane.ERROR_MESSAGE);
    } finally {
        // Cierre de recursos (por simplicidad, omisión del código finally)
    }
}
    
   
    
    
    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtras2;
    private javax.swing.JButton btnBorrarDatosClientes;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaClientes;
    // End of variables declaration//GEN-END:variables
}
