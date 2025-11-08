package com.marketworld.modelos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase modelo que representa un usuario del sistema.
 * Corresponde a la tabla 'usuarios' de la base de datos.
 * Cada usuario pertenece a una empresa y tiene un rol específico.
 *
 * Atributos principales:
 * - Información personal: nombre, email
 * - Credenciales: email y contraseña
 * - Relación: pertenece a una empresa (id_empresa)
 * - Autorización: rol (admin o empleado)
 * - Estado: activo o inactivo
 *
 * @author Armando Camacho
 * @version 1.0
 * @since 2025-11-08
 */
public class Usuario {

    // Atributos que corresponden a columnas de la tabla usuarios

    private int idUsuario;              // ID único (auto-increment)
    private int idEmpresa;              // ID de la empresa a la que pertenece
    private String nombreUsuario;       // Nombre completo del usuario
    private String email;               // Email para login (único)
    private String contrasena;          // Contraseña (actualmente texto plano)
    private String rol;                 // Rol: 'admin' o 'empleado'
    private boolean activo;             // Estado: true = activo, false = inactivo
    private LocalDateTime fechaRegistro; // Fecha y hora de registro

    /**
     * Constructor vacío.
     * Requerido por JDBC para mapear ResultSet a objetos.
     */
    public Usuario() {
        this.activo = true; // Por defecto, los usuarios se crean activos
    }

    /**
     * Constructor con parámetros principales para registro.
     * El ID y fecha se asignan automáticamente por la base de datos.
     * El usuario se crea activo por defecto.
     *
     * @param idEmpresa ID de la empresa a la que pertenece
     * @param nombreUsuario Nombre completo del usuario
     * @param email Email para login (debe ser único)
     * @param contrasena Contraseña en texto plano
     * @param rol Rol del usuario: 'admin' o 'empleado'
     */
    public Usuario(int idEmpresa, String nombreUsuario, String email,
                   String contrasena, String rol) {
        this.idEmpresa = idEmpresa;
        this.nombreUsuario = nombreUsuario;
        this.email = email;
        this.contrasena = contrasena;
        this.rol = rol;
        this.activo = true;
    }

    /**
     * Constructor completo con todos los atributos.
     * Utilizado para crear objetos desde consultas de base de datos.
     *
     * @param idUsuario ID único del usuario
     * @param idEmpresa ID de la empresa
     * @param nombreUsuario Nombre completo
     * @param email Email de login
     * @param contrasena Contraseña
     * @param rol Rol del usuario
     * @param activo Estado del usuario
     * @param fechaRegistro Fecha de registro
     */
    public Usuario(int idUsuario, int idEmpresa, String nombreUsuario,
                   String email, String contrasena, String rol,
                   boolean activo, LocalDateTime fechaRegistro) {
        this.idUsuario = idUsuario;
        this.idEmpresa = idEmpresa;
        this.nombreUsuario = nombreUsuario;
        this.email = email;
        this.contrasena = contrasena;
        this.rol = rol;
        this.activo = activo;
        this.fechaRegistro = fechaRegistro;
    }

    // Métodos Getters y Setters

    /**
     * Obtiene el ID del usuario.
     * @return ID único del usuario
     */
    public int getIdUsuario() {
        return idUsuario;
    }

    /**
     * Establece el ID del usuario.
     * Generalmente asignado por la base de datos.
     * @param idUsuario ID único
     */
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    /**
     * Obtiene el ID de la empresa a la que pertenece el usuario.
     * @return ID de la empresa
     */
    public int getIdEmpresa() {
        return idEmpresa;
    }

    /**
     * Establece el ID de la empresa.
     * @param idEmpresa ID de la empresa
     */
    public void setIdEmpresa(int idEmpresa) {
        this.idEmpresa = idEmpresa;
    }

    /**
     * Obtiene el nombre completo del usuario.
     * @return Nombre del usuario
     */
    public String getNombreUsuario() {
        return nombreUsuario;
    }

    /**
     * Establece el nombre del usuario.
     * @param nombreUsuario Nombre completo
     */
    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    /**
     * Obtiene el email del usuario.
     * @return Email usado para login
     */
    public String getEmail() {
        return email;
    }

    /**
     * Establece el email del usuario.
     * @param email Email único en el sistema
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Obtiene la contraseña del usuario.
     * @return Contraseña (actualmente en texto plano)
     */
    public String getContrasena() {
        return contrasena;
    }

