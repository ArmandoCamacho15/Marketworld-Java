package com.marketworld.modelos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase modelo que representa una empresa en el sistema.
 * Corresponde a la tabla 'empresas' de la base de datos.
 * Cada empresa puede tener múltiples usuarios asociados.
 *
 * Atributos principales:
 * - NIT: Identificador único tributario de la empresa
 * - Nombre: Razón social o nombre comercial
 * - Datos de contacto: dirección, teléfono, email
 * - Fecha de registro: timestamp de creación
 *
 * @author Armando Camacho - jhonatan zuleta
 * @version 1.0
 * @since 2025-11-07
 */
public class Empresa {

    // Atributos de la clase que corresponden a columnas de la tabla

    private int idEmpresa;              // ID único (auto-increment en BD)
    private String nit;                 // Número de Identificación Tributaria
    private String nombreEmpresa;       // Razón social o nombre comercial
    private String direccion;           // Dirección física de la empresa
    private String telefono;            // Teléfono de contacto
    private String email;               // Email de contacto
    private LocalDateTime fechaRegistro; // Fecha y hora de registro

    /**
     * Constructor vacío.
     * Requerido por JDBC para mapear ResultSet a objetos.
     */
    public Empresa() {
    }

    /**
     * Constructor con parámetros principales.
     * El ID y fecha de registro se asignan automáticamente por la base de datos.
     *
     * @param nit NIT de la empresa (formato: 900123456-7)
     * @param nombreEmpresa Nombre o razón social
     * @param direccion Dirección física de la empresa
     * @param telefono Teléfono de contacto
     * @param email Email de contacto
     */
    public Empresa(String nit, String nombreEmpresa, String direccion,
                   String telefono, String email) {
        this.nit = nit;
        this.nombreEmpresa = nombreEmpresa;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
    }

    /**
     * Constructor completo con todos los atributos.
     * Utilizado para crear objetos desde consultas de base de datos.
     *
     * @param idEmpresa ID único de la empresa
     * @param nit NIT de la empresa
     * @param nombreEmpresa Nombre de la empresa
     * @param direccion Dirección
     * @param telefono Teléfono
     * @param email Email
     * @param fechaRegistro Fecha de registro
     */
    public Empresa(int idEmpresa, String nit, String nombreEmpresa,
                   String direccion, String telefono, String email,
                   LocalDateTime fechaRegistro) {
        this.idEmpresa = idEmpresa;
        this.nit = nit;
        this.nombreEmpresa = nombreEmpresa;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
        this.fechaRegistro = fechaRegistro;
    }

    // Métodos Getters y Setters

    /**
     * Obtiene el ID de la empresa.
     * @return ID único de la empresa
     */
    public int getIdEmpresa() {
        return idEmpresa;
    }

    /**
     * Establece el ID de la empresa.
     * Generalmente asignado por la base de datos.
     * @param idEmpresa ID único
     */
    public void setIdEmpresa(int idEmpresa) {
        this.idEmpresa = idEmpresa;
    }

    /**
     * Obtiene el NIT de la empresa.
     * @return NIT en formato local (ej: 900123456-7)
     */
    public String getNit() {
        return nit;
    }

    /**
     * Establece el NIT de la empresa.
     * @param nit Número de Identificación Tributaria
     */
    public void setNit(String nit) {
        this.nit = nit;
    }

    /**
     * Obtiene el nombre de la empresa.
     * @return Razón social o nombre comercial
     */
    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    /**
     * Establece el nombre de la empresa.
     * @param nombreEmpresa Razón social
     */
    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    /**
     * Obtiene la dirección de la empresa.
     * @return Dirección física
     */
    public String getDireccion() {
        return direccion;
    }

    /**
     * Establece la dirección de la empresa.
     * @param direccion Dirección física
     */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    /**
     * Obtiene el teléfono de contacto.
     * @return Teléfono en formato local
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Establece el teléfono de contacto.
     * @param telefono Número telefónico
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Obtiene el email de contacto.
     * @return Email de la empresa
     */
    public String getEmail() {
        return email;
    }

    /**
     * Establece el email de contacto.
     * @param email Email de la empresa
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Obtiene la fecha de registro.
     * @return Fecha y hora de registro en el sistema
     */
    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    /**
     * Establece la fecha de registro.
     * @param fechaRegistro Fecha y hora de registro
     */
    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    /**
     * Convierte el objeto Empresa a una cadena de texto legible.
     * Útil para depuración y visualización de datos.
     *
     * @return Representación en texto del objeto Empresa
     */
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String fechaFormateada = (fechaRegistro != null)
                ? fechaRegistro.format(formatter)
                : "No registrada";

        return "Empresa{" +
                "idEmpresa=" + idEmpresa +
                ", nit='" + nit + '\'' +
                ", nombreEmpresa='" + nombreEmpresa + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + telefono + '\'' +
                ", email='" + email + '\'' +
                ", fechaRegistro=" + fechaFormateada +
                '}';
    }

    /**
     * Método principal para pruebas de la clase.
     * Crea instancias de Empresa y verifica su funcionamiento.
     *
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        System.out.println("PRUEBA DE LA CLASE Empresa");
        System.out.println("==========================================\n");

        // Prueba 1: Constructor vacío
        System.out.println("1. CONSTRUCTOR VACIO:");
        Empresa empresa1 = new Empresa();
        empresa1.setNit("900111222-3");
        empresa1.setNombreEmpresa("TechCorp S.A.S");
        empresa1.setDireccion("Calle 50 #30-20, Medellín");
        empresa1.setTelefono("3001112222");
        empresa1.setEmail("info@techcorp.com");
        empresa1.setFechaRegistro(LocalDateTime.now());
        System.out.println("  " + empresa1);

        // Prueba 2: Constructor con parámetros
        System.out.println("\n2. CONSTRUCTOR CON PARAMETROS:");
        Empresa empresa2 = new Empresa(
                "900333444-5",
                "Comercial del Norte",
                "Carrera 15 #80-45, Bogotá",
                "3002223333",
                "contacto@comercialnorte.com"
        );
        empresa2.setIdEmpresa(2);
        empresa2.setFechaRegistro(LocalDateTime.now());
        System.out.println("  " + empresa2);

        // Prueba 3: Getters
        System.out.println("\n3. PRUEBA DE GETTERS:");
        System.out.println("  NIT: " + empresa2.getNit());
        System.out.println("  Nombre: " + empresa2.getNombreEmpresa());
        System.out.println("  Email: " + empresa2.getEmail());

        System.out.println("\nCLASE Empresa FUNCIONANDO CORRECTAMENTE");
    }
}