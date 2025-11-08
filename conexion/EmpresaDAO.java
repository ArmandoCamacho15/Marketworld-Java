package com.marketworld.conexion;

import com.marketworld.modelos.Empresa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase DAO para gestionar operaciones CRUD de la entidad Empresa.
 * Implementa el patrón Data Access Object para separar la lógica
 * de negocio de la lógica de acceso a datos.
 *
 * Operaciones disponibles:
 * - Registrar nueva empresa
 * - Buscar por ID o NIT
 * - Listar todas las empresas
 * - Actualizar información
 * - Eliminar empresa
 * - Contar registros
 *
 * @author Armando Camacho - jhonatan zuleta
 * @version 1.0
 * @since 2025-11-06
 */
public class EmpresaDAO {

    // Consultas SQL parametrizadas para operaciones CRUD
    private static final String SQL_INSERT =
            "INSERT INTO empresas (nit, nombre_empresa, direccion, telefono, email) " +
                    "VALUES (?, ?, ?, ?, ?)";

    private static final String SQL_SELECT_ALL =
            "SELECT * FROM empresas ORDER BY fecha_registro DESC";

    private static final String SQL_SELECT_BY_ID =
            "SELECT * FROM empresas WHERE id_empresa = ?";

    private static final String SQL_SELECT_BY_NIT =
            "SELECT * FROM empresas WHERE nit = ?";

    private static final String SQL_UPDATE =
            "UPDATE empresas SET nit = ?, nombre_empresa = ?, direccion = ?, " +
                    "telefono = ?, email = ? WHERE id_empresa = ?";

    private static final String SQL_DELETE =
            "DELETE FROM empresas WHERE id_empresa = ?";

    private static final String SQL_COUNT =
            "SELECT COUNT(*) as total FROM empresas";