    /**
     * Establece la contraseña del usuario.
     * @param contrasena Contraseña
     */
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    /**
     * Obtiene el rol del usuario.
     * @return 'admin' o 'empleado'
     */
    public String getRol() {
        return rol;
    }

    /**
     * Establece el rol del usuario.
     * @param rol 'admin' o 'empleado'
     */
    public void setRol(String rol) {
        this.rol = rol;
    }

    /**
     * Verifica si el usuario está activo.
     * @return true si está activo, false si está inactivo
     */
    public boolean isActivo() {
        return activo;
    }

    /**
     * Establece el estado del usuario.
     * @param activo true para activar, false para desactivar
     */
    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    /**
     * Obtiene la fecha de registro del usuario.
     * @return Fecha y hora de registro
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

    // Métodos auxiliares de lógica de negocio

    /**
     * Verifica si el usuario tiene rol de administrador.
     * Método auxiliar para validaciones de permisos.
     *
     * @return true si es admin, false si no
     */
    public boolean esAdmin() {
        return "admin".equalsIgnoreCase(this.rol);
    }

    /**
     * Verifica si el usuario tiene rol de empleado.
     * Método auxiliar para validaciones de permisos.
     *
     * @return true si es empleado, false si no
     */
    public boolean esEmpleado() {
        return "empleado".equalsIgnoreCase(this.rol);
    }

    /**
     * Verifica si el usuario puede iniciar sesión.
     * Solo usuarios activos pueden hacer login.
     *
     * @return true si puede hacer login, false si no
     */
    public boolean puedeIniciarSesion() {
        return this.activo;
    }

    /**
     * Convierte el objeto Usuario a una cadena de texto legible.
     * NO muestra la contraseña por seguridad.
     * Útil para depuración y logs del sistema.
     *
     * @return Representación en texto del objeto Usuario
     */
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String fechaFormateada = (fechaRegistro != null)
                ? fechaRegistro.format(formatter)
                : "No registrada";

        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", idEmpresa=" + idEmpresa +
                ", nombreUsuario='" + nombreUsuario + '\'' +
                ", email='" + email + '\'' +
                ", rol='" + rol + '\'' +
                ", activo=" + activo +
                ", fechaRegistro=" + fechaFormateada +
                '}';
    }

    /**
     * Método principal para pruebas de la clase.
     * Crea instancias y prueba los métodos auxiliares.
     *
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        System.out.println("PRUEBA DE LA CLASE Usuario");
        System.out.println("==========================================\n");

        // Prueba 1: Constructor vacío
        System.out.println("1. CONSTRUCTOR VACIO:");
        Usuario usuario1 = new Usuario();
        usuario1.setIdUsuario(1);
        usuario1.setIdEmpresa(1);
        usuario1.setNombreUsuario("Carlos Pérez");
        usuario1.setEmail("carlos@empresa.com");
        usuario1.setContrasena("pass123");
        usuario1.setRol("empleado");
        usuario1.setFechaRegistro(LocalDateTime.now());
        System.out.println("  " + usuario1);

        // Prueba 2: Constructor con parámetros
        System.out.println("\n2. CONSTRUCTOR CON PARAMETROS:");
        Usuario usuario2 = new Usuario(
                1,
                "María González",
                "maria@empresa.com",
                "admin456",
                "admin"
        );
        usuario2.setIdUsuario(2);
        usuario2.setFechaRegistro(LocalDateTime.now());
        System.out.println("  " + usuario2);

        // Prueba 3: Métodos auxiliares
        System.out.println("\n3. METODOS AUXILIARES:");
        System.out.println("  Carlos es admin: " + usuario1.esAdmin());
        System.out.println("  Carlos es empleado: " + usuario1.esEmpleado());
        System.out.println("  Carlos puede iniciar sesion: " + usuario1.puedeIniciarSesion());

        System.out.println("\n  Maria es admin: " + usuario2.esAdmin());
        System.out.println("  Maria es empleado: " + usuario2.esEmpleado());
        System.out.println("  Maria puede iniciar sesion: " + usuario2.puedeIniciarSesion());

        // Prueba 4: Desactivar usuario
        System.out.println("\n4. CAMBIO DE ESTADO:");
        System.out.println("  Antes - Carlos activo: " + usuario1.isActivo());
        usuario1.setActivo(false);
        System.out.println("  Despues - Carlos activo: " + usuario1.isActivo());
        System.out.println("  Puede iniciar sesion: " + usuario1.puedeIniciarSesion());

        System.out.println("\nCLASE Usuario FUNCIONANDO CORRECTAMENTE");
    }
}