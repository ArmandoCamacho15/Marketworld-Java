package com.marketworld.vistas;

import com.marketworld.conexion.EmpresaDAO;
import com.marketworld.conexion.UsuarioDAO;
import com.marketworld.modelos.Empresa;
import com.marketworld.modelos.Usuario;
import com.marketworld.validaciones.Validador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Ventana de registro de nuevas empresas.
 * Permite registrar una empresa y su usuario administrador.
 *
 * @author Armando Camacho - jhonatan zuleta
 * @version 1.0
 * @since 2025-11-09
 */
public class RegistroView extends JFrame {

    // Componentes de datos de empresa
    private JTextField txtNit;
    private JTextField txtNombreEmpresa;
    private JTextField txtDireccion;
    private JTextField txtTelefono;
    private JTextField txtEmailEmpresa;

    // Componentes de datos de usuario administrador
    private JTextField txtNombreUsuario;
    private JTextField txtEmailUsuario;
    private JPasswordField txtContrasena;
    private JPasswordField txtConfirmarContrasena;

    // Botones
    private JButton btnRegistrar;
    private JButton btnCancelar;

    // DAOs
    private EmpresaDAO empresaDAO;
    private UsuarioDAO usuarioDAO;

    // Referencia a la ventana de login
    private LoginView loginView;

    /**
     * Constructor que inicializa la ventana de registro.
     *
     * @param loginView Referencia a la ventana de login
     */
    public RegistroView(LoginView loginView) {
        this.loginView = loginView;
        this.empresaDAO = new EmpresaDAO();
        this.usuarioDAO = new UsuarioDAO();
        inicializarComponentes();
    }

    /**
     * Configura todos los componentes de la ventana.
     */
    private void inicializarComponentes() {
        // Configuracion basica de la ventana
        setTitle("MarketWorld - Registro de Empresa");
        setSize(500, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal con scroll
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(null);
        panelPrincipal.setBackground(new Color(240, 240, 240));
        panelPrincipal.setPreferredSize(new Dimension(480, 620));

        // Titulo
        JLabel lblTitulo = new JLabel("REGISTRO DE EMPRESA");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setBounds(120, 15, 300, 25);
        panelPrincipal.add(lblTitulo);

        // Seccion: Datos de la Empresa
        JLabel lblSeccionEmpresa = new JLabel("Datos de la Empresa");
        lblSeccionEmpresa.setFont(new Font("Arial", Font.BOLD, 14));
        lblSeccionEmpresa.setBounds(30, 50, 200, 20);
        panelPrincipal.add(lblSeccionEmpresa);

        // NIT
        JLabel lblNit = new JLabel("NIT:");
        lblNit.setBounds(30, 80, 100, 20);
        panelPrincipal.add(lblNit);

        txtNit = new JTextField();
        txtNit.setBounds(30, 100, 200, 30);
        panelPrincipal.add(txtNit);

        JLabel lblFormatoNit = new JLabel("(Ej: 900123456-7)");
        lblFormatoNit.setFont(new Font("Arial", Font.ITALIC, 10));
        lblFormatoNit.setForeground(Color.GRAY);
        lblFormatoNit.setBounds(240, 105, 150, 20);
        panelPrincipal.add(lblFormatoNit);

        // Nombre Empresa
        JLabel lblNombreEmpresa = new JLabel("Nombre de la Empresa:");
        lblNombreEmpresa.setBounds(30, 140, 200, 20);
        panelPrincipal.add(lblNombreEmpresa);

        txtNombreEmpresa = new JTextField();
        txtNombreEmpresa.setBounds(30, 160, 420, 30);
        panelPrincipal.add(txtNombreEmpresa);

        // Direccion
        JLabel lblDireccion = new JLabel("Direccion:");
        lblDireccion.setBounds(30, 200, 100, 20);
        panelPrincipal.add(lblDireccion);

        txtDireccion = new JTextField();
        txtDireccion.setBounds(30, 220, 420, 30);
        panelPrincipal.add(txtDireccion);

        // Telefono
        JLabel lblTelefono = new JLabel("Telefono:");
        lblTelefono.setBounds(30, 260, 100, 20);
        panelPrincipal.add(lblTelefono);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(30, 280, 200, 30);
        panelPrincipal.add(txtTelefono);

        JLabel lblFormatoTel = new JLabel("(10 digitos)");
        lblFormatoTel.setFont(new Font("Arial", Font.ITALIC, 10));
        lblFormatoTel.setForeground(Color.GRAY);
        lblFormatoTel.setBounds(240, 285, 100, 20);
        panelPrincipal.add(lblFormatoTel);

        // Email Empresa
        JLabel lblEmailEmpresa = new JLabel("Email:");
        lblEmailEmpresa.setBounds(30, 320, 100, 20);
        panelPrincipal.add(lblEmailEmpresa);

        txtEmailEmpresa = new JTextField();
        txtEmailEmpresa.setBounds(30, 340, 420, 30);
        panelPrincipal.add(txtEmailEmpresa);

        // Seccion: Datos del Administrador
        JLabel lblSeccionAdmin = new JLabel("Datos del Administrador");
        lblSeccionAdmin.setFont(new Font("Arial", Font.BOLD, 14));
        lblSeccionAdmin.setBounds(30, 385, 250, 20);
        panelPrincipal.add(lblSeccionAdmin);

        // Nombre Usuario
        JLabel lblNombreUsuario = new JLabel("Nombre completo:");
        lblNombreUsuario.setBounds(30, 415, 150, 20);
        panelPrincipal.add(lblNombreUsuario);

        txtNombreUsuario = new JTextField();
        txtNombreUsuario.setBounds(30, 435, 420, 30);
        panelPrincipal.add(txtNombreUsuario);

        // Email Usuario
        JLabel lblEmailUsuario = new JLabel("Email (para login):");
        lblEmailUsuario.setBounds(30, 475, 150, 20);
        panelPrincipal.add(lblEmailUsuario);

        txtEmailUsuario = new JTextField();
        txtEmailUsuario.setBounds(30, 495, 420, 30);
        panelPrincipal.add(txtEmailUsuario);

        // Contrasena
        JLabel lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setBounds(30, 535, 100, 20);
        panelPrincipal.add(lblContrasena);

        txtContrasena = new JPasswordField();
        txtContrasena.setBounds(30, 555, 200, 30);
        panelPrincipal.add(txtContrasena);

        // Confirmar Contrasena
        JLabel lblConfirmar = new JLabel("Confirmar:");
        lblConfirmar.setBounds(250, 535, 100, 20);
        panelPrincipal.add(lblConfirmar);

        txtConfirmarContrasena = new JPasswordField();
        txtConfirmarContrasena.setBounds(250, 555, 200, 30);
        panelPrincipal.add(txtConfirmarContrasena);

        // Boton Registrar
        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(150, 600, 120, 35);
        btnRegistrar.setFont(new Font("Arial", Font.BOLD, 12));
        btnRegistrar.setBackground(new Color(40, 167, 69));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarEmpresa();
            }
        });
        panelPrincipal.add(btnRegistrar);

        // Boton Cancelar
        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(280, 600, 120, 35);
        btnCancelar.setFont(new Font("Arial", Font.BOLD, 12));
        btnCancelar.setBackground(new Color(220, 53, 69));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        btnCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                volverAlLogin();
            }
        });
        panelPrincipal.add(btnCancelar);

        // Agregar scroll al panel
        JScrollPane scrollPane = new JScrollPane(panelPrincipal);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        add(scrollPane);
    }

    /**
     * Procesa el registro de la empresa y el usuario administrador.
     * Valida todos los datos antes de guardarlos en la base de datos.
     */
    private void registrarEmpresa() {
        // Obtener datos ingresados
        String nit = txtNit.getText().trim();
        String nombreEmpresa = txtNombreEmpresa.getText().trim();
        String direccion = txtDireccion.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String emailEmpresa = txtEmailEmpresa.getText().trim();

        String nombreUsuario = txtNombreUsuario.getText().trim();
        String emailUsuario = txtEmailUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());
        String confirmarContrasena = new String(txtConfirmarContrasena.getPassword());

        // Validar datos de empresa
        if (!Validador.validarNIT(nit)) {
            mostrarError("El NIT debe tener el formato: 900123456-7");
            txtNit.requestFocus();
            return;
        }

        if (!Validador.validarNombre(nombreEmpresa)) {
            mostrarError("El nombre de la empresa debe tener entre 3 y 100 caracteres");
            txtNombreEmpresa.requestFocus();
            return;
        }

        if (!Validador.validarTextoNoVacio(direccion)) {
            mostrarError("La direccion es requerida");
            txtDireccion.requestFocus();
            return;
        }

        if (!Validador.validarTelefono(telefono)) {
            mostrarError("El telefono debe tener 10 digitos");
            txtTelefono.requestFocus();
            return;
        }

        if (!Validador.validarEmail(emailEmpresa)) {
            mostrarError("El email de la empresa no es valido");
            txtEmailEmpresa.requestFocus();
            return;
        }

        // Validar datos de usuario
        if (!Validador.validarNombre(nombreUsuario)) {
            mostrarError("El nombre del usuario debe tener entre 3 y 100 caracteres");
            txtNombreUsuario.requestFocus();
            return;
        }

        if (!Validador.validarEmail(emailUsuario)) {
            mostrarError("El email del usuario no es valido");
            txtEmailUsuario.requestFocus();
            return;
        }

        if (!Validador.validarContrasenaBasica(contrasena)) {
            mostrarError("La contraseña debe tener minimo 6 caracteres");
            txtContrasena.requestFocus();
            return;
        }

        if (!contrasena.equals(confirmarContrasena)) {
            mostrarError("Las contraseñas no coinciden");
            txtConfirmarContrasena.requestFocus();
            return;
        }

        // Registrar empresa
        Empresa empresa = new Empresa(nit, nombreEmpresa, direccion, telefono, emailEmpresa);
        boolean empresaRegistrada = empresaDAO.registrar(empresa);

        if (!empresaRegistrada) {
            mostrarError("Error al registrar la empresa. El NIT puede estar duplicado.");
            return;
        }

        // Registrar usuario administrador
        Usuario usuario = new Usuario(empresa.getIdEmpresa(), nombreUsuario,
                emailUsuario, contrasena, "admin");
        boolean usuarioRegistrado = usuarioDAO.registrar(usuario);

        if (!usuarioRegistrado) {
            mostrarError("Empresa registrada pero error al crear usuario administrador");
            return;
        }

        // Registro exitoso
        JOptionPane.showMessageDialog(this,
                "Empresa y usuario registrados exitosamente\n" +
                        "Ya puede iniciar sesion con su email y contraseña",
                "Registro exitoso",
                JOptionPane.INFORMATION_MESSAGE);

        volverAlLogin();
    }

    /**
     * Muestra un mensaje de error al usuario.
     *
     * @param mensaje Mensaje de error a mostrar
     */
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this,
                mensaje,
                "Error de validacion",
                JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Cierra esta ventana y vuelve a mostrar el login.
     */
    private void volverAlLogin() {
        loginView.setVisible(true);
        this.dispose();
    }
}
