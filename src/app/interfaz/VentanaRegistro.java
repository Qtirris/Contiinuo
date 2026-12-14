package interfaz;

import javax.swing.*;
import java.awt.*;

public class VentanaRegistro extends JFrame {

    private JTextField campoNombre;
    private JTextField campoCorreo;
    private JTextField campoTelefono;
    private JPasswordField campoContrasena;

    private JFrame ventanaAnterior;

    public VentanaRegistro(JFrame ventanaAnterior) {

        this.ventanaAnterior = ventanaAnterior;

        setTitle("Contiinuo | Crear cuenta");
        setSize(1050, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal
        JPanel principal = new JPanel(new GridLayout(1, 2));

        // PANEL IZQUIERDO
        JPanel panelIzquierdo = new JPanel(new GridBagLayout());
        panelIzquierdo.setBackground(new Color(17, 35, 75));

        JPanel contenido = new JPanel();
        contenido.setOpaque(false);
        contenido.setLayout(
            new BoxLayout(contenido, BoxLayout.Y_AXIS)
        );

        JLabel logo = new JLabel("CONTIIINUO");
        logo.setFont(new Font("Arial", Font.BOLD, 36));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel frase = new JLabel("Todo tu negocio, en un solo lugar.");
        frase.setFont(new Font("Arial", Font.PLAIN, 16));
        frase.setForeground(Color.WHITE);
        frase.setAlignmentX(Component.CENTER_ALIGNMENT);

        contenido.add(logo);
        contenido.add(Box.createVerticalStrut(20));
        contenido.add(frase);

        panelIzquierdo.add(contenido);

        // PANEL DERECHO
        JPanel panelDerecho = new JPanel(new GridBagLayout());
        panelDerecho.setBackground(Color.WHITE);

        JPanel formulario = new JPanel();
        formulario.setBackground(Color.WHITE);
        formulario.setLayout(
            new BoxLayout(formulario, BoxLayout.Y_AXIS)
        );

        formulario.setPreferredSize(new Dimension(420, 540));

        // TÍTULO
        JLabel titulo = new JLabel("Crear cuenta");
        titulo.setFont(new Font("Arial", Font.BOLD, 30));
        titulo.setForeground(new Color(25, 40, 70));

        JLabel subtitulo = new JLabel(
            "Regístrate para comenzar a utilizar Contiinuo"
        );
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitulo.setForeground(Color.GRAY);

        // NOMBRE
        JLabel etiquetaNombre = new JLabel("Nombre completo");
        etiquetaNombre.setFont(new Font("Arial", Font.BOLD, 14));

        campoNombre = new JTextField();
        campoNombre.setFont(new Font("Arial", Font.PLAIN, 15));

        // CORREO
        JLabel etiquetaCorreo = new JLabel("Correo electrónico");
        etiquetaCorreo.setFont(new Font("Arial", Font.BOLD, 14));

        campoCorreo = new JTextField();
        campoCorreo.setFont(new Font("Arial", Font.PLAIN, 15));

        // CONTRASEÑA
        JLabel etiquetaContrasena = new JLabel("Contraseña");
        etiquetaContrasena.setFont(new Font("Arial", Font.BOLD, 14));

        campoContrasena = new JPasswordField();
        campoContrasena.setFont(new Font("Arial", Font.PLAIN, 15));

        // TELÉFONO
        JLabel etiquetaTelefono = new JLabel("Número de teléfono");
        etiquetaTelefono.setFont(new Font("Arial", Font.BOLD, 14));

        campoTelefono = new JTextField();
        campoTelefono.setFont(new Font("Arial", Font.PLAIN, 15));

        // BOTÓN CREAR CUENTA
        JButton botonCrear = new JButton("CREAR CUENTA");
        botonCrear.setBackground(new Color(25, 55, 110));
        botonCrear.setForeground(Color.WHITE);
        botonCrear.setFont(new Font("Arial", Font.BOLD, 15));
        botonCrear.setFocusPainted(false);
        botonCrear.setMaximumSize(new Dimension(420, 45));

        botonCrear.addActionListener(e -> crearCuenta());

        // REGRESAR AL LOGIN
        JPanel filaRegreso = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 5, 0)
        );
        filaRegreso.setBackground(Color.WHITE);

        JLabel pregunta = new JLabel("¿Ya tienes una cuenta?");

        JButton botonRegresar = new JButton("Iniciar sesión");
        botonRegresar.setForeground(new Color(30, 80, 160));
        botonRegresar.setBorderPainted(false);
        botonRegresar.setContentAreaFilled(false);

        botonRegresar.addActionListener(e -> {
            ventanaAnterior.setVisible(true);
            dispose();
        });

        filaRegreso.add(pregunta);
        filaRegreso.add(botonRegresar);

        // AGREGAR COMPONENTES
        formulario.add(titulo);
        formulario.add(Box.createVerticalStrut(8));

        formulario.add(subtitulo);
        formulario.add(Box.createVerticalStrut(25));

        formulario.add(etiquetaNombre);
        formulario.add(Box.createVerticalStrut(6));
        formulario.add(campoNombre);
        formulario.add(Box.createVerticalStrut(15));

        formulario.add(etiquetaCorreo);
        formulario.add(Box.createVerticalStrut(6));
        formulario.add(campoCorreo);
        formulario.add(Box.createVerticalStrut(15));

        formulario.add(etiquetaContrasena);
        formulario.add(Box.createVerticalStrut(6));
        formulario.add(campoContrasena);
        formulario.add(Box.createVerticalStrut(15));

        formulario.add(etiquetaTelefono);
        formulario.add(Box.createVerticalStrut(6));
        formulario.add(campoTelefono);
        formulario.add(Box.createVerticalStrut(25));

        formulario.add(botonCrear);
        formulario.add(Box.createVerticalStrut(20));

        formulario.add(filaRegreso);

        // DIMENSIONES DE LOS CAMPOS
        Dimension dimensionCampo = new Dimension(420, 38);

        campoNombre.setMaximumSize(dimensionCampo);
        campoCorreo.setMaximumSize(dimensionCampo);
        campoContrasena.setMaximumSize(dimensionCampo);
        campoTelefono.setMaximumSize(dimensionCampo);

        campoNombre.setAlignmentX(Component.LEFT_ALIGNMENT);
        campoCorreo.setAlignmentX(Component.LEFT_ALIGNMENT);
        campoContrasena.setAlignmentX(Component.LEFT_ALIGNMENT);
        campoTelefono.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Alineacion del formulario de registro de cuenta nueva
        etiquetaNombre.setAlignmentX(Component.LEFT_ALIGNMENT);
        etiquetaCorreo.setAlignmentX(Component.LEFT_ALIGNMENT);
        etiquetaContrasena.setAlignmentX(Component.LEFT_ALIGNMENT);
        etiquetaTelefono.setAlignmentX(Component.LEFT_ALIGNMENT);

        botonCrear.setAlignmentX(Component.LEFT_ALIGNMENT);

        filaRegreso.setAlignmentX(Component.LEFT_ALIGNMENT);
        filaRegreso.setMaximumSize(new Dimension(420, 30));

        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        // MOSTRAR FORMULARIO
        panelDerecho.add(formulario);

        principal.add(panelIzquierdo);
        principal.add(panelDerecho);

        add(principal);
    }

    // VALIDAR REGISTRO
    private void crearCuenta() {

        String nombre = campoNombre.getText().trim();
        String correo = campoCorreo.getText().trim();
        String contrasena = new String(
            campoContrasena.getPassword()
        );
        String telefono = campoTelefono.getText().trim();

        if (nombre.isEmpty() || correo.isEmpty()
                || contrasena.isEmpty() || telefono.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Debes completar todos los campos."
            );
            return;
        }

        if (!correo.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            JOptionPane.showMessageDialog(
                this,
                "Ingresa un correo electrónico válido."
            );
            return;
        }

        if (contrasena.length() < 8) {

            JOptionPane.showMessageDialog(
                this,
                "La contraseña debe tener al menos 8 caracteres."
            );
            return;
        }

        if (!telefono.matches("\\d{7,15}")) {

            JOptionPane.showMessageDialog(
                this,
                "Ingresa un número de teléfono válido."
            );
            return;
        }

        JOptionPane.showMessageDialog(
            this,
            "¡Formulario validado correctamente!\n"
            + "El siguiente paso será guardar tu cuenta."
        );
    }
}
