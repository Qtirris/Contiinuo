package interfaz;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import servicio.Tienda; 

public class VentanaPrincipal extends JFrame {

    private final Color AZUL_OSCURO = new Color(25, 48, 85);
    private final Color AZUL = new Color(30, 105, 210);
    private final Color FONDO = new Color(245, 247, 251);
    private final Color TEXTO = new Color(35, 45, 65);

    private JPanel panelContenido;
    private CardLayout cardLayout;

    private JButton botonActivo;

    //Instancia principal del negocio
    private final Tienda tienda = new Tienda();

    public VentanaPrincipal() {

        setTitle("Contiinuo | Sistema de gestión");
        setSize(1250, 780);
        setMinimumSize(new Dimension(1100, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel principal = new JPanel(new BorderLayout());
        principal.setBackground(FONDO);

        // BARRA LATERAL
        principal.add(crearBarraLateral(), BorderLayout.WEST);

        // PANEL DERECHO
        JPanel panelDerecho = new JPanel(new BorderLayout());
        panelDerecho.setBackground(FONDO);

        panelDerecho.add(crearBarraSuperior(), BorderLayout.NORTH);

        // CONTENIDO CENTRAL
        cardLayout = new CardLayout();
        panelContenido = new JPanel(cardLayout);
        panelContenido.setBackground(FONDO);

        panelContenido.add(crearPanelInicio(), "Inicio");

        // INVENTARIO CONECTADO
        panelContenido.add(
        new PanelInventario(tienda.getInventario()),
        "Inventario"
        );
        
        panelContenido.add(new PanelVentas(tienda), "Ventas");

        panelContenido.add(new PanelCompras(tienda), "Compras");

        panelContenido.add(crearPanelModulo("Caja"), "Caja");
        panelContenido.add(crearPanelModulo("Contabilidad"), "Contabilidad");
        panelContenido.add(crearPanelModulo("Buscar"), "Buscar");
        panelContenido.add(crearPanelModulo("Cierre del día"), "Cierre");

        panelDerecho.add(panelContenido, BorderLayout.CENTER);

        principal.add(panelDerecho, BorderLayout.CENTER);

        add(principal);

        mostrarModulo("Inicio");
    }

    // ==========================================
    // BARRA LATERAL
    // ==========================================

    private JPanel crearBarraLateral() {

        JPanel barra = new JPanel();
        barra.setPreferredSize(new Dimension(235, 0));
        barra.setBackground(AZUL_OSCURO);
        barra.setLayout(new BoxLayout(barra, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("CONTIIINUO");
        logo.setFont(new Font("Arial", Font.BOLD, 25));
        logo.setForeground(Color.WHITE);
        logo.setBorder(new EmptyBorder(30, 25, 35, 10));
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        barra.add(logo);

        agregarBotonMenu(barra, "⌂", "Inicio", "Inicio");
        agregarBotonMenu(barra, "▣", "Inventario", "Inventario");
        agregarBotonMenu(barra, "🛒", "Ventas", "Ventas");
        agregarBotonMenu(barra, "▤", "Compras", "Compras");
        agregarBotonMenu(barra, "▦", "Caja", "Caja");
        agregarBotonMenu(barra, "▥", "Contabilidad", "Contabilidad");
        agregarBotonMenu(barra, "⌕", "Buscar", "Buscar");
        agregarBotonMenu(barra, "◷", "Cierre del día", "Cierre");

        barra.add(Box.createVerticalGlue());

        JSeparator separador = new JSeparator();
        separador.setForeground(new Color(110, 130, 160));
        separador.setMaximumSize(new Dimension(190, 1));

        barra.add(separador);

        JButton salir = crearBotonMenu("⇥", "Cerrar sesión");
        salir.addActionListener(e -> {

            int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Deseas cerrar sesión?",
                "Cerrar sesión",
                JOptionPane.YES_NO_OPTION
            );

            if (respuesta == JOptionPane.YES_OPTION) {
                new VentanaLogin().setVisible(true);
                dispose();
            }
        });

        barra.add(salir);
        barra.add(Box.createVerticalStrut(25));

        return barra;
    }

    private void agregarBotonMenu(
        JPanel barra,
        String icono,
        String texto,
        String modulo
    ) {

        JButton boton = crearBotonMenu(icono, texto);

        boton.addActionListener(e -> mostrarModulo(modulo));

        barra.add(boton);
    }

    private JButton crearBotonMenu(String icono, String texto) {

        JButton boton = new JButton(icono + "    " + texto);

        boton.setFont(new Font("Arial", Font.BOLD, 15));
        boton.setForeground(Color.WHITE);
        boton.setBackground(AZUL_OSCURO);
        boton.setHorizontalAlignment(SwingConstants.LEFT);

        boton.setMaximumSize(new Dimension(235, 52));
        boton.setPreferredSize(new Dimension(235, 52));

        boton.setBorder(new EmptyBorder(0, 25, 0, 10));
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return boton;
    }

    // ==========================================
    // BARRA SUPERIOR
    // ==========================================

    private JPanel crearBarraSuperior() {

        JPanel barra = new JPanel(new BorderLayout());
        barra.setBackground(Color.WHITE);
        barra.setPreferredSize(new Dimension(0, 75));
        barra.setBorder(BorderFactory.createMatteBorder(
            0, 0, 1, 0, new Color(225, 230, 238)
        ));

        JPanel izquierda = new JPanel(new FlowLayout(
            FlowLayout.LEFT, 20, 20
        ));
        izquierda.setBackground(Color.WHITE);

        JLabel logo = new JLabel("C");
        logo.setFont(new Font("Arial", Font.BOLD, 28));
        logo.setForeground(AZUL);

        JLabel nombreUsuario = new JLabel("Bienvenido a Contiinuo");
        nombreUsuario.setFont(new Font("Arial", Font.PLAIN, 16));
        nombreUsuario.setForeground(TEXTO);

        izquierda.add(logo);
        izquierda.add(nombreUsuario);

        JPanel derecha = new JPanel(new FlowLayout(
            FlowLayout.RIGHT, 15, 17
        ));
        derecha.setBackground(Color.WHITE);

        JButton ayuda = new JButton("Ayuda  ▾");
        JButton configuracion = new JButton("⚙");
        JButton usuario = new JButton("●  Administrador  ▾");

        estilizarBotonSuperior(ayuda);
        estilizarBotonSuperior(configuracion);
        estilizarBotonSuperior(usuario);

        ayuda.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                "Bienvenido al centro de ayuda de Contiinuo."
            )
        );

        configuracion.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                "Configuración próximamente."
            )
        );

