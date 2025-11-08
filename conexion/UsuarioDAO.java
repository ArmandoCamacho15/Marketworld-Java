package com.marketworld.conexion;

import com.marketworld.modelos.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase DAO para gestionar operaciones CRUD de la entidad Usuario.
 * Implementa el patrón Data Access Object y maneja la lógica de
 * autenticación y autorización del sistema.
 *
 * Funcionalidades principales:
 * - Autenticación de usuarios (login)
 * - Registro de nuevos usuarios
 * - Búsqueda por ID, email o empresa
 * - Actualización de información
 * - Gestión de estados (activo/inactivo)
 * - Eliminación de usuarios
 * - Conteo de registros
 *
 * Relaciones:
 * - Cada usuario pertenece a una empresa (clave foránea id_empresa)
 * - Un usuario puede tener rol de 'admin' o 'empleado'
 *
 * @author Armando Camacho - jhonatan zuleta
 * @version 1.0
 * @since 2025-11-06
 */
public class UsuarioDAO {

    // Consultas SQL parametrizadas para operaciones CRUD
    private static final String SQL_INSERT =
            "INSERT INTO usuarios (id_empresa, nombre_usuario, email, contrasena, rol) " +
                    "VALUES (?, ?, ?, ?, ?)";

    private static final String SQL_SELECT_ALL =
            "SELECT * FROM usuarios ORDER BY fecha_registro DESC";

    private static final String SQL_SELECT_BY_ID =
            "SELECT * FROM usuarios WHERE id_usuario = ?";

    private static final String SQL_SELECT_BY_EMAIL =
            "SELECT * FROM usuarios WHERE email = ?";

    private static final String SQL_SELECT_BY_EMPRESA =
            "SELECT * FROM usuarios WHERE id_empresa = ? ORDER BY fecha_registro DESC";

    // Consulta para autenticación: valida email, contraseña y que esté activo
    private static final String SQL_AUTENTICAR =
            "SELECT * FROM usuarios WHERE email = ? AND contrasena = ? AND activo = 1";

    private static final String SQL_UPDATE =
            "UPDATE usuarios SET id_empresa = ?, nombre_usuario = ?, email = ?, " +
                    "contrasena = ?, rol = ?, activo = ? WHERE id_usuario = ?";

    private static final String SQL_DELETE =
            "DELETE FROM usuarios WHERE id_usuario = ?";

    private static final String SQL_CAMBIAR_ESTADO =
            "UPDATE usuarios SET activo = ? WHERE id_usuario = ?";

    private static final String SQL_COUNT =
            "SELECT COUNT(*) as total FROM usuarios";

    private static final String SQL_COUNT_BY_EMPRESA =
            "SELECT COUNT(*) as total FROM usuarios WHERE id_empresa = ?";

