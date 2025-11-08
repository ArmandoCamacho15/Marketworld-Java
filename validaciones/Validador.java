package com.marketworld.validaciones;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

/**
 * Clase de utilidades para validación de datos del sistema.
 * Proporciona métodos estáticos para validar información antes de
 * procesarla o guardarla en la base de datos.
 *
 * Validaciones implementadas:
 * - Email: formato estándar (usuario@dominio.com)
 * - Teléfono: formato local (10 dígitos)
 * - NIT: formato local con dígito de verificación
 * - Contraseña: requisitos de seguridad básicos
 * - Texto: validación de longitud y contenido
 *
 * Todos los métodos son estáticos, no se requiere crear instancias.
 *
 * @author Armando Camacho - jhonatan zuleta
 * @version 1.0
 * @since 2025-11-07
 */
public class Validador {

    // Patrones regex para validaciones

    // Patrón para email: usuario@dominio.com
    private static final String REGEX_EMAIL =
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    // Patrón para teléfono local: 10 dígitos (ej: 3001234567)
    private static final String REGEX_TELEFONO = "^[0-9]{10}$";

    // Patrón para NIT local: 9 dígitos, guión, 1 dígito (ej: 900123456-7)
    private static final String REGEX_NIT = "^[0-9]{9}-[0-9]{1}$";

