
package com.mycompany.despachodeabogados;

import com.mycompany.despachodeabogados.igu.Principal;

public class DespachoDeAbogados { 

    public static void main(String[] args) {
        
        // El hilo de despacho de eventos es la forma correcta de iniciar aplicaciones Swing
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                
                // Crea y muestra el formulario Principal
                Principal ventanaPrincipal = new Principal();
                ventanaPrincipal.setVisible(true);
                ventanaPrincipal.setLocationRelativeTo(null); // Opcional: Centra la ventana
            }
        });
    }
}