    /**
     * Registra una nueva empresa en la base de datos.
     * Utiliza PreparedStatement para prevenir inyección SQL.
     * Si el registro es exitoso, obtiene el ID generado automáticamente
     * y lo asigna al objeto empresa.
     *
     * @param empresa Objeto Empresa con los datos a registrar (el ID será asignado)
     * @return true si el registro fue exitoso, false si ocurrió un error
     */
    public boolean registrar(Empresa empresa) {
        Connection conexion = null;
        PreparedStatement statement = null;
        ResultSet generatedKeys = null;

        try {
            // Paso 1: Obtener conexión a la base de datos
            conexion = ConexionDB.getConexion();

            // Paso 2: Preparar statement con opción de retornar claves generadas
            statement = conexion.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS);

            // Paso 3: Asignar valores a los parámetros (? en la consulta)
            statement.setString(1, empresa.getNit());
            statement.setString(2, empresa.getNombreEmpresa());
            statement.setString(3, empresa.getDireccion());
            statement.setString(4, empresa.getTelefono());
            statement.setString(5, empresa.getEmail());

            // Paso 4: Ejecutar la inserción
            int filasAfectadas = statement.executeUpdate();

            // Paso 5: Si se insertó correctamente, obtener el ID generado
            if (filasAfectadas > 0) {
                generatedKeys = statement.getGeneratedKeys();
                if (generatedKeys.next()) {
                    empresa.setIdEmpresa(generatedKeys.getInt(1));
                }
                return true;
            }

            return false;

        } catch (SQLException e) {
            System.err.println("Error al registrar empresa: " + e.getMessage());
            return false;
        } finally {
            // Paso 6: Cerrar recursos en orden inverso a su apertura
            ConexionDB.cerrar(generatedKeys);
            ConexionDB.cerrar(statement);
            ConexionDB.cerrar(conexion);
        }
    }

    /**
     * Busca una empresa por su ID en la base de datos.
     *
     * @param idEmpresa ID único de la empresa a buscar
     * @return Objeto Empresa si se encuentra, null si no existe
     */
    public Empresa buscarPorId(int idEmpresa) {
        Connection conexion = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        Empresa empresa = null;

        try {
            conexion = ConexionDB.getConexion();
            statement = conexion.prepareStatement(SQL_SELECT_BY_ID);
            statement.setInt(1, idEmpresa);

            resultSet = statement.executeQuery();

            // Si se encuentra un registro, mapearlo a objeto Empresa
            if (resultSet.next()) {
                empresa = mapearEmpresa(resultSet);
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar empresa por ID: " + e.getMessage());
        } finally {
            ConexionDB.cerrar(resultSet);
            ConexionDB.cerrar(statement);
            ConexionDB.cerrar(conexion);
        }

        return empresa;
    }

    /**
     * Busca una empresa por su NIT (Número de Identificación Tributaria).
     * Útil para validar que no exista un NIT duplicado antes de registrar.
     *
     * @param nit NIT de la empresa a buscar
     * @return Objeto Empresa si se encuentra, null si no existe
     */
    public Empresa buscarPorNIT(String nit) {
        Connection conexion = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        Empresa empresa = null;

        try {
            conexion = ConexionDB.getConexion();
            statement = conexion.prepareStatement(SQL_SELECT_BY_NIT);
            statement.setString(1, nit);

            resultSet = statement.executeQuery();

            if (resultSet.next()) {
                empresa = mapearEmpresa(resultSet);
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar empresa por NIT: " + e.getMessage());
        } finally {
            ConexionDB.cerrar(resultSet);
            ConexionDB.cerrar(statement);
            ConexionDB.cerrar(conexion);
        }

        return empresa;
    }

    /**
     * Lista todas las empresas registradas en el sistema.
     * Los resultados se ordenan por fecha de registro descendente
     * (las más recientes primero).
     *
     * @return Lista de objetos Empresa (puede estar vacía si no hay registros)
     */
    public List<Empresa> listarTodas() {
        Connection conexion = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        List<Empresa> empresas = new ArrayList<>();

        try {
            conexion = ConexionDB.getConexion();
            statement = conexion.prepareStatement(SQL_SELECT_ALL);
            resultSet = statement.executeQuery();

            // Recorrer todos los registros y agregarlos a la lista
            while (resultSet.next()) {
                empresas.add(mapearEmpresa(resultSet));
            }

        } catch (SQLException e) {
            System.err.println("Error al listar empresas: " + e.getMessage());
        } finally {
            ConexionDB.cerrar(resultSet);
            ConexionDB.cerrar(statement);
            ConexionDB.cerrar(conexion);
        }

        return empresas;
    }

    /**
     * Actualiza los datos de una empresa existente.
     * El ID de la empresa no se modifica, solo sus atributos.
     *
     * @param empresa Objeto Empresa con los datos actualizados (debe tener ID válido)
     * @return true si se actualizó correctamente, false si ocurrió un error
     */
    public boolean actualizar(Empresa empresa) {
        Connection conexion = null;
        PreparedStatement statement = null;

        try {
            conexion = ConexionDB.getConexion();
            statement = conexion.prepareStatement(SQL_UPDATE);

            // Asignar nuevos valores
            statement.setString(1, empresa.getNit());
            statement.setString(2, empresa.getNombreEmpresa());
            statement.setString(3, empresa.getDireccion());
            statement.setString(4, empresa.getTelefono());
            statement.setString(5, empresa.getEmail());
            statement.setInt(6, empresa.getIdEmpresa());

            int filasAfectadas = statement.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar empresa: " + e.getMessage());
            return false;
        } finally {
            ConexionDB.cerrar(statement);
            ConexionDB.cerrar(conexion);
        }
    }

    /**
     * Elimina una empresa de la base de datos.
     * ADVERTENCIA: Esta operación también eliminará todos los usuarios
     * asociados debido a la restricción CASCADE de la base de datos.
     *
     * @param idEmpresa ID de la empresa a eliminar
     * @return true si se eliminó correctamente, false si ocurrió un error
     */
    public boolean eliminar(int idEmpresa) {
        Connection conexion = null;
        PreparedStatement statement = null;

        try {
            conexion = ConexionDB.getConexion();
            statement = conexion.prepareStatement(SQL_DELETE);
            statement.setInt(1, idEmpresa);

            int filasAfectadas = statement.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar empresa: " + e.getMessage());
            return false;
        } finally {
            ConexionDB.cerrar(statement);
            ConexionDB.cerrar(conexion);
        }
    }

    /**
     * Cuenta el número total de empresas registradas.
     *
     * @return Cantidad de empresas en la base de datos
     */
    public int contarEmpresas() {
        Connection conexion = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        int total = 0;

        try {
            conexion = ConexionDB.getConexion();
            statement = conexion.prepareStatement(SQL_COUNT);
            resultSet = statement.executeQuery();

            if (resultSet.next()) {
                total = resultSet.getInt("total");
            }

        } catch (SQLException e) {
            System.err.println("Error al contar empresas: " + e.getMessage());
        } finally {
            ConexionDB.cerrar(resultSet);
            ConexionDB.cerrar(statement);
            ConexionDB.cerrar(conexion);
        }

        return total;
    }

    /**
     * Método auxiliar privado para mapear un ResultSet a un objeto Empresa.
     * Convierte los datos de una fila de la base de datos en un objeto Java.
     *
     * @param rs ResultSet con los datos de la empresa (debe estar posicionado en un registro)
     * @return Objeto Empresa con los datos mapeados
     * @throws SQLException Si hay error al leer los datos del ResultSet
     */
    private Empresa mapearEmpresa(ResultSet rs) throws SQLException {
        Empresa empresa = new Empresa();
        empresa.setIdEmpresa(rs.getInt("id_empresa"));
        empresa.setNit(rs.getString("nit"));
        empresa.setNombreEmpresa(rs.getString("nombre_empresa"));
        empresa.setDireccion(rs.getString("direccion"));
        empresa.setTelefono(rs.getString("telefono"));
        empresa.setEmail(rs.getString("email"));

        // Convertir Timestamp de SQL a LocalDateTime de Java
        Timestamp timestamp = rs.getTimestamp("fecha_registro");
        if (timestamp != null) {
            empresa.setFechaRegistro(timestamp.toLocalDateTime());
        }

        return empresa;
    }

    /**
     * Método principal para probar las operaciones del DAO.
     * Ejecuta pruebas de las funciones principales: listar, buscar y contar.
     *
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        System.out.println("PRUEBA DE LA CLASE EmpresaDAO");
        System.out.println("==========================================\n");

        EmpresaDAO empresaDAO = new EmpresaDAO();

        // PRUEBA 1: Listar todas las empresas
        System.out.println("1. LISTAR TODAS LAS EMPRESAS:");
        List<Empresa> empresas = empresaDAO.listarTodas();
        System.out.println("Total de empresas: " + empresas.size());
        for (Empresa e : empresas) {
            System.out.println("  - " + e.getNombreEmpresa() + " (NIT: " + e.getNit() + ")");
        }

        // PRUEBA 2: Buscar empresa por NIT
        System.out.println("\n2. BUSCAR EMPRESA POR NIT (900123456-7):");
        Empresa empresaBuscada = empresaDAO.buscarPorNIT("900123456-7");
        if (empresaBuscada != null) {
            System.out.println("  Empresa encontrada:");
            System.out.println("  " + empresaBuscada);
        } else {
            System.out.println("  Empresa no encontrada");
        }

        // PRUEBA 3: Contar empresas
        System.out.println("\n3. CONTAR EMPRESAS:");
        int total = empresaDAO.contarEmpresas();
        System.out.println("  Total: " + total + " empresa(s)");

        System.out.println("\nCLASE EmpresaDAO FUNCIONANDO CORRECTAMENTE");
    }
}