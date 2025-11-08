package com.marketworld.principal;

import com.marketworld.conexion.ConexionDB;
import java.sql.Connection;

/**
 * Clase principal del sistema de gestion empresarial.
 * Contiene el metodo main que inicia la aplicacion.
 * Realiza verificacion de conexion a la base de datos.
 *
 * @author Armando Camacho - jhonathan zuleta
 * @version 1.0
 * @since 2025-11-08
 */
public class Main {

    /**
     * Metodo principal que inicia el sistema.
     * Verifica la conexion a MySQL y muestra el estado de los modulos.
     *
     * @param args Argumentos de linea de comandos
     */
    public static void main(String[] args) {

        // Mostrar informacion del sistema
        System.out.println("\nSISTEMA DE GESTION EMPRESARIAL - MARKETWORLD");
        System.out.println("Autor: Armando Camacho");
        System.out.println("Institucion: SENA");
        System.out.println("Version: 1.0\n");

        // Verificar conexion a la base de datos
        System.out.println("Verificando conexion a MySQL...\n");

        Connection conexion = ConexionDB.getConexion();

        // Validar si la conexion fue exitosa
        if (conexion != null) {
            // Conexion exitosa
            System.out.println("\nCONEXION EXITOSA");
            System.out.println("El sistema esta listo para usar\n");

            // Mostrar componentes disponibles
            System.out.println("Modulos del sistema:");
            System.out.println("- ConexionDB: Operativo");
            System.out.println("- EmpresaDAO: Operativo");
            System.out.println("- UsuarioDAO: Operativo");
            System.out.println("- Validador: Operativo");
            System.out.println("- Modelos: Operativos\n");

            // Cerrar la conexion de prueba
            ConexionDB.cerrar(conexion);

            // Mensaje de proxima fase
            System.out.println("Proxima fase: Interfaz grafica con Swing\n");

        } else {
            // Conexion fallida
            System.out.println("\nERROR DE CONEXION");
            System.out.println("No se pudo conectar con MySQL");
            System.out.println("Verifica que XAMPP este corriendo\n");
        }
    }
}