        usuario.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                "Usuario: Administrador"
            )
        );

        derecha.add(ayuda);
        derecha.add(configuracion);
        derecha.add(usuario);

        barra.add(izquierda, BorderLayout.WEST);
        barra.add(derecha, BorderLayout.EAST);

        return barra;
    }

    private void estilizarBotonSuperior(JButton boton) {

        boton.setFont(new Font("Arial", Font.PLAIN, 14));
        boton.setForeground(AZUL_OSCURO);
        boton.setBackground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // ==========================================
    // PANEL DE INICIO
    // ==========================================

    private JPanel crearPanelInicio() {

        JPanel inicio = new JPanel(new BorderLayout(0, 25));
        inicio.setBackground(FONDO);
        inicio.setBorder(new EmptyBorder(30, 35, 30, 35));

        // ENCABEZADO
        JPanel encabezado = new JPanel();
        encabezado.setBackground(FONDO);
        encabezado.setLayout(new BoxLayout(
            encabezado, BoxLayout.Y_AXIS
        ));

        JLabel titulo = new JLabel("Inicio");
        titulo.setFont(new Font("Arial", Font.BOLD, 30));
        titulo.setForeground(TEXTO);

        JLabel subtitulo = new JLabel(
            "Administra tu negocio desde un solo lugar."
        );
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitulo.setForeground(new Color(115, 125, 145));

        encabezado.add(titulo);
        encabezado.add(Box.createVerticalStrut(7));
        encabezado.add(subtitulo);

        inicio.add(encabezado, BorderLayout.NORTH);

        // CONTENIDO
        JPanel contenido = new JPanel();
        contenido.setBackground(FONDO);
        contenido.setLayout(new BoxLayout(
            contenido, BoxLayout.Y_AXIS
        ));

        // TARJETAS DE INFORMACIÓN
        JPanel estadisticas = new JPanel(new GridLayout(1, 4, 18, 0));
        estadisticas.setBackground(FONDO);
        estadisticas.setMaximumSize(new Dimension(2000, 125));
        estadisticas.setAlignmentX(Component.LEFT_ALIGNMENT);  // nuevo para alinear a la izquierda

        estadisticas.add(crearTarjeta(
            "Ventas del día", "$ 0", "Ingresos registrados"
        ));

        estadisticas.add(crearTarjeta(
            "Productos", "0", "Productos registrados"
        ));

        estadisticas.add(crearTarjeta(
            "Facturas", "0", "Facturas realizadas"
        ));

        estadisticas.add(crearTarjeta(
            "Compras", "$ 0", "Compras registradas"
        ));

        contenido.add(estadisticas);
        contenido.add(Box.createVerticalStrut(30));

        // ACCESOS DIRECTOS
        JLabel tituloAccesos = new JLabel("Accesos directos");
        tituloAccesos.setFont(new Font("Arial", Font.BOLD, 21));
        tituloAccesos.setForeground(TEXTO);
        tituloAccesos.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        contenido.add(tituloAccesos);
        contenido.add(Box.createVerticalStrut(18));

        JPanel accesos = new JPanel(new GridLayout(1, 4, 18, 0));
        accesos.setBackground(FONDO);
        accesos.setMaximumSize(new Dimension(2000, 190));
        accesos.setAlignmentX(Component.LEFT_ALIGNMENT); // nuevo para alinear a la izquierda

        accesos.add(crearAcceso(
            "＋", "Crear una factura", "Ventas"
        ));

        accesos.add(crearAcceso(
            "▣", "Crear un producto", "Inventario"
        ));

        accesos.add(crearAcceso(
            "▤", "Registrar una compra", "Compras"
        ));

        accesos.add(crearAcceso(
            "$", "Abrir caja", "Caja"
        ));

        contenido.add(accesos);

        inicio.add(contenido, BorderLayout.CENTER);

        return inicio;
    }

    // ==========================================
    // TARJETAS DE ESTADÍSTICAS
    // ==========================================

    private JPanel crearTarjeta(
        String titulo,
        String valor,
        String descripcion
    ) {

        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(new BoxLayout(
            tarjeta, BoxLayout.Y_AXIS
        ));

        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(230, 234, 241)
            ),
            new EmptyBorder(15, 18, 15, 10)
        ));

        JLabel nombre = new JLabel(titulo);
        nombre.setFont(new Font("Arial", Font.PLAIN, 14));
        nombre.setForeground(new Color(110, 120, 140));

        JLabel numero = new JLabel(valor);
        numero.setFont(new Font("Arial", Font.BOLD, 25));
        numero.setForeground(AZUL_OSCURO);

        JLabel detalle = new JLabel(descripcion);
        detalle.setFont(new Font("Arial", Font.PLAIN, 12));
        detalle.setForeground(Color.GRAY);

        tarjeta.add(nombre);
        tarjeta.add(Box.createVerticalStrut(10));
        tarjeta.add(numero);
        tarjeta.add(Box.createVerticalStrut(5));
        tarjeta.add(detalle);

        return tarjeta;
    }

    // ==========================================
    // ACCESOS DIRECTOS
    // ==========================================

    private JButton crearAcceso(
        String icono,
        String texto,
        String modulo
    ) {

        JButton tarjeta = new JButton(
            "<html><center><font size='6'>" +
            icono +
            "</font><br><br><b>" +
            texto +
            "</b></center></html>"
        );

        tarjeta.setFont(new Font("Arial", Font.PLAIN, 15));
        tarjeta.setForeground(AZUL_OSCURO);
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setFocusPainted(false);
        tarjeta.setBorder(BorderFactory.createLineBorder(
            new Color(225, 230, 238)
        ));

        tarjeta.setCursor(new Cursor(Cursor.HAND_CURSOR));

        tarjeta.addActionListener(e -> mostrarModulo(modulo));

        return tarjeta;
    }

    // ==========================================
    // PANELES PROVISIONALES DE LOS MÓDULOS
    // ==========================================

    private JPanel crearPanelModulo(String nombre) {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(FONDO);
        panel.setBorder(new EmptyBorder(35, 40, 35, 40));

        JLabel titulo = new JLabel(nombre);
        titulo.setFont(new Font("Arial", Font.BOLD, 30));
        titulo.setForeground(TEXTO);

        JLabel mensaje = new JLabel(
            "El módulo de " + nombre +
            " se desarrollará en el siguiente paso."
        );

        mensaje.setFont(new Font("Arial", Font.PLAIN, 16));
        mensaje.setForeground(Color.GRAY);

        JPanel contenido = new JPanel();
        contenido.setBackground(Color.WHITE);
        contenido.setLayout(new BoxLayout(
            contenido, BoxLayout.Y_AXIS
        ));
        contenido.setBorder(new EmptyBorder(30, 30, 30, 30));

        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        mensaje.setAlignmentX(Component.LEFT_ALIGNMENT);

        contenido.add(titulo);
        contenido.add(Box.createVerticalStrut(20));
        contenido.add(mensaje);

        panel.add(contenido, BorderLayout.CENTER);

        return panel;
    }

    // ==========================================
    // CAMBIAR DE MÓDULO
    // ==========================================

    private void mostrarModulo(String modulo) {

        cardLayout.show(panelContenido, modulo);
    }

    // ==========================================
    // EJECUTAR
    // ==========================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new VentanaPrincipal().setVisible(true);
        });
    }
}