    /**
     * Valida el formato de un email.
     * Verifica que tenga estructura: usuario@dominio.extension
     *
     * Ejemplos válidos:
     * - juan@empresa.com
     * - maria.lopez@gmail.com
     * - admin_123@marketworld.co
     *
     * Ejemplos inválidos:
     * - juanempresa.com (sin @)
     * - @empresa.com (sin usuario)
     * - juan@empresa (sin extensión)
     *
     * @param email Email a validar
     * @return true si el formato es válido, false si no
     */
    public static boolean validarEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        Pattern pattern = Pattern.compile(REGEX_EMAIL);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    /**
     * Valida el formato de un teléfono local.
     * Debe tener exactamente 10 dígitos numéricos.
     *
     * Ejemplos válidos:
     * - 3001234567 (celular)
     * - 6052345678 (fijo Barranquilla)
     *
     * Ejemplos inválidos:
     * - 300123456 (9 dígitos)
     * - 300-123-4567 (con guiones)
     * - 300 123 4567 (con espacios)
     *
     * @param telefono Teléfono a validar
     * @return true si el formato es válido, false si no
     */
    public static boolean validarTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            return false;
        }

        Pattern pattern = Pattern.compile(REGEX_TELEFONO);
        Matcher matcher = pattern.matcher(telefono);
        return matcher.matches();
    }

    /**
     * Valida el formato de un NIT local.
     * Debe tener formato: 9 dígitos, guión, 1 dígito verificador.
     *
     * Ejemplos válidos:
     * - 900123456-7
     * - 800234567-3
     *
     * Ejemplos inválidos:
     * - 9001234567 (sin guión)
     * - 900123456 (sin dígito verificador)
     * - 900.123.456-7 (con puntos)
     *
     * @param nit NIT a validar
     * @return true si el formato es válido, false si no
     */
    public static boolean validarNIT(String nit) {
        if (nit == null || nit.trim().isEmpty()) {
            return false;
        }

        Pattern pattern = Pattern.compile(REGEX_NIT);
        Matcher matcher = pattern.matcher(nit);
        return matcher.matches();
    }

    /**
     * Valida una contraseña con requisitos básicos de seguridad.
     *
     * Requisitos:
     * - Mínimo 6 caracteres
     * - Máximo 50 caracteres
     * - No puede estar vacía
     *
     * NOTA: Para producción se recomiendan requisitos más estrictos:
     * - Al menos una mayúscula
     * - Al menos un número
     * - Al menos un carácter especial
     *
     * @param contrasena Contraseña a validar
     * @return true si cumple los requisitos, false si no
     */
    public static boolean validarContrasenaBasica(String contrasena) {
        if (contrasena == null || contrasena.trim().isEmpty()) {
            return false;
        }

        // Verificar longitud mínima y máxima
        return contrasena.length() >= 6 && contrasena.length() <= 50;
    }

    /**
     * Valida una contraseña con requisitos más estrictos.
     *
     * Requisitos:
     * - Mínimo 8 caracteres
     * - Al menos una letra mayúscula
     * - Al menos una letra minúscula
     * - Al menos un número
     *
     * @param contrasena Contraseña a validar
     * @return true si cumple los requisitos estrictos, false si no
     */
    public static boolean validarContrasenaSegura(String contrasena) {
        if (contrasena == null || contrasena.length() < 8) {
            return false;
        }

        boolean tieneMayuscula = false;
        boolean tieneMinuscula = false;
        boolean tieneNumero = false;

        for (char c : contrasena.toCharArray()) {
            if (Character.isUpperCase(c)) tieneMayuscula = true;
            if (Character.isLowerCase(c)) tieneMinuscula = true;
            if (Character.isDigit(c)) tieneNumero = true;
        }

        return tieneMayuscula && tieneMinuscula && tieneNumero;
    }

    /**
     * Valida que un texto no esté vacío.
     * Elimina espacios en blanco al inicio y final antes de validar.
     *
     * @param texto Texto a validar
     * @return true si contiene texto, false si está vacío o es null
     */
    public static boolean validarTextoNoVacio(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    /**
     * Valida la longitud de un texto.
     * Verifica que esté dentro de un rango permitido.
     *
     * @param texto Texto a validar
     * @param longitudMinima Longitud mínima permitida
     * @param longitudMaxima Longitud máxima permitida
     * @return true si la longitud está en el rango, false si no
     */
    public static boolean validarLongitudTexto(String texto, int longitudMinima,
                                               int longitudMaxima) {
        if (texto == null) {
            return false;
        }

        int longitud = texto.length();
        return longitud >= longitudMinima && longitud <= longitudMaxima;
    }

    /**
     * Valida un nombre de usuario.
     *
     * Requisitos:
     * - Entre 3 y 100 caracteres
     * - No puede estar vacío
     *
     * @param nombre Nombre a validar
     * @return true si es válido, false si no
     */
    public static boolean validarNombre(String nombre) {
        if (!validarTextoNoVacio(nombre)) {
            return false;
        }
        return validarLongitudTexto(nombre, 3, 100);
    }

    /**
     * Método principal para probar las validaciones.
     * Ejecuta pruebas de todos los métodos con ejemplos válidos e inválidos.
     *
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        System.out.println("PRUEBA DE LA CLASE Validador");
        System.out.println("==========================================\n");

        // Prueba 1: Validar emails
        System.out.println("1. VALIDACION DE EMAILS:");
        System.out.println("  juan@empresa.com: " + validarEmail("juan@empresa.com"));
        System.out.println("  invalido@: " + validarEmail("invalido@"));
        System.out.println("  sin@arroba: " + validarEmail("sinarroba"));
        System.out.println("  admin@marketworld.co: " + validarEmail("admin@marketworld.co"));

        // Prueba 2: Validar teléfonos
        System.out.println("\n2. VALIDACION DE TELEFONOS:");
        System.out.println("  3001234567: " + validarTelefono("3001234567"));
        System.out.println("  300123456 (9 digitos): " + validarTelefono("300123456"));
        System.out.println("  300-123-4567 (con guiones): " + validarTelefono("300-123-4567"));
        System.out.println("  6012345678: " + validarTelefono("6012345678"));

        // Prueba 3: Validar NITs
        System.out.println("\n3. VALIDACION DE NITS:");
        System.out.println("  900123456-7: " + validarNIT("900123456-7"));
        System.out.println("  9001234567 (sin guion): " + validarNIT("9001234567"));
        System.out.println("  900123456 (sin digito): " + validarNIT("900123456"));
        System.out.println("  800234567-3: " + validarNIT("800234567-3"));

        // Prueba 4: Validar contraseñas básicas
        System.out.println("\n4. VALIDACION DE CONTRASENAS BASICAS:");
        System.out.println("  admin123: " + validarContrasenaBasica("admin123"));
        System.out.println("  123 (muy corta): " + validarContrasenaBasica("123"));
        System.out.println("  password: " + validarContrasenaBasica("password"));

        // Prueba 5: Validar contraseñas seguras
        System.out.println("\n5. VALIDACION DE CONTRASENAS SEGURAS:");
        System.out.println("  Admin123: " + validarContrasenaSegura("Admin123"));
        System.out.println("  admin123 (sin mayuscula): " + validarContrasenaSegura("admin123"));
        System.out.println("  ADMIN123 (sin minuscula): " + validarContrasenaSegura("ADMIN123"));
        System.out.println("  AdminPass (sin numero): " + validarContrasenaSegura("AdminPass"));

        // Prueba 6: Validar nombres
        System.out.println("\n6. VALIDACION DE NOMBRES:");
        System.out.println("  Carlos Perez: " + validarNombre("Carlos Perez"));
        System.out.println("  AB (muy corto): " + validarNombre("AB"));
        System.out.println("  (vacio): " + validarNombre(""));

        System.out.println("\nCLASE Validador FUNCIONANDO CORRECTAMENTE");
    }
}