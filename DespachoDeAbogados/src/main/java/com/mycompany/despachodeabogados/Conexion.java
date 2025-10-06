
package com.mycompany.despachodeabogados; // Asegúrate de que este es tu paquete correcto

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;


public class Conexion {

    // --- 1. Parámetros de Configuración ---
    // La URL apunta a MySQL (jdbc:mysql), en tu máquina (localhost:3306) y a tu DB.
    private static final String URL = "jdbc:mysql://localhost:3306/despacho_abogados";
    private static final String USER = "root"; 
    private static final String PASSWORD = ""; // ¡CAMBIA ESTO!
    
    private Connection conexion = null; // Objeto que guarda el estado de la conexión

    // --- 2. Constructor: Establece la Conexión ---
    public Conexion() {
        try {
            // Cargar el driver JDBC
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Establecer la conexión usando los parámetros
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            
            // Para depuración:
            System.out.println("Conexión a la base de datos exitosa.");

        } catch (SQLException e) {
            // Error al conectar (credenciales incorrectas, DB apagada, etc.)
            JOptionPane.showMessageDialog(null, "Error al conectar con la base de datos. Verifica la DB y las credenciales. \nDetalle: " + e.getMessage(), "Error de Conexión", JOptionPane.ERROR_MESSAGE);
        } catch (ClassNotFoundException e) {
            // Error si el archivo JAR del conector no se agregó a las Librerías
            JOptionPane.showMessageDialog(null, "Error: No se encontró el driver JDBC. ¿Añadiste el JAR a las Librerías?", "Error de Driver", JOptionPane.ERROR_MESSAGE);
        }
    }

    // --- 3. Métodos de Acceso ---
    
    /**
     * Devuelve el objeto de conexión para ser usado en sentencias SQL.
     * @return El objeto Connection activo.
     */
    public Connection getConexion() {
        return conexion;
    }
    
    /**
     * Cierra la conexión de forma segura.
     */
    public void cerrarConexion() {
        if (conexion != null) {
            try {
                conexion.close();
                System.out.println("Conexión a la DB cerrada.");
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }
}
