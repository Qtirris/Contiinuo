package interfaz;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.imageio.ImageIO;

import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.io.IOException;
import java.net.URL;
import servicio.Tienda;

public class VentanaRegistro extends JFrame {

    // ==========================================
    // COLORES
    // ==========================================

    private final Color AZUL_OSCURO = new Color(17, 35, 75);
    private final Color AZUL = new Color(25, 85, 190);
    private final Color TEXTO = new Color(25, 40, 70);
    private final Color GRIS = new Color(115, 125, 140);
    private final Color BORDE = new Color(220, 225, 233);

    private final Font FUENTE = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font FUENTE_TITULO = new Font("Segoe UI", Font.BOLD, 29);

    // ==========================================
    // COMPONENTES
    // ==========================================

    private JTextField campoNombre;
    private JTextField campoCorreo;
    private JTextField campoTelefono;
    private JPasswordField campoContrasena;

    private JFrame ventanaAnterior;
    private final Tienda tienda;

    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public VentanaRegistro(JFrame ventanaAnterior) {
        this(ventanaAnterior, new Tienda());
    }

    public VentanaRegistro(JFrame ventanaAnterior, Tienda tienda) {

        this.ventanaAnterior = ventanaAnterior;
        this.tienda = (tienda != null) ? tienda : new Tienda();

        setTitle("Contiinuo | Crear cuenta");
        setSize(1050, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        setLayout(new GridLayout(1, 2));

        add(crearPanelIzquierdo());
        add(crearPanelDerecho());
    }

    // ==========================================
    // PANEL IZQUIERDO
    // ==========================================

    private JPanel crearPanelIzquierdo() {

        PanelOndas panel = new PanelOndas(true);

        panel.setLayout(new GridBagLayout());

        JPanel contenido = new JPanel();
        contenido.setOpaque(false);
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("CONTIINUO");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 40));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel frase = new JLabel("Gestiona  •  Organiza  •  Crece");
        frase.setFont(new Font("Segoe UI", Font.BOLD, 16));
        frase.setForeground(new Color(220, 230, 250));
        frase.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel descripcion = new JLabel(
                "<html><div style='text-align:center;'>"
                + "Crea tu cuenta y comienza a gestionar<br>"
                + "tu negocio de forma sencilla y eficiente."
                + "</div></html>"
        );

        descripcion.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descripcion.setForeground(new Color(220, 228, 242));
        descripcion.setAlignmentX(Component.CENTER_ALIGNMENT);

        contenido.add(logo);
        contenido.add(Box.createVerticalStrut(15));
        contenido.add(frase);
        contenido.add(Box.createVerticalStrut(18));
        contenido.add(descripcion);

        panel.add(contenido);

