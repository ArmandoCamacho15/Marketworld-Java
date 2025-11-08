package com.marketworld.vistas;

import com.marketworld.conexion.UsuarioDAO;
import com.marketworld.modelos.Usuario;
import com.marketworld.validaciones.Validador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Ventana de inicio de sesion del sistema.
 * Permite a los usuarios autenticarse con email y contrasena.
 *
 * @author Armando Camacho - jhonatan zuleta
 * @version 1.0
 * @since 2025-11-09
 */
public class LoginView extends JFrame {

    // Componentes de la interfaz
    private JTextField txtEmail;
    private JPasswordField txtContrasena;
    private JButton btnIniciarSesion;
    private JButton btnRegistrarse;

    // DAO para autenticacion
    private UsuarioDAO usuarioDAO;

    /**
     * Constructor que inicializa la ventana de login.
     */
    public LoginView() {
        usuarioDAO = new UsuarioDAO();
        inicializarComponentes();
    }

    /**
     * Configura todos los componentes de la ventana.
     */
    private void inicializarComponentes() {
        // Configuracion basica de la ventana
        setTitle("MarketWorld - Inicio de Sesion");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal con diseño null (posiciones absolutas)
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(null);
        panelPrincipal.setBackground(new Color(240, 240, 240));

        // Titulo del sistema
        JLabel lblTitulo = new JLabel("MARKETWORLD");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setBounds(110, 20, 200, 30);
        panelPrincipal.add(lblTitulo);

        // Subtitulo
        JLabel lblSubtitulo = new JLabel("Sistema de Gestion Empresarial");
        lblSubtitulo.setFont(new Font("Arial", Font.PLAIN, 12));
        lblSubtitulo.setBounds(95, 50, 250, 20);
        panelPrincipal.add(lblSubtitulo);

        // Etiqueta Email
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setFont(new Font("Arial", Font.PLAIN, 14));
        lblEmail.setBounds(50, 90, 80, 25);
        panelPrincipal.add(lblEmail);

        // Campo de texto Email
        txtEmail = new JTextField();
        txtEmail.setBounds(50, 115, 300, 30);
        txtEmail.setFont(new Font("Arial", Font.PLAIN, 14));
        panelPrincipal.add(txtEmail);

        // Etiqueta Contrasena
        JLabel lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setFont(new Font("Arial", Font.PLAIN, 14));
        lblContrasena.setBounds(50, 150, 100, 25);
        panelPrincipal.add(lblContrasena);

        // Campo de contrasena
        txtContrasena = new JPasswordField();
        txtContrasena.setBounds(50, 175, 300, 30);
        txtContrasena.setFont(new Font("Arial", Font.PLAIN, 14));
        panelPrincipal.add(txtContrasena);

        // Boton Iniciar Sesion
        btnIniciarSesion = new JButton("Iniciar Sesion");
        btnIniciarSesion.setBounds(50, 220, 140, 35);
        btnIniciarSesion.setFont(new Font("Arial", Font.BOLD, 12));
        btnIniciarSesion.setBackground(new Color(0, 123, 255));
        btnIniciarSesion.setForeground(Color.WHITE);
        btnIniciarSesion.setFocusPainted(false);
        btnIniciarSesion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarSesion();
            }
        });
        panelPrincipal.add(btnIniciarSesion);

        // Boton Registrarse
        btnRegistrarse = new JButton("Registrar Empresa");
        btnRegistrarse.setBounds(210, 220, 140, 35);
        btnRegistrarse.setFont(new Font("Arial", Font.BOLD, 12));
        btnRegistrarse.setBackground(new Color(40, 167, 69));
        btnRegistrarse.setForeground(Color.WHITE);
        btnRegistrarse.setFocusPainted(false);
        btnRegistrarse.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirRegistro();
            }
        });
        panelPrincipal.add(btnRegistrarse);

        // Agregar panel a la ventana
        add(panelPrincipal);
    }

    /**
     * Procesa el inicio de sesion del usuario.
     * Valida los datos y autentica con la base de datos.
     */
    private void iniciarSesion() {
        // Obtener datos ingresados
        String email = txtEmail.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        // Validar que los campos no esten vacios
        if (!Validador.validarTextoNoVacio(email)) {
            JOptionPane.showMessageDialog(this,
                    "Por favor ingrese su email",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            txtEmail.requestFocus();
            return;
        }

        if (!Validador.validarTextoNoVacio(contrasena)) {
            JOptionPane.showMessageDialog(this,
                    "Por favor ingrese su contraseña",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            txtContrasena.requestFocus();
            return;
        }

        // Validar formato de email
        if (!Validador.validarEmail(email)) {
            JOptionPane.showMessageDialog(this,
                    "El formato del email no es valido",
                    "Email invalido",
                    JOptionPane.ERROR_MESSAGE);
            txtEmail.requestFocus();
            return;
        }

        // Autenticar con la base de datos
        Usuario usuario = usuarioDAO.autenticar(email, contrasena);

        if (usuario != null) {
            // Login exitoso
            JOptionPane.showMessageDialog(this,
                    "Bienvenido " + usuario.getNombreUsuario(),
                    "Login exitoso",
                    JOptionPane.INFORMATION_MESSAGE);

            // Abrir dashboard
            abrirDashboard(usuario);

        } else {
            // Login fallido
            JOptionPane.showMessageDialog(this,
                    "Email o contraseña incorrectos",
                    "Error de autenticacion",
                    JOptionPane.ERROR_MESSAGE);
            txtContrasena.setText("");
            txtContrasena.requestFocus();
        }
    }

    /**
     * Abre la ventana de registro de empresas.
     */
    private void abrirRegistro() {
        RegistroView registroView = new RegistroView(this);
        registroView.setVisible(true);
        this.setVisible(false);
    }

    /**
     * Abre el panel principal del sistema (dashboard).
     *
     * @param usuario Usuario autenticado
     */
    private void abrirDashboard(Usuario usuario) {
        DashboardView dashboardView = new DashboardView(usuario);
        dashboardView.setVisible(true);
        this.dispose();
    }

    /**
     * Metodo principal para ejecutar la ventana de login.
     *
     * @param args Argumentos de linea de comandos
     */
    public static void main(String[] args) {
        // Ejecutar en el hilo de eventos de Swing
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                LoginView loginView = new LoginView();
                loginView.setVisible(true);
            }
        });
    }
}