    /**
     * Registra un nuevo usuario en la base de datos.
     * Por defecto, el usuario se crea con estado activo = true.
     * Utiliza PreparedStatement para prevenir inyección SQL.
     *
     * @param usuario Objeto Usuario con los datos a registrar (ID será asignado automáticamente)
     * @return true si el registro fue exitoso, false si ocurrió un error
     */
    public boolean registrar(Usuario usuario) {
        Connection conexion = null;
        PreparedStatement statement = null;
        ResultSet generatedKeys = null;

        try {
            // Paso 1: Obtener conexión
            conexion = ConexionDB.getConexion();

            // Paso 2: Preparar statement con retorno de claves generadas
            statement = conexion.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS);

            // Paso 3: Asignar valores a los parámetros
            statement.setInt(1, usuario.getIdEmpresa());
            statement.setString(2, usuario.getNombreUsuario());
            statement.setString(3, usuario.getEmail());
            statement.setString(4, usuario.getContrasena());
            statement.setString(5, usuario.getRol());

            // Paso 4: Ejecutar inserción
            int filasAfectadas = statement.executeUpdate();

            // Paso 5: Obtener ID generado y asignarlo al objeto
            if (filasAfectadas > 0) {
                generatedKeys = statement.getGeneratedKeys();
                if (generatedKeys.next()) {
                    usuario.setIdUsuario(generatedKeys.getInt(1));
                }
                return true;
            }

            return false;

        } catch (SQLException e) {
            System.err.println("Error al registrar usuario: " + e.getMessage());
            return false;
        } finally {
            // Cerrar recursos en orden inverso
            ConexionDB.cerrar(generatedKeys);
            ConexionDB.cerrar(statement);
            ConexionDB.cerrar(conexion);
        }
    }

    /**
     * Autentica un usuario verificando email y contraseña.
     * Este método es utilizado para el sistema de login.
     * Solo autentica usuarios con estado activo = true.
     *
     * @param email Email del usuario registrado
     * @param contrasena Contraseña en texto plano
     * @return Objeto Usuario si las credenciales son correctas, null si son inválidas o el usuario está inactivo
     */
    public Usuario autenticar(String email, String contrasena) {
        Connection conexion = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        Usuario usuario = null;

        try {
            conexion = ConexionDB.getConexion();
            statement = conexion.prepareStatement(SQL_AUTENTICAR);
            statement.setString(1, email);
            statement.setString(2, contrasena);

            resultSet = statement.executeQuery();

            // Si encuentra un registro, mapear a objeto Usuario
            if (resultSet.next()) {
                usuario = mapearUsuario(resultSet);
            }

        } catch (SQLException e) {
            System.err.println("Error al autenticar usuario: " + e.getMessage());
        } finally {
            ConexionDB.cerrar(resultSet);
            ConexionDB.cerrar(statement);
            ConexionDB.cerrar(conexion);
        }

        return usuario;
    }

    /**
     * Busca un usuario por su ID único.
     *
     * @param idUsuario ID del usuario a buscar
     * @return Objeto Usuario si existe, null si no se encuentra
     */
    public Usuario buscarPorId(int idUsuario) {
        Connection conexion = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        Usuario usuario = null;

        try {
            conexion = ConexionDB.getConexion();
            statement = conexion.prepareStatement(SQL_SELECT_BY_ID);
            statement.setInt(1, idUsuario);

            resultSet = statement.executeQuery();

            if (resultSet.next()) {
                usuario = mapearUsuario(resultSet);
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar usuario por ID: " + e.getMessage());
        } finally {
            ConexionDB.cerrar(resultSet);
            ConexionDB.cerrar(statement);
            ConexionDB.cerrar(conexion);
        }

        return usuario;
    }

    /**
     * Busca un usuario por su email.
     * Útil para validar que un email no esté duplicado antes de registrar.
     * También se usa para recuperar información del usuario en el login.
     *
     * @param email Email del usuario a buscar
     * @return Objeto Usuario si existe, null si no se encuentra
     */
    public Usuario buscarPorEmail(String email) {
        Connection conexion = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        Usuario usuario = null;

        try {
            conexion = ConexionDB.getConexion();
            statement = conexion.prepareStatement(SQL_SELECT_BY_EMAIL);
            statement.setString(1, email);

            resultSet = statement.executeQuery();

            if (resultSet.next()) {
                usuario = mapearUsuario(resultSet);
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar usuario por email: " + e.getMessage());
        } finally {
            ConexionDB.cerrar(resultSet);
            ConexionDB.cerrar(statement);
            ConexionDB.cerrar(conexion);
        }

        return usuario;
    }

    /**
     * Lista todos los usuarios de una empresa específica.
     * Los resultados se ordenan por fecha de registro descendente.
     * Útil para que un admin vea todos los usuarios de su empresa.
     *
     * @param idEmpresa ID de la empresa
     * @return Lista de usuarios de la empresa (puede estar vacía)
     */
    public List<Usuario> listarPorEmpresa(int idEmpresa) {
        Connection conexion = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        List<Usuario> usuarios = new ArrayList<>();

        try {
            conexion = ConexionDB.getConexion();
            statement = conexion.prepareStatement(SQL_SELECT_BY_EMPRESA);
            statement.setInt(1, idEmpresa);

            resultSet = statement.executeQuery();

            // Agregar todos los registros encontrados a la lista
            while (resultSet.next()) {
                usuarios.add(mapearUsuario(resultSet));
            }

        } catch (SQLException e) {
            System.err.println("Error al listar usuarios por empresa: " + e.getMessage());
        } finally {
            ConexionDB.cerrar(resultSet);
            ConexionDB.cerrar(statement);
            ConexionDB.cerrar(conexion);
        }

        return usuarios;
    }

    /**
     * Lista todos los usuarios del sistema.
     * Método útil para un superadministrador.
     * Los resultados se ordenan por fecha de registro descendente.
     *
     * @return Lista de todos los usuarios (puede estar vacía)
     */
    public List<Usuario> listarTodos() {
        Connection conexion = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        List<Usuario> usuarios = new ArrayList<>();

        try {
            conexion = ConexionDB.getConexion();
            statement = conexion.prepareStatement(SQL_SELECT_ALL);
            resultSet = statement.executeQuery();

            while (resultSet.next()) {
                usuarios.add(mapearUsuario(resultSet));
            }

        } catch (SQLException e) {
            System.err.println("Error al listar usuarios: " + e.getMessage());
        } finally {
            ConexionDB.cerrar(resultSet);
            ConexionDB.cerrar(statement);
            ConexionDB.cerrar(conexion);
        }

        return usuarios;
    }

    /**
     * Actualiza todos los datos de un usuario existente.
     * Permite cambiar empresa, nombre, email, contraseña, rol y estado.
     *
     * @param usuario Objeto Usuario con los datos actualizados (debe tener ID válido)
     * @return true si se actualizó correctamente, false si hubo error
     */
    public boolean actualizar(Usuario usuario) {
        Connection conexion = null;
        PreparedStatement statement = null;

        try {
            conexion = ConexionDB.getConexion();
            statement = conexion.prepareStatement(SQL_UPDATE);

            // Asignar todos los nuevos valores
            statement.setInt(1, usuario.getIdEmpresa());
            statement.setString(2, usuario.getNombreUsuario());
            statement.setString(3, usuario.getEmail());
            statement.setString(4, usuario.getContrasena());
            statement.setString(5, usuario.getRol());
            statement.setBoolean(6, usuario.isActivo());
            statement.setInt(7, usuario.getIdUsuario());

            int filasAfectadas = statement.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar usuario: " + e.getMessage());
            return false;
        } finally {
            ConexionDB.cerrar(statement);
            ConexionDB.cerrar(conexion);
        }
    }

    /**
     * Cambia el estado de un usuario (activo/inactivo).
     * Método más eficiente que actualizar() cuando solo se necesita
     * activar o desactivar un usuario.
     * Usuario inactivo = no puede hacer login.
     *
     * @param idUsuario ID del usuario a modificar
     * @param activo true para activar, false para desactivar
     * @return true si se cambió el estado, false si hubo error
     */
    public boolean cambiarEstado(int idUsuario, boolean activo) {
        Connection conexion = null;
        PreparedStatement statement = null;

        try {
            conexion = ConexionDB.getConexion();
            statement = conexion.prepareStatement(SQL_CAMBIAR_ESTADO);
            statement.setBoolean(1, activo);
            statement.setInt(2, idUsuario);

            int filasAfectadas = statement.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al cambiar estado del usuario: " + e.getMessage());
            return false;
        } finally {
            ConexionDB.cerrar(statement);
            ConexionDB.cerrar(conexion);
        }
    }

    /**
     * Elimina un usuario de la base de datos de forma permanente.
     * ADVERTENCIA: Esta operación no se puede deshacer.
     * Alternativa recomendada: usar cambiarEstado(id, false) en lugar de eliminar.
     *
     * @param idUsuario ID del usuario a eliminar
     * @return true si se eliminó correctamente, false si hubo error
     */
    public boolean eliminar(int idUsuario) {
        Connection conexion = null;
        PreparedStatement statement = null;

        try {
            conexion = ConexionDB.getConexion();
            statement = conexion.prepareStatement(SQL_DELETE);
            statement.setInt(1, idUsuario);

            int filasAfectadas = statement.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        } finally {
            ConexionDB.cerrar(statement);
            ConexionDB.cerrar(conexion);
        }
    }

    /**
     * Cuenta el número total de usuarios en el sistema.
     * Incluye usuarios activos e inactivos.
     *
     * @return Cantidad total de usuarios
     */
    public int contarUsuarios() {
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
            System.err.println("Error al contar usuarios: " + e.getMessage());
        } finally {
            ConexionDB.cerrar(resultSet);
            ConexionDB.cerrar(statement);
            ConexionDB.cerrar(conexion);
        }

        return total;
    }

    /**
     * Cuenta los usuarios de una empresa específica.
     * Útil para estadísticas y límites de usuarios por empresa.
     *
     * @param idEmpresa ID de la empresa
     * @return Cantidad de usuarios de esa empresa
     */
    public int contarUsuariosPorEmpresa(int idEmpresa) {
        Connection conexion = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        int total = 0;

        try {
            conexion = ConexionDB.getConexion();
            statement = conexion.prepareStatement(SQL_COUNT_BY_EMPRESA);
            statement.setInt(1, idEmpresa);
            resultSet = statement.executeQuery();

            if (resultSet.next()) {
                total = resultSet.getInt("total");
            }

        } catch (SQLException e) {
            System.err.println("Error al contar usuarios por empresa: " + e.getMessage());
        } finally {
            ConexionDB.cerrar(resultSet);
            ConexionDB.cerrar(statement);
            ConexionDB.cerrar(conexion);
        }

        return total;
    }

    /**
     * Método auxiliar privado para mapear un ResultSet a un objeto Usuario.
     * Convierte una fila de la base de datos en un objeto Java.
     * Este método solo se usa internamente en esta clase.
     *
     * @param rs ResultSet posicionado en un registro válido
     * @return Objeto Usuario con los datos mapeados
     * @throws SQLException Si hay error al leer columnas del ResultSet
     */
    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(rs.getInt("id_usuario"));
        usuario.setIdEmpresa(rs.getInt("id_empresa"));
        usuario.setNombreUsuario(rs.getString("nombre_usuario"));
        usuario.setEmail(rs.getString("email"));
        usuario.setContrasena(rs.getString("contrasena"));
        usuario.setRol(rs.getString("rol"));
        usuario.setActivo(rs.getBoolean("activo"));

        // Convertir Timestamp de SQL a LocalDateTime de Java
        Timestamp timestamp = rs.getTimestamp("fecha_registro");
        if (timestamp != null) {
            usuario.setFechaRegistro(timestamp.toLocalDateTime());
        }

        return usuario;
    }

    /**
     * Método principal para probar las operaciones del DAO.
     * Ejecuta pruebas de: listar, autenticar, buscar por empresa y contar.
     *
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        System.out.println("PRUEBA DE LA CLASE UsuarioDAO");
        System.out.println("==========================================\n");

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        // PRUEBA 1: Listar todos los usuarios
        System.out.println("1. LISTAR TODOS LOS USUARIOS:");
        List<Usuario> usuarios = usuarioDAO.listarTodos();
        System.out.println("Total de usuarios: " + usuarios.size());
        for (Usuario u : usuarios) {
            System.out.println("  - " + u.getNombreUsuario() + " (" + u.getEmail() + ") - Rol: " + u.getRol());
        }

        // PRUEBA 2: Autenticar usuario (sistema de login)
        System.out.println("\n2. AUTENTICAR USUARIO:");
        Usuario usuarioAutenticado = usuarioDAO.autenticar("admin@marketworld.com", "admin123");
        if (usuarioAutenticado != null) {
            System.out.println("  Autenticacion exitosa:");
            System.out.println("  Usuario: " + usuarioAutenticado.getNombreUsuario());
            System.out.println("  Rol: " + usuarioAutenticado.getRol());
            System.out.println("  Es admin: " + usuarioAutenticado.esAdmin());
        } else {
            System.out.println("  Credenciales invalidas o usuario inactivo");
        }

        // PRUEBA 3: Listar usuarios por empresa
        System.out.println("\n3. LISTAR USUARIOS DE LA EMPRESA ID=1:");
        List<Usuario> usuariosEmpresa = usuarioDAO.listarPorEmpresa(1);
        System.out.println("  Total: " + usuariosEmpresa.size() + " usuario(s)");

        // PRUEBA 4: Contar usuarios
        System.out.println("\n4. CONTAR USUARIOS:");
        int total = usuarioDAO.contarUsuarios();
        System.out.println("  Total: " + total + " usuario(s)");

        System.out.println("\nCLASE UsuarioDAO FUNCIONANDO CORRECTAMENTE");
    }
}