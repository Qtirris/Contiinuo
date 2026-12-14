package interfaz;

import javax.swing.*;
import java.awt.*;

public class VentanaLogin extends JFrame {

    private JTextField campoCorreo;
    private JPasswordField campoContrasena;
    private JCheckBox recordarCorreo;
    private JButton botonMostrar;

    public VentanaLogin() {

        setTitle("Contiinuo | Iniciar sesión");
        setSize(1050, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal
        JPanel principal = new JPanel(new GridLayout(1, 2));

        // =========================
        // PANEL IZQUIERDO
        // =========================

        JPanel panelIzquierdo = new JPanel();
        panelIzquierdo.setBackground(new Color(17, 35, 75));
        panelIzquierdo.setLayout(new GridBagLayout());

        JPanel contenidoIzquierdo = new JPanel();
        contenidoIzquierdo.setOpaque(false);
        contenidoIzquierdo.setLayout(new BoxLayout(contenidoIzquierdo, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("CONTIINUO");
        logo.setFont(new Font("Arial", Font.BOLD, 36));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel frase = new JLabel("Todo tu negocio, en un solo lugar.");
        frase.setFont(new Font("Arial", Font.PLAIN, 16));
        frase.setForeground(Color.WHITE);
        frase.setAlignmentX(Component.CENTER_ALIGNMENT);

        contenidoIzquierdo.add(logo);
        contenidoIzquierdo.add(Box.createVerticalStrut(20));
        contenidoIzquierdo.add(frase);

        panelIzquierdo.add(contenidoIzquierdo);

        // =========================
        // PANEL DERECHO
        // =========================

        JPanel panelDerecho = new JPanel();
        panelDerecho.setBackground(Color.WHITE);
        panelDerecho.setLayout(new GridBagLayout());

        JPanel formulario = new JPanel();
        formulario.setBackground(Color.WHITE);
        formulario.setLayout(new BoxLayout(formulario, BoxLayout.Y_AXIS));
        formulario.setBorder(BorderFactory.createEmptyBorder(30, 80, 30, 80));

        JLabel titulo = new JLabel("¡Bienvenido!");
        titulo.setFont(new Font("Arial", Font.BOLD, 30));
        titulo.setForeground(new Color(25, 40, 70));
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitulo = new JLabel("Ingresa a tu cuenta para continuar");
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitulo.setForeground(Color.GRAY);
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        // =========================
        // CORREO
        // =========================

        JLabel etiquetaCorreo = new JLabel("Correo electrónico");
        etiquetaCorreo.setFont(new Font("Arial", Font.BOLD, 15));
        etiquetaCorreo.setAlignmentX(Component.LEFT_ALIGNMENT);

        campoCorreo = new JTextField();
        campoCorreo.setPreferredSize(new Dimension(380, 35));
        campoCorreo.setMinimumSize(new Dimension(380, 35));
        campoCorreo.setMaximumSize(new Dimension(380, 35));
        campoCorreo.setFont(new Font("Arial", Font.PLAIN, 15));
        campoCorreo.setAlignmentX(Component.LEFT_ALIGNMENT);

        // =========================
        // CONTRASEÑA
        // =========================

        JLabel etiquetaContrasena = new JLabel("Contraseña");
        etiquetaContrasena.setFont(new Font("Arial", Font.BOLD, 14));
        etiquetaContrasena.setAlignmentX(Component.LEFT_ALIGNMENT);

        campoContrasena = new JPasswordField();
        campoContrasena.setFont(new Font("Arial", Font.PLAIN, 15));

        botonMostrar = new JButton("Mostrar");
        botonMostrar.addActionListener(e -> mostrarContrasena());

        JPanel filaContrasena = new JPanel(null);
        filaContrasena.setBackground(Color.WHITE);

        filaContrasena.setPreferredSize(new Dimension(380, 35));
        filaContrasena.setMinimumSize(new Dimension(380, 35));
        filaContrasena.setMaximumSize(new Dimension(380, 35));
        filaContrasena.setAlignmentX(Component.LEFT_ALIGNMENT);

        campoContrasena.setBounds(0, 0, 280, 35);
        botonMostrar.setBounds(285, 0, 80, 33);

        filaContrasena.add(campoContrasena);
        filaContrasena.add(botonMostrar);

        // =========================
        // RECORDAR CORREO
        // =========================

        recordarCorreo = new JCheckBox("Recordar mi correo");
        recordarCorreo.setBackground(Color.WHITE);
        recordarCorreo.setAlignmentX(Component.LEFT_ALIGNMENT);

        // =========================
        // RECUPERAR CONTRASEÑA
        // =========================

        JButton recuperar = new JButton("¿Olvidaste tu contraseña?");
        recuperar.setBorderPainted(false);
        recuperar.setContentAreaFilled(false);
        recuperar.setFocusPainted(false);
        recuperar.setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));
        recuperar.setMargin(new Insets(0, 0, 0, 0));
        recuperar.setHorizontalAlignment(SwingConstants.LEFT);
        recuperar.setForeground(new Color(30, 80, 160));
        recuperar.setAlignmentX(Component.LEFT_ALIGNMENT);

        recuperar.addActionListener(e -> {
            new VentanaCambioContrasena(this).setVisible(true);
            this.setVisible(false);
        });

        // =========================
        // INICIAR SESIÓN
        // =========================

        JButton iniciarSesion = new JButton("INICIAR SESIÓN");
        iniciarSesion.setBackground(new Color(25, 55, 110));
        iniciarSesion.setForeground(Color.WHITE);
        iniciarSesion.setFont(new Font("Arial", Font.BOLD, 15));
        iniciarSesion.setFocusPainted(false);
        iniciarSesion.setMaximumSize(new Dimension(380, 45));
        iniciarSesion.setAlignmentX(Component.LEFT_ALIGNMENT);

        iniciarSesion.addActionListener(e -> iniciarSesion());

        // =========================
        // CREAR CUENTA
        // =========================

        JPanel filaRegistro = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        filaRegistro.setBackground(Color.WHITE);
        filaRegistro.setAlignmentX(Component.LEFT_ALIGNMENT);
        filaRegistro.setMaximumSize(new Dimension(380, 30));

        JLabel pregunta = new JLabel("¿No tienes una cuenta?");
        JButton crearCuenta = new JButton("Crear cuenta");

        crearCuenta.setForeground(new Color(30, 80, 160));
        crearCuenta.setBorderPainted(false);
        crearCuenta.setContentAreaFilled(false);

        crearCuenta.addActionListener(e -> {
            new VentanaRegistro(this).setVisible(true);
            this.setVisible(false);
        });

        filaRegistro.add(pregunta);
        filaRegistro.add(crearCuenta);

        // =========================
        // AGREGAR COMPONENTES
        // =========================

        formulario.add(titulo);
        formulario.add(Box.createVerticalStrut(30));

        formulario.add(subtitulo);
        formulario.add(Box.createVerticalStrut(35));

        formulario.add(etiquetaCorreo);
        formulario.add(Box.createVerticalStrut(8));
        formulario.add(campoCorreo);
        formulario.add(Box.createVerticalStrut(22));

        formulario.add(etiquetaContrasena);
        formulario.add(Box.createVerticalStrut(8));
        formulario.add(filaContrasena);
        formulario.add(Box.createVerticalStrut(12));

        formulario.add(recordarCorreo);
        formulario.add(recuperar);
        formulario.add(Box.createVerticalStrut(25));

        formulario.add(iniciarSesion);
        formulario.add(Box.createVerticalStrut(25));

        formulario.add(filaRegistro);

        panelDerecho.add(formulario);

        // =========================
        // UNIR PANELES
        // =========================

        principal.add(panelIzquierdo);
        principal.add(panelDerecho);

        add(principal);
    }

    // =========================
    // MOSTRAR U OCULTAR CONTRASEÑA
    // =========================

    private void mostrarContrasena() {

        if (campoContrasena.getEchoChar() != (char) 0) {
            campoContrasena.setEchoChar((char) 0);
            botonMostrar.setText("Ocultar");
        } else {
            campoContrasena.setEchoChar('•');
            botonMostrar.setText("Mostrar");
        }
    }

    // =========================
    // VALIDACIÓN PROVISIONAL
    // =========================

    private void iniciarSesion() {

        String correo = campoCorreo.getText().trim();
        String contrasena = new String(campoContrasena.getPassword());

        if (correo.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Por favor, completa todos los campos.");
            return;
        }

        JOptionPane.showMessageDialog(this,
                "La interfaz está lista. Próximo paso: conectar la autenticación.");
    }

    // =========================
    // MAIN
    // =========================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new VentanaLogin().setVisible(true);
        });
    }
}