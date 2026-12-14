package interfaz;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.io.IOException;
import java.net.URL;
import javax.imageio.ImageIO;
import servicio.Tienda;

public class VentanaLogin extends JFrame {

    // ==========================================
    // COLORES
    // ==========================================

    private final Color AZUL_OSCURO = new Color(17, 35, 75);
    private final Color AZUL = new Color(25, 85, 190);
    private final Color TEXTO = new Color(25, 40, 70);
    private final Color GRIS = new Color(115, 125, 140);
    private final Color BORDE = new Color(220, 225, 233);

    // ==========================================
    // COMPONENTES
    // ==========================================

    private JTextField campoCorreo;
    private JPasswordField campoContrasena;

    private JCheckBox recordarCorreo;

    private JButton botonMostrar;

    private boolean contrasenaVisible = false;
    private final Tienda tienda;

    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public VentanaLogin() {
        this(new Tienda());
    }

    public VentanaLogin(Tienda tienda) {

        this.tienda = (tienda != null) ? tienda : new Tienda();

        setTitle("Contiinuo | Iniciar sesión");
        setSize(1050, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel principal = new JPanel(new GridLayout(1, 2));

        // PANEL IZQUIERDO
        principal.add(crearPanelIzquierdo());

        // PANEL DERECHO
        principal.add(crearPanelDerecho());

        add(principal);
    }

    // ==========================================
    // PANEL IZQUIERDO
    // ==========================================

    private JPanel crearPanelIzquierdo() {

        PanelOndas panelIzquierdo = new PanelOndas(true);

        JPanel contenido = new JPanel();

        contenido.setOpaque(false);

        contenido.setLayout(
            new BoxLayout(contenido, BoxLayout.Y_AXIS)
        );

        // LOGO EN TEXTO

        JLabel nombre = new JLabel("CONTIINUO");

        nombre.setFont(
            new Font("Segoe UI", Font.BOLD, 40)
        );

        nombre.setForeground(Color.WHITE);

        nombre.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

        // FRASE

        JLabel frase = new JLabel(
            "Gestiona  •  Organiza  •  Crece"
        );

        frase.setFont(
            new Font("Arial", Font.PLAIN, 17)
        );

        frase.setForeground(
            new Color(210, 225, 255)
        );

        frase.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

        // DESCRIPCIÓN

        JLabel descripcion = new JLabel(
            "<html><div style='text-align:center;'>"
            + "Tu aliado en la gestión de tu negocio,<br>"
            + "con tecnología y eficiencia."
            + "</div></html>"
        );

        descripcion.setFont(
            new Font("Arial", Font.PLAIN, 16)
        );

        descripcion.setForeground(Color.WHITE);

        descripcion.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

        // ORGANIZACIÓN

        contenido.add(nombre);
        contenido.add(Box.createVerticalStrut(18));
        contenido.add(frase);
        contenido.add(Box.createVerticalStrut(30));
        contenido.add(descripcion);

        panelIzquierdo.add(contenido);

        return panelIzquierdo;
    }

    // ==========================================
    // PANEL DERECHO
    // ==========================================

    private JPanel crearPanelDerecho() {

        PanelOndas panelDerecho = new PanelOndas(false);

        JPanel formulario = new JPanel();

        formulario.setOpaque(false);

        formulario.setLayout(
            new BoxLayout(formulario, BoxLayout.Y_AXIS)
        );

        formulario.setPreferredSize(
            new Dimension(350, 480)
        );

        // ======================================
        // TÍTULO
        // ======================================

        JLabel titulo = new JLabel("¡Bienvenido!");

        titulo.setFont(
            new Font("Arial", Font.BOLD, 30)
        );

        titulo.setForeground(TEXTO);

        titulo.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        JLabel subtitulo = new JLabel(
            "Ingresa tus datos para continuar en Contiinuo"
        );

        subtitulo.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );

        subtitulo.setForeground(GRIS);

        subtitulo.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        // ======================================
        // CORREO
        // ======================================

        JLabel etiquetaCorreo = crearEtiqueta(
            "Correo electrónico"
        );

        campoCorreo = crearCampoTexto();

        // ======================================
        // CONTRASEÑA
        // ======================================

        JLabel etiquetaContrasena = crearEtiqueta(
            "Contraseña"
        );

        campoContrasena = crearCampoContrasena();

        // ======================================
        // MOSTRAR CONTRASEÑA
        // ======================================

        botonMostrar = new JButton("Mostrar");

        botonMostrar.setFont(
            new Font("Arial", Font.PLAIN, 12)
        );

        botonMostrar.setForeground(AZUL);

        botonMostrar.setBorderPainted(false);
        botonMostrar.setContentAreaFilled(false);
        botonMostrar.setFocusPainted(false);

        botonMostrar.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        botonMostrar.addActionListener(
            e -> mostrarContrasena()
        );

        JPanel filaContrasena = new JPanel(
            new BorderLayout()
        );

        filaContrasena.setOpaque(false);

        filaContrasena.add(
            campoContrasena,
            BorderLayout.CENTER
        );

        filaContrasena.add(
            botonMostrar,
            BorderLayout.EAST
        );

        filaContrasena.setMaximumSize(
            new Dimension(420, 38)
        );

        filaContrasena.setPreferredSize(
            new Dimension(420, 38)
        );

        filaContrasena.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        // ======================================
        // RECORDAR CORREO
        // ======================================

        recordarCorreo = new JCheckBox(
            "Recordar mi correo"
        );

        recordarCorreo.setFont(
            new Font("Arial", Font.PLAIN, 12)
        );

        recordarCorreo.setForeground(GRIS);

        recordarCorreo.setOpaque(false);

        recordarCorreo.setFocusPainted(false);

        recordarCorreo.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        // ======================================
        // RECUPERAR CONTRASEÑA
        // ======================================

        JButton botonRecuperar = new JButton(
            "¿Olvidaste tu contraseña?"
        );

        botonRecuperar.setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        botonRecuperar.setForeground(AZUL);

        botonRecuperar.setBorderPainted(false);
        botonRecuperar.setContentAreaFilled(false);
        botonRecuperar.setFocusPainted(false);

        botonRecuperar.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        botonRecuperar.addActionListener(e -> {

            VentanaCambioContrasena ventana =
                new VentanaCambioContrasena(this, tienda);

            ventana.setVisible(true);

            setVisible(false);
        });

        // FILA DE RECORDAR Y RECUPERAR

        JPanel filaOpciones = new JPanel(
            new BorderLayout()
        );

        filaOpciones.setOpaque(false);

        filaOpciones.add(
            recordarCorreo,
            BorderLayout.WEST
        );

        filaOpciones.add(
            botonRecuperar,
            BorderLayout.EAST
        );

        filaOpciones.setMaximumSize(
            new Dimension(420, 35)
        );

        filaOpciones.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        // ======================================
        // BOTÓN INICIAR SESIÓN
        // ======================================

        JButton botonIniciar = crearBoton(
            "INICIAR SESIÓN"
        );

        botonIniciar.addActionListener(
            e -> iniciarSesion()
        );

        // ======================================
        // CREAR CUENTA
        // ======================================

        JPanel filaRegistro = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 5, 0)
        );

        filaRegistro.setOpaque(false);

        JLabel pregunta = new JLabel(
            "¿No tienes una cuenta?"
        );

        pregunta.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );

        pregunta.setForeground(GRIS);

        JButton botonRegistro = new JButton(
            "Crear cuenta"
        );

        botonRegistro.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        botonRegistro.setForeground(AZUL);

        botonRegistro.setBorderPainted(false);
        botonRegistro.setContentAreaFilled(false);
        botonRegistro.setFocusPainted(false);

        botonRegistro.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        botonRegistro.addActionListener(e -> {

            VentanaRegistro ventana =
                new VentanaRegistro(this, tienda);

            ventana.setVisible(true);

            setVisible(false);
        });

        filaRegistro.add(pregunta);
        filaRegistro.add(botonRegistro);

        filaRegistro.setMaximumSize(
            new Dimension(420, 30)
        );

        filaRegistro.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        // ======================================
        // ORGANIZACIÓN DEL FORMULARIO
        // ======================================

        formulario.add(titulo);
        formulario.add(Box.createVerticalStrut(8));

        formulario.add(subtitulo);
        formulario.add(Box.createVerticalStrut(30));

        formulario.add(etiquetaCorreo);
        formulario.add(Box.createVerticalStrut(7));

        formulario.add(campoCorreo);
        formulario.add(Box.createVerticalStrut(20));

        formulario.add(etiquetaContrasena);
        formulario.add(Box.createVerticalStrut(7));

        formulario.add(filaContrasena);
        formulario.add(Box.createVerticalStrut(12));

        formulario.add(filaOpciones);
        formulario.add(Box.createVerticalStrut(25));

        formulario.add(botonIniciar);
        formulario.add(Box.createVerticalStrut(25));

        formulario.add(filaRegistro);

        // ======================================
        // POSICIÓN DEL FORMULARIO
        // ======================================

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;

        gbc.anchor = GridBagConstraints.WEST;

        gbc.insets = new Insets(50, 0, 0, 0);

        panelDerecho.add(formulario, gbc);

        return panelDerecho;
    }

    // ==========================================
    // CREAR ETIQUETAS
    // ==========================================

    private JLabel crearEtiqueta(String texto) {

        JLabel etiqueta = new JLabel(texto);

        etiqueta.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        etiqueta.setForeground(TEXTO);

        etiqueta.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        return etiqueta;
    }

    // ==========================================
    // CAMPO DE TEXTO
    // ==========================================

    private JTextField crearCampoTexto() {

        JTextField campo = new JTextField();

        campo.setFont(
            new Font("Arial", Font.PLAIN, 15)
        );

        campo.setForeground(TEXTO);

        campo.setBackground(Color.WHITE);

        campo.setBorder(
            BorderFactory.createCompoundBorder(
                new LineBorder(BORDE, 1, true),
                new EmptyBorder(5, 10, 5, 10)
            )
        );

        campo.setPreferredSize(
            new Dimension(420, 38)
        );

        campo.setMaximumSize(
            new Dimension(420, 38)
        );

        campo.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        return campo;
    }

    // ==========================================
    // CAMPO DE CONTRASEÑA
    // ==========================================

    private JPasswordField crearCampoContrasena() {

        JPasswordField campo = new JPasswordField();

        campo.setFont(
            new Font("Arial", Font.PLAIN, 15)
        );

        campo.setForeground(TEXTO);

        campo.setBackground(Color.WHITE);

        campo.setBorder(
            BorderFactory.createCompoundBorder(
                new LineBorder(BORDE, 1, true),
                new EmptyBorder(5, 10, 5, 10)
            )
        );

        campo.setPreferredSize(
            new Dimension(420, 38)
        );

        campo.setMaximumSize(
            new Dimension(420, 38)
        );

        campo.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        return campo;
    }

    // ==========================================
    // BOTÓN PRINCIPAL
    // ==========================================

    private JButton crearBoton(String texto) {

    JButton boton = new JButton(texto);

    boton.setBackground(AZUL_OSCURO);
    boton.setForeground(Color.WHITE);
    boton.setFont(new Font("Segoe UI", Font.BOLD, 14));

    boton.setFocusPainted(false);
    boton.setBorderPainted(false);
    boton.setOpaque(true);
    boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    boton.setPreferredSize(new Dimension(420, 45));
    boton.setMaximumSize(new Dimension(420, 45));
    boton.setAlignmentX(Component.LEFT_ALIGNMENT);

    // EFECTO AL PASAR EL MOUSE

    boton.addMouseListener(new java.awt.event.MouseAdapter() {

        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {

            boton.setBackground(AZUL);
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {

            boton.setBackground(AZUL_OSCURO);
        }
    });

    return boton;
}

    // ==========================================
    // MOSTRAR / OCULTAR CONTRASEÑA
    // ==========================================

    private void mostrarContrasena() {

        if (contrasenaVisible) {

            campoContrasena.setEchoChar('•');

            botonMostrar.setText("Mostrar");

            contrasenaVisible = false;

        } else {

            campoContrasena.setEchoChar((char) 0);

            botonMostrar.setText("Ocultar");

            contrasenaVisible = true;
        }
    }

    // ==========================================
    // INICIAR SESIÓN
    // ==========================================

    private void iniciarSesion() {

        String correo = campoCorreo.getText().trim();

        String contrasena = new String(
            campoContrasena.getPassword()
        );

        if (correo.isEmpty() || contrasena.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Debes ingresar tu correo y contraseña.",
                "Campos incompletos",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (tienda.autenticarUsuario(correo, contrasena)) {
            VentanaPrincipal principal = new VentanaPrincipal(tienda);
            principal.setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Correo o contraseña incorrectos.\n"
                + "Usuario por defecto: admin@contiinuo.com / admin1234",
                "Acceso denegado",
                JOptionPane.ERROR_MESSAGE
            );
            campoContrasena.requestFocus();
        }
    }

    // ==========================================
    // PANEL DECORATIVO CON ONDAS Y LOGO
    // ==========================================

    private class PanelOndas extends JPanel {

        private final boolean oscuro;

        private Image logoFondo;

        public PanelOndas(boolean oscuro) {

            this.oscuro = oscuro;

            setLayout(new GridBagLayout());

            // CARGAR LOGO

            try {

                URL recurso = getClass().getResource(
                    "/recursos/logo_contiinuo.png"
                );

                if (recurso != null) {

                    logoFondo = ImageIO.read(recurso);

                } else {

                    System.out.println(
                        "No se encontró logo_contiinuo.png"
                    );
                }

            } catch (IOException e) {

                System.out.println(
                    "No se pudo cargar el logo de Contiinuo."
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
            // PANEL IZQUIERDO
            // ==================================

            if (oscuro) {

                // FONDO AZUL OSCURO

                g2.setColor(AZUL_OSCURO);

                g2.fillRect(0, 0, ancho, alto);

                // CÍRCULO SUPERIOR

                g2.setColor(
                    new Color(30, 85, 170, 45)
                );

                g2.fill(
                    new Ellipse2D.Double(
                        -ancho * 0.45,
                        -alto * 0.30,
                        ancho * 1.10,
                        alto * 0.65
                    )
                );

                // ONDA INFERIOR PRINCIPAL

                g2.setColor(
                    new Color(0, 75, 180, 100)
                );

                g2.fill(
                    new Ellipse2D.Double(
                        -ancho * 0.25,
                        alto * 0.78,
                        ancho * 1.50,
                        alto * 0.48
                    )
                );

                // SEGUNDA ONDA

                g2.setColor(
                    new Color(0, 145, 255, 65)
                );

                g2.fill(
                    new Ellipse2D.Double(
                        ancho * 0.35,
                        alto * 0.87,
                        ancho * 0.95,
                        alto * 0.35
                    )
                );

                // LOGO COMO MARCA DE AGUA

                if (logoFondo != null) {

                    Graphics2D gLogo =
                        (Graphics2D) g2.create();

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
                // PANEL DERECHO
                // ==================================

                // FONDO BLANCO

                g2.setColor(Color.WHITE);

                g2.fillRect(0, 0, ancho, alto);

                // ESQUINA SUPERIOR DERECHA

                g2.setColor(
                    new Color(90, 165, 255, 25)
                );

                g2.fill(
                    new Ellipse2D.Double(
                        ancho * 0.67,
                        -alto * 0.25,
                        ancho * 0.70,
                        alto * 0.45
                    )
                );

                g2.setColor(
                    new Color(0, 120, 255, 18)
                );

                g2.fill(
                    new Ellipse2D.Double(
                        ancho * 0.82,
                        -alto * 0.15,
                        ancho * 0.50,
                        alto * 0.30
                    )
                );

                // ESQUINA INFERIOR DERECHA

                g2.setColor(
                    new Color(90, 165, 255, 30)
                );

                g2.fill(
                    new Ellipse2D.Double(
                        ancho * 0.60,
                        alto * 0.85,
                        ancho * 0.80,
                        alto * 0.40
                    )
                );

                g2.setColor(
                    new Color(0, 120, 255, 20)
                );

                g2.fill(
                    new Ellipse2D.Double(
                        ancho * 0.80,
                        alto * 0.92,
                        ancho * 0.50,
                        alto * 0.25
                    )
                );
            }

            g2.dispose();
        }
    }

    // ==========================================
    // EJECUCIÓN
    // ==========================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new VentanaLogin().setVisible(true);

        });
    }
}