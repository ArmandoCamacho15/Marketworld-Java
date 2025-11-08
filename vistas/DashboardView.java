package com.marketworld.vistas;

import com.marketworld.modelos.Usuario;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Panel principal del sistema (Dashboard).
 * Muestra informacion del usuario y opciones del menu.
 *
 * @author Armando Camacho
 * @version 1.0
 * @since 2025-11-08
 */
public class DashboardView extends JFrame {

    // Usuario autenticado
    private Usuario usuario;

    // Componentes de la interfaz
    private JLabel lblBienvenida;
    private JLabel lblRol;
    private JLabel lblEmail;
    private JButton btnCerrarSesion;

    /**
     * Constructor que inicializa el dashboard.
     *
     * @param usuario Usuario autenticado en el sistema
     */
    public DashboardView(Usuario usuario) {
        this.usuario = usuario;
        inicializarComponentes();
    }

    /**
     * Configura todos los componentes de la ventana.
     */
    private void inicializarComponentes() {
        // Configuracion basica de la ventana
        setTitle("MarketWorld - Panel Principal");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(null);
        panelPrincipal.setBackground(new Color(240, 240, 240));

        // Panel superior (header)
        JPanel panelHeader = new JPanel();
        panelHeader.setBounds(0, 0, 800, 80);
        panelHeader.setBackground(new Color(0, 123, 255));
        panelHeader.setLayout(null);

        // Titulo del sistema
        JLabel lblTitulo = new JLabel("MARKETWORLD");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBounds(30, 20, 300, 40);
        panelHeader.add(lblTitulo);

        // Boton cerrar sesion
        btnCerrarSesion = new JButton("Cerrar Sesion");
        btnCerrarSesion.setBounds(650, 25, 120, 30);
        btnCerrarSesion.setFont(new Font("Arial", Font.BOLD, 11));
        btnCerrarSesion.setBackground(new Color(220, 53, 69));
        btnCerrarSesion.setForeground(Color.WHITE);
        btnCerrarSesion.setFocusPainted(false);
        btnCerrarSesion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cerrarSesion();
            }
        });
        panelHeader.add(btnCerrarSesion);

        panelPrincipal.add(panelHeader);

        // Panel de informacion del usuario
        JPanel panelInfo = new JPanel();
        panelInfo.setBounds(30, 110, 740, 120);
        panelInfo.setBackground(Color.WHITE);
        panelInfo.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        panelInfo.setLayout(null);

        // Titulo seccion
        JLabel lblTituloInfo = new JLabel("Informacion del Usuario");
        lblTituloInfo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTituloInfo.setBounds(20, 15, 300, 25);
        panelInfo.add(lblTituloInfo);

        // Bienvenida
        lblBienvenida = new JLabel("Bienvenido: " + usuario.getNombreUsuario());
        lblBienvenida.setFont(new Font("Arial", Font.PLAIN, 14));
        lblBienvenida.setBounds(20, 50, 700, 20);
        panelInfo.add(lblBienvenida);

        // Email
        lblEmail = new JLabel("Email: " + usuario.getEmail());
        lblEmail.setFont(new Font("Arial", Font.PLAIN, 14));
        lblEmail.setBounds(20, 75, 700, 20);
        panelInfo.add(lblEmail);

        // Rol
        String rolTexto = usuario.esAdmin() ? "Administrador" : "Empleado";
        lblRol = new JLabel("Rol: " + rolTexto);
        lblRol.setFont(new Font("Arial", Font.BOLD, 14));
        lblRol.setForeground(usuario.esAdmin() ? new Color(0, 123, 255) : new Color(40, 167, 69));
        lblRol.setBounds(20, 95, 200, 20);
        panelInfo.add(lblRol);

        panelPrincipal.add(panelInfo);

        // Panel de opciones del menu
        JPanel panelMenu = new JPanel();
        panelMenu.setBounds(30, 260, 740, 280);
        panelMenu.setBackground(Color.WHITE);
        panelMenu.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        panelMenu.setLayout(null);

        // Titulo seccion
        JLabel lblTituloMenu = new JLabel("Menu Principal");
        lblTituloMenu.setFont(new Font("Arial", Font.BOLD, 16));
        lblTituloMenu.setBounds(20, 15, 200, 25);
        panelMenu.add(lblTituloMenu);

        // Mensaje de funcionalidades pendientes
        JLabel lblProximamente = new JLabel("Funcionalidades en desarrollo:");
        lblProximamente.setFont(new Font("Arial", Font.BOLD, 14));
        lblProximamente.setBounds(20, 60, 300, 25);
        panelMenu.add(lblProximamente);

        // Lista de funcionalidades
        String[] funcionalidades = {
                "- Gestion de Productos",
                "- Gestion de Clientes",
                "- Gestion de Proveedores",
                "- Facturacion",
                "- Reportes",
                "- Inventario"
        };

        int y = 95;
        for (String func : funcionalidades) {
            JLabel lblFunc = new JLabel(func);
            lblFunc.setFont(new Font("Arial", Font.PLAIN, 13));
            lblFunc.setForeground(Color.GRAY);
            lblFunc.setBounds(40, y, 300, 20);
            panelMenu.add(lblFunc);
            y += 25;
        }

        // Mensaje informativo
        JLabel lblInfo = new JLabel("El backend esta completo y funcionando correctamente.");
        lblInfo.setFont(new Font("Arial", Font.ITALIC, 12));
        lblInfo.setForeground(new Color(40, 167, 69));
        lblInfo.setBounds(20, 240, 700, 20);
        panelMenu.add(lblInfo);

        panelPrincipal.add(panelMenu);

        // Agregar panel principal a la ventana
        add(panelPrincipal);
    }

    /**
     * Cierra la sesion actual y vuelve al login.
     */
    private void cerrarSesion() {
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Esta seguro de que desea cerrar sesion?",
                "Confirmar cierre de sesion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (respuesta == JOptionPane.YES_OPTION) {
            // Cerrar esta ventana
            this.dispose();

            // Abrir login
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    LoginView loginView = new LoginView();
                    loginView.setVisible(true);
                }
            });
        }
    }

    /**
     * Metodo principal para pruebas del dashboard.
     *
     * @param args Argumentos de linea de comandos
     */
    public static void main(String[] args) {
        // Usuario de prueba
        Usuario usuarioPrueba = new Usuario();
        usuarioPrueba.setIdUsuario(1);
        usuarioPrueba.setNombreUsuario("Armando Camacho");
        usuarioPrueba.setEmail("admin@marketworld.com");
        usuarioPrueba.setRol("admin");

        // Ejecutar dashboard
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                DashboardView dashboard = new DashboardView(usuarioPrueba);
                dashboard.setVisible(true);
            }
        });
    }
}
