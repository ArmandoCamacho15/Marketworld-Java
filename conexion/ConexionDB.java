package com.marketworld.conexion;

// Clases de java.sql para manejo de conexiones y consultas a base de datos
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Clase para gestionar la conexión con la base de datos MySQL.
 * Proporciona métodos estáticos para obtener conexiones y cerrar recursos.
 * Implementa el patrón de gestión de conexiones para MarketWorld.
 * @author Armando Camacho - johanatan zuleta
 *  * @version 1.0
 *  * @since 2025-11-05
 */
public class ConexionDB {

    // Constantes de configuración para la conexión a MySQL
    private static final String URL = "jdbc:mysql://localhost:3306/marketworld_db";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    /**
     * Obtiene una conexión activa a la base de datos MySQL.
     * Este método carga el driver JDBC y establece la conexión utilizando
     * los parámetros configurados en las constantes de la clase.
     *
     * @return Connection Objeto de conexión a MySQL, o null si ocurre un error
     */
    public static Connection getConexion() {
        Connection conexion = null;

        try {
            // Paso 1: Cargar el driver JDBC de MySQL
            Class.forName(DRIVER);
            System.out.println("Driver JDBC cargado correctamente");

            // Paso 2: Establecer conexión con los parámetros configurados
            conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
            System.out.println("Conexión exitosa a la base de datos marketworld_db");

        } catch (ClassNotFoundException e) {
            // Manejo de error: Driver JDBC no encontrado
            System.err.println("Error: No se encontró el driver MySQL JDBC");
            System.err.println("Solución: Verificar dependencia mysql-connector-j en pom.xml");
            e.printStackTrace();

        } catch (SQLException e) {
            // Manejo de error: Fallo en la conexión a MySQL
            System.err.println("Error: No se pudo establecer conexión con MySQL");
            System.err.println("Verificar: XAMPP activo, puerto 3306 libre, base de datos creada");
            e.printStackTrace();
        }

        return conexion;
    }

    /**
     * Cierra una conexión de base de datos de manera segura.
     * Muestra un mensaje de confirmación en consola.
     *
     * @param conexion Objeto Connection a cerrar
     */
    public static void cerrarConexion(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
                System.out.println("Conexión cerrada correctamente");
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión");
                e.printStackTrace();
            }
        }
    }

    /**
     * Cierra una conexión de base de datos sin mensajes en consola.
     * Método auxiliar para uso en operaciones CRUD de los DAOs.
     *
     * @param conexion Objeto Connection a cerrar
     */
    public static void cerrar(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar conexión: " + e.getMessage());
            }
        }
    }

    /**
     * Cierra un PreparedStatement de manera segura.
     * Libera los recursos asociados al statement.
     *
     * @param statement Objeto PreparedStatement a cerrar
     */
    public static void cerrar(PreparedStatement statement) {
        if (statement != null) {
            try {
                statement.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar statement: " + e.getMessage());
            }
        }
    }

    /**
     * Cierra un ResultSet de manera segura.
     * Libera los recursos asociados al conjunto de resultados.
     *
     * @param resultSet Objeto ResultSet a cerrar
     */
    public static void cerrar(ResultSet resultSet) {
        if (resultSet != null) {
            try {
                resultSet.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar resultSet: " + e.getMessage());
            }
        }
    }

    /**
     * Método principal para probar la conexión a la base de datos.
     * Ejecuta una prueba de conexión y muestra los resultados en consola.
     *
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        System.out.println("\n--- PRUEBA DE CONEXION A MYSQL ---");
        System.out.println("Base de datos: marketworld_db");
        System.out.println("Host: localhost:3306");
        System.out.println("Usuario: root\n");

        // Intentar establecer conexión
        Connection conexion = getConexion();

        // Verificar resultado de la conexión
        if (conexion != null) {
            System.out.println("\n[EXITO] Conexión establecida correctamente");
            System.out.println("El sistema está listo para realizar operaciones en la base de datos\n");

            // Cerrar conexión de prueba
            cerrarConexion(conexion);
        } else {
            System.out.println("\n[ERROR] No se pudo establecer la conexión");
            System.out.println("Revisar los mensajes de error anteriores\n");
        }
    }
}