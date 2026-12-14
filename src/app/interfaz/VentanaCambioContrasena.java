package interfaz;

import javax.swing.*;
import java.awt.*;

public class VentanaCambioContrasena extends JFrame {

    private JTextField campoCorreo;
    private JPasswordField campoNuevaContrasena;
    private JPasswordField campoConfirmarContrasena;

    private JFrame ventanaAnterior;

    public VentanaCambioContrasena(JFrame ventanaAnterior) {

        this.ventanaAnterior = ventanaAnterior;

        setTitle("Contiinuo | Cambiar contraseña");
        setSize(1050, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel principal = new JPanel(new GridLayout(1, 2));

        // PANEL IZQUIERDO
        JPanel panelIzquierdo = new JPanel(new GridBagLayout());
        panelIzquierdo.setBackground(new Color(17, 35, 75));

        JPanel contenido = new JPanel();
        contenido.setOpaque(false);
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));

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
        formulario.setLayout(new BoxLayout(formulario, BoxLayout.Y_AXIS));
        formulario.setPreferredSize(new Dimension(420, 430));
        formulario.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 40));

        // TITULO
        JLabel titulo = new JLabel("Cambiar contraseña");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(new Color(25, 40, 70));

        JLabel subtitulo = new JLabel(
            "Ingresa tu correo y establece una nueva contraseña."
        );
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitulo.setForeground(Color.GRAY);

        // CORREO
        JLabel etiquetaCorreo = new JLabel("Correo electrónico");
        etiquetaCorreo.setFont(new Font("Arial", Font.BOLD, 14));

        campoCorreo = new JTextField();
        campoCorreo.setFont(new Font("Arial", Font.PLAIN, 15));

        // NUEVA CONTRASEÑA
        JLabel etiquetaNueva = new JLabel("Nueva contraseña");
        etiquetaNueva.setFont(new Font("Arial", Font.BOLD, 14));

        campoNuevaContrasena = new JPasswordField();
        campoNuevaContrasena.setFont(new Font("Arial", Font.PLAIN, 15));

        // CONFIRMAR CONTRASEÑA
        JLabel etiquetaConfirmar = new JLabel("Confirmar contraseña");
        etiquetaConfirmar.setFont(new Font("Arial", Font.BOLD, 14));

        campoConfirmarContrasena = new JPasswordField();
        campoConfirmarContrasena.setFont(new Font("Arial", Font.PLAIN, 15));

        // BOTON CAMBIAR
        JButton botonCambiar = new JButton("CAMBIAR CONTRASEÑA");
        botonCambiar.setBackground(new Color(25, 55, 110));
        botonCambiar.setForeground(Color.WHITE);
        botonCambiar.setFont(new Font("Arial", Font.BOLD, 15));
        botonCambiar.setFocusPainted(false);
        botonCambiar.setMaximumSize(new Dimension(420, 45));

        botonCambiar.addActionListener(e -> cambiarContrasena());

        // REGRESAR
        JPanel filaRegreso = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 5, 0)
        );
        filaRegreso.setBackground(Color.WHITE);

        JLabel pregunta = new JLabel("¿Recordaste tu contraseña?");

        JButton botonRegresar = new JButton("Iniciar sesión");
        botonRegresar.setForeground(new Color(30, 80, 160));
        botonRegresar.setBorderPainted(false);
        botonRegresar.setContentAreaFilled(false);

        botonRegresar.addActionListener(e -> {

            if (ventanaAnterior != null) {
                ventanaAnterior.setVisible(true);
            }

            dispose();
        });

        filaRegreso.add(pregunta);
        filaRegreso.add(botonRegresar);

        // AGREGAR COMPONENTES
        formulario.add(titulo);
        formulario.add(Box.createVerticalStrut(10));

        formulario.add(subtitulo);
        formulario.add(Box.createVerticalStrut(30));

        formulario.add(etiquetaCorreo);
        formulario.add(Box.createVerticalStrut(6));
        formulario.add(campoCorreo);
        formulario.add(Box.createVerticalStrut(20));

        formulario.add(etiquetaNueva);
        formulario.add(Box.createVerticalStrut(6));
        formulario.add(campoNuevaContrasena);
        formulario.add(Box.createVerticalStrut(20));

        formulario.add(etiquetaConfirmar);
        formulario.add(Box.createVerticalStrut(6));
        formulario.add(campoConfirmarContrasena);
        formulario.add(Box.createVerticalStrut(30));

        formulario.add(botonCambiar);
        formulario.add(Box.createVerticalStrut(20));

        formulario.add(filaRegreso);

        // DIMENSIONES

        

        Dimension dimensionCampo = new Dimension(420, 40);

        campoCorreo.setMaximumSize(dimensionCampo);
        campoNuevaContrasena.setMaximumSize(dimensionCampo);
        campoConfirmarContrasena.setMaximumSize(dimensionCampo);

        campoCorreo.setAlignmentX(Component.LEFT_ALIGNMENT);
        campoNuevaContrasena.setAlignmentX(Component.LEFT_ALIGNMENT);
        campoConfirmarContrasena.setAlignmentX(Component.LEFT_ALIGNMENT);

        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        etiquetaCorreo.setAlignmentX(Component.LEFT_ALIGNMENT);
        etiquetaNueva.setAlignmentX(Component.LEFT_ALIGNMENT);
        etiquetaConfirmar.setAlignmentX(Component.LEFT_ALIGNMENT);

        campoCorreo.setAlignmentX(Component.LEFT_ALIGNMENT);
        campoNuevaContrasena.setAlignmentX(Component.LEFT_ALIGNMENT);
        campoConfirmarContrasena.setAlignmentX(Component.LEFT_ALIGNMENT);

        botonCambiar.setAlignmentX(Component.LEFT_ALIGNMENT);

        filaRegreso.setAlignmentX(Component.LEFT_ALIGNMENT);
        filaRegreso.setMaximumSize(new Dimension(420, 30));

        // MOSTRAR
        panelDerecho.add(formulario);

        principal.add(panelIzquierdo);
        principal.add(panelDerecho);

        add(principal);
    }

    // VALIDAR CAMBIO DE CONTRASEÑA
    private void cambiarContrasena() {

        String correo = campoCorreo.getText().trim();

        String nueva = new String(
            campoNuevaContrasena.getPassword()
        );

        String confirmar = new String(
            campoConfirmarContrasena.getPassword()
        );

        if (correo.isEmpty() || nueva.isEmpty() || confirmar.isEmpty()) {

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

        if (nueva.length() < 8) {

            JOptionPane.showMessageDialog(
                this,
                "La contraseña debe tener al menos 8 caracteres."
            );

            return;
        }

        if (!nueva.equals(confirmar)) {

            JOptionPane.showMessageDialog(
                this,
                "Las contraseñas no coinciden."
            );

            return;
        }

        JOptionPane.showMessageDialog(
            this,
            "Los datos fueron validados correctamente.\n"
            + "Falta conectar el cambio con la base de datos."
        );
    }

    // EJECUTAR DIRECTAMENTE
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new VentanaCambioContrasena(null).setVisible(true);
        });
    }
}