        return panel;
    }

    // ==========================================
    // PANEL DERECHO
    // ==========================================

    private JPanel crearPanelDerecho() {

        PanelOndas panel = new PanelOndas(false);

        panel.setLayout(new GridBagLayout());

        JPanel formulario = new JPanel();
        formulario.setOpaque(false);
        formulario.setLayout(new BoxLayout(formulario, BoxLayout.Y_AXIS));
        formulario.setPreferredSize(new Dimension(420, 550));
        formulario.setBorder(new EmptyBorder(5, 0, 5, 0));

        // Título
        JLabel titulo = new JLabel("Crear cuenta");
        titulo.setFont(FUENTE_TITULO);
        titulo.setForeground(TEXTO);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitulo = new JLabel("Registra los datos de tu empresa.");
        subtitulo.setFont(FUENTE);
        subtitulo.setForeground(GRIS);
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        formulario.add(titulo);
        formulario.add(Box.createVerticalStrut(7));
        formulario.add(subtitulo);
        formulario.add(Box.createVerticalStrut(28));

        // ======================================
        // CAMPO NOMBRE
        // ======================================

        formulario.add(crearEtiqueta("Nombre completo"));
        formulario.add(Box.createVerticalStrut(7));

        campoNombre = crearCampoTexto("Ingresa tu nombre");
        formulario.add(campoNombre);

        formulario.add(Box.createVerticalStrut(17));

        // ======================================
        // CAMPO CORREO
        // ======================================

        formulario.add(crearEtiqueta("Correo electrónico"));
        formulario.add(Box.createVerticalStrut(7));

        campoCorreo = crearCampoTexto("ejemplo@correo.com");
        formulario.add(campoCorreo);

        formulario.add(Box.createVerticalStrut(17));

        // ======================================
        // CAMPO TELÉFONO
        // ======================================

        formulario.add(crearEtiqueta("Teléfono"));
        formulario.add(Box.createVerticalStrut(7));

        campoTelefono = crearCampoTexto("Ingresa tu teléfono");
        formulario.add(campoTelefono);

        formulario.add(Box.createVerticalStrut(17));

        // ======================================
        // CAMPO CONTRASEÑA
        // ======================================

        formulario.add(crearEtiqueta("Contraseña"));
        formulario.add(Box.createVerticalStrut(7));

        campoContrasena = crearCampoContrasena();
        formulario.add(campoContrasena);

        formulario.add(Box.createVerticalStrut(25));

        // ======================================
        // BOTÓN CREAR CUENTA
        // ======================================

        JButton botonCrear = crearBoton("Crear cuenta", AZUL);
        botonCrear.addActionListener(e -> crearCuenta());

        formulario.add(botonCrear);

        formulario.add(Box.createVerticalStrut(22));

        // ======================================
        // REGRESAR AL LOGIN
        // ======================================

        JPanel panelRegreso = new JPanel(new FlowLayout(FlowLayout.LEFT, 35, 0));
        panelRegreso.setOpaque(false);
        panelRegreso.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel pregunta = new JLabel("¿Ya tienes una cuenta? ");
        pregunta.setFont(FUENTE);
        pregunta.setForeground(GRIS);

        JButton botonLogin = new JButton("Inicia sesión");
        botonLogin.setFont(new Font("Segoe UI", Font.BOLD, 13));
        botonLogin.setForeground(AZUL);
        botonLogin.setBorderPainted(false);
        botonLogin.setContentAreaFilled(false);
        botonLogin.setFocusPainted(false);
        botonLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));

        botonLogin.addActionListener(e -> volverLogin());

        panelRegreso.add(pregunta);
        panelRegreso.add(botonLogin);

        formulario.add(panelRegreso);

        // Posición del formulario
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(0, 55, 0, 0);

        panel.add(formulario, gbc);

        return panel;
    }

        // ==========================================
    // ETIQUETAS
    // ==========================================

    private JLabel crearEtiqueta(String texto) {

        JLabel etiqueta = new JLabel(texto);

        etiqueta.setFont(new Font("Segoe UI", Font.BOLD, 13));
        etiqueta.setForeground(TEXTO);
        etiqueta.setAlignmentX(Component.LEFT_ALIGNMENT);

        return etiqueta;
    }

    // ==========================================
    // CAMPOS DE TEXTO
    // ==========================================

    private JTextField crearCampoTexto(String placeholder) {

        JTextField campo = new JTextField();

        campo.setFont(FUENTE);
        campo.setForeground(TEXTO);
        campo.setCaretColor(AZUL);
        campo.setPreferredSize(new Dimension(360, 43));
        campo.setMaximumSize(new Dimension(360, 43));

        campo.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDE, 1, true),
                new EmptyBorder(0, 13, 0, 13)
        ));

        campo.setToolTipText(placeholder);

        campo.setAlignmentX(Component.LEFT_ALIGNMENT);

        return campo;
    }

    // ==========================================
    // CAMPO CONTRASEÑA
    // ==========================================

    private JPasswordField crearCampoContrasena() {

        JPasswordField campo = new JPasswordField();

        campo.setFont(FUENTE);
        campo.setForeground(TEXTO);
        campo.setCaretColor(AZUL);
        campo.setPreferredSize(new Dimension(360, 43));
        campo.setMaximumSize(new Dimension(360, 43));

        campo.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDE, 1, true),
                new EmptyBorder(0, 13, 0, 13)
        ));

        campo.setAlignmentX(Component.LEFT_ALIGNMENT);

        return campo;
    }

    // ==========================================
    // BOTONES
    // ==========================================

    private JButton crearBoton(String texto, Color color) {

        JButton boton = new JButton(texto);

        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setForeground(Color.WHITE);
        boton.setBackground(color);

        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setOpaque(true);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        boton.setPreferredSize(new Dimension(360, 46));
        boton.setMaximumSize(new Dimension(360, 46));
        boton.setAlignmentX(Component.LEFT_ALIGNMENT);

        boton.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                boton.setBackground(AZUL_OSCURO);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                boton.setBackground(color);
            }
        });

        return boton;
    }

    // ==========================================
    // VALIDAR Y CREAR CUENTA
    // ==========================================

    private void crearCuenta() {

        String nombre = campoNombre.getText().trim();
        String correo = campoCorreo.getText().trim();
        String telefono = campoTelefono.getText().trim();
        String contrasena = new String(campoContrasena.getPassword());

        // Validar campos vacíos
        if (nombre.isEmpty()
                || correo.isEmpty()
                || telefono.isEmpty()
                || contrasena.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Por favor, completa todos los campos.",
                    "Campos incompletos",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // Validar correo
        if (!correo.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingresa un correo electrónico válido.",
                    "Correo inválido",
                    JOptionPane.WARNING_MESSAGE
            );

            campoCorreo.requestFocus();
            return;
        }

        // Validar contraseña
        if (contrasena.length() < 8) {

            JOptionPane.showMessageDialog(
                    this,
                    "La contraseña debe tener mínimo 8 caracteres.",
                    "Contraseña insegura",
                    JOptionPane.WARNING_MESSAGE
            );

            campoContrasena.requestFocus();
            return;
        }

        // Validar teléfono
        if (!telefono.matches("\\d{7,15}")) {

            JOptionPane.showMessageDialog(
                    this,
                    "El teléfono debe contener entre 7 y 15 números.",
                    "Teléfono inválido",
                    JOptionPane.WARNING_MESSAGE
            );

            campoTelefono.requestFocus();
            return;
        }

        if (!tienda.registrarUsuario(nombre, correo, contrasena)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Ya existe una cuenta registrada con ese correo.",
                    "Correo duplicado",
                    JOptionPane.WARNING_MESSAGE
            );
            campoCorreo.requestFocus();
            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "Cuenta registrada correctamente.\nYa puedes iniciar sesión.",
                "Registro exitoso",
                JOptionPane.INFORMATION_MESSAGE
        );

        volverLogin();
    }

    // ==========================================
    // VOLVER AL LOGIN
    // ==========================================

    private void volverLogin() {

        dispose();

        if (ventanaAnterior != null) {

            ventanaAnterior.setVisible(true);

        } else {

            new VentanaLogin(tienda).setVisible(true);
        }
    }

        // ==========================================
    // PANEL DE FONDOS Y ONDAS
    // ==========================================

    private class PanelOndas extends JPanel {

        private final boolean oscuro;

        private Image logoFondo;

        public PanelOndas(boolean oscuro) {

            this.oscuro = oscuro;

            setOpaque(true);

            // Cargar logo de Contiinuo
            try {

                URL recurso = getClass().getResource(
                        "/recursos/logo_contiinuo.png"
                );

                if (recurso != null) {

                    logoFondo = ImageIO.read(recurso);

                } else {

                    System.out.println(
                            "No se encontró el logo de Contiinuo."
                    );
                }

            } catch (IOException e) {

                System.out.println(
                        "Error al cargar el logo: " + e.getMessage()
                );
            }
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            int ancho = getWidth();
            int alto = getHeight();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            // ==================================
            // FONDO OSCURO
            // ==================================

            if (oscuro) {

                GradientPaint degradado = new GradientPaint(
                        0, 0, AZUL_OSCURO,
                        ancho, alto, new Color(25, 75, 145)
                );

                g2.setPaint(degradado);
                g2.fillRect(0, 0, ancho, alto);

                // Círculos decorativos
                g2.setColor(new Color(255, 255, 255, 12));

                g2.fill(new Ellipse2D.Double(
                        ancho - 190,
                        -130,
                        350,
                        350
                ));

                g2.fill(new Ellipse2D.Double(
                        -170,
                        alto - 180,
                        350,
                        350
                ));

                // Ondas inferiores
                g2.setColor(new Color(255, 255, 255, 15));

                g2.fillOval(
                        ancho - 300,
                        alto - 120,
                        400,
                        170
                );

                // ==================================
                // LOGO COMO MARCA DE AGUA
                // ==================================

                if (logoFondo != null) {

                    Graphics2D gLogo = (Graphics2D) g2.create();

                    int anchoLogo = 350;
                    int altoLogo = 350;

                    int xLogo = (ancho - anchoLogo) / 2;
                    int yLogo = (alto - altoLogo) / 2;

                    gLogo.setComposite(
                            AlphaComposite.getInstance(
                                    AlphaComposite.SRC_OVER,
                                    0.13f
                            )
                    );

                    gLogo.drawImage(
                            logoFondo,
                            xLogo,
                            yLogo,
                            anchoLogo,
                            altoLogo,
                            this
                    );

                    gLogo.dispose();
                }

            } else {

                // ==================================
                // FONDO CLARO
                // ==================================

                g2.setColor(Color.WHITE);
                g2.fillRect(0, 0, ancho, alto);

                // Ondas superiores
                g2.setColor(new Color(25, 85, 190, 9));

                g2.fillOval(
                        ancho - 180,
                        -130,
                        300,
                        300
                );

                // Ondas inferiores
                g2.setColor(new Color(25, 85, 190, 7));

                g2.fillOval(
                        -150,
                        alto - 150,
                        300,
                        300
                );
            }

            g2.dispose();
        }
    }

    // ==========================================
    // MAIN
    // ==========================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new VentanaRegistro(null).setVisible(true);

        });
    }
}



