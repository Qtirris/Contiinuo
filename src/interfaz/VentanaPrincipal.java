package interfaz;

// ==========================================
// IMPORTACIONES
// ==========================================

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.net.URL;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import servicio.Tienda;


// ==========================================
// VENTANA PRINCIPAL
// ==========================================

public class VentanaPrincipal extends JFrame {

    // ==========================================
    // COLORES
    // ==========================================

    private final Color AZUL_OSCURO = new Color(25, 48, 85);
    private final Color AZUL = new Color(30, 105, 210);
    private final Color AZUL_HOVER = new Color(37, 64, 105);

    private final Color FONDO = new Color(245, 247, 251);
    private final Color TEXTO = new Color(35, 45, 65);

    private final Color TEXTO_MENU = new Color(225, 233, 245);

    private final Color TEXTO_SECUNDARIO =
        new Color(115, 125, 145);

    private final Color BORDE = new Color(230, 234, 241);


    // ==========================================
    // COMPONENTES
    // ==========================================

    private JPanel panelContenido;

    private CardLayout cardLayout;

    private JButton botonActivo;

    private String moduloActivo;

    private final Map<String, JButton> botonesMenu =
        new HashMap<>();


    // ==========================================
    // INSTANCIA DEL NEGOCIO
    // ==========================================

    private final Tienda tienda;

    private PanelInventario panelInventario;
    private PanelVentas panelVentas;
    private PanelCompras panelCompras;
    private PanelCaja panelCaja;
    private PanelContabilidad panelContabilidad;
    private PanelBuscar panelBuscar;
    private PanelCierreDia panelCierreDia;
    private PanelAdministrador panelAdministrador;

    private JLabel valorVentasDia;
    private JLabel valorProductos;
    private JLabel valorFacturas;
    private JLabel valorGananciaDia;


    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public VentanaPrincipal() {
        this(new Tienda());
    }

    public VentanaPrincipal(Tienda tienda) {

        this.tienda = (tienda != null) ? tienda : new Tienda();

        setTitle("Contiinuo | Sistema de gestión");

        setSize(1250, 780);

        setMinimumSize(new Dimension(1100, 700));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                VentanaPrincipal.this.tienda.guardarProductos();
            }
        });


        // ======================================
        // PANEL PRINCIPAL
        // ======================================

        JPanel principal = new JPanel(new BorderLayout());

        principal.setBackground(FONDO);


        // ======================================
        // BARRA LATERAL
        // ======================================

        principal.add(
            crearBarraLateral(),
            BorderLayout.WEST
        );


        // ======================================
        // PANEL DERECHO
        // ======================================

        JPanel panelDerecho = new JPanel(new BorderLayout());

        panelDerecho.setBackground(FONDO);


        // BARRA SUPERIOR

        panelDerecho.add(
            crearBarraSuperior(),
            BorderLayout.NORTH
        );


        // ======================================
        // CONTENIDO CENTRAL
        // ======================================

        cardLayout = new CardLayout();

        panelContenido = new JPanel(cardLayout);

        panelContenido.setBackground(FONDO);


        // ======================================
        // INICIO ORIGINAL
        // ======================================

        panelContenido.add(
            crearPanelInicio(),
            "Inicio"
        );


        // ======================================
        // MÓDULOS DEL SISTEMA
        // ======================================

        panelInventario = new PanelInventario(this.tienda);
        panelVentas = new PanelVentas(this.tienda);
        panelCompras = new PanelCompras(this.tienda);
        panelCaja = new PanelCaja(this.tienda);
        panelContabilidad = new PanelContabilidad(this.tienda);
        panelBuscar = new PanelBuscar(this.tienda);
        panelCierreDia = new PanelCierreDia(this.tienda);

        panelContenido.add(
            panelInventario,
            "Inventario"
        );

        panelContenido.add(
            panelVentas,
            "Ventas"
        );

        panelContenido.add(
            panelCompras,
            "Compras"
        );

        panelContenido.add(
            panelCaja,
            "Caja"
        );

        panelContenido.add(
            panelContabilidad,
            "Contabilidad"
        );

        panelContenido.add(
            panelBuscar,
            "Buscar"
        );

        panelContenido.add(
            panelCierreDia,
            "Cierre"
        );


        // ======================================
        // MÓDULOS ADICIONALES
        // ======================================

        panelAdministrador = new PanelAdministrador(this.tienda);

        panelContenido.add(
            panelAdministrador,
            "Administrador"
        );

        panelContenido.add(
            new PanelConfiguracion(),
            "Configuracion"
        );

        panelContenido.add(
            new PanelAyuda(),
            "Ayuda"
        );


        // ======================================
        // UNIR PANELES
        // ======================================

        panelDerecho.add(
            panelContenido,
            BorderLayout.CENTER
        );

        principal.add(
            panelDerecho,
            BorderLayout.CENTER
        );

        add(principal);


        // ======================================
        // MÓDULO INICIAL
        // ======================================

        mostrarModulo("Inicio");

    }

        // ==========================================
    // BARRA LATERAL
    // ==========================================

    private JPanel crearBarraLateral() {

        JPanel barra = new JPanel(new BorderLayout());

        barra.setPreferredSize(new Dimension(250, 0));

        barra.setBackground(AZUL_OSCURO);


        // ======================================
        // PARTE SUPERIOR: LOGO ESPIRAL
        // ======================================

        JPanel panelLogo = new JPanel();

        panelLogo.setLayout(new BoxLayout(
            panelLogo,
            BoxLayout.Y_AXIS
        ));

        panelLogo.setBackground(AZUL_OSCURO);

        panelLogo.setBorder(
            new EmptyBorder(30, 15, 25, 15)
        );


        JLabel logo = new JLabel();

        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        URL recursoLogo = getClass().getResource(
            "/recursos/logo_contiinuo.png"
        );

        if (recursoLogo != null) {

            ImageIcon imagen = new ImageIcon(recursoLogo);

            Image imagenEscalada = imagen.getImage()
                .getScaledInstance(
                    100,
                    100,
                    Image.SCALE_SMOOTH
                );

            logo.setIcon(new ImageIcon(imagenEscalada));

        } else {

            logo.setText("∞");

            logo.setFont(
                new Font("Arial", Font.BOLD, 65)
            );

            logo.setForeground(Color.WHITE);

        }


        panelLogo.add(logo);

        barra.add(
            panelLogo,
            BorderLayout.NORTH
        );


        // ======================================
        // MENÚ CENTRAL
        // ======================================

        JPanel menu = new JPanel();

        menu.setLayout(new BoxLayout(
            menu,
            BoxLayout.Y_AXIS
        ));

        menu.setBackground(AZUL_OSCURO);

        menu.setBorder(
            new EmptyBorder(5, 15, 10, 15)
        );


        // BOTONES DEL MENÚ

        agregarBotonMenu(
            menu,
            "inicio",
            "Inicio",
            "Inicio"
        );

        agregarBotonMenu(
            menu,
            "inventario",
            "Inventario",
            "Inventario"
        );

        agregarBotonMenu(
            menu,
            "ventas",
            "Ventas",
            "Ventas"
        );

        agregarBotonMenu(
            menu,
            "compras",
            "Compras",
            "Compras"
        );

        agregarBotonMenu(
            menu,
            "caja",
            "Caja",
            "Caja"
        );

        agregarBotonMenu(
            menu,
            "contabilidad",
            "Contabilidad",
            "Contabilidad"
        );

        agregarBotonMenu(
            menu,
            "buscar",
            "Buscar",
            "Buscar"
        );

        agregarBotonMenu(
            menu,
            "cierre",
            "Cierre del día",
            "Cierre"
        );


        // ESPACIO FLEXIBLE

        menu.add(Box.createVerticalGlue());


        // SCROLL DEL MENÚ

        JScrollPane scroll = new JScrollPane(menu);

        scroll.setBorder(null);

        scroll.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scroll.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scroll.getVerticalScrollBar().setUnitIncrement(15);

        scroll.setBackground(AZUL_OSCURO);

        scroll.getViewport().setBackground(AZUL_OSCURO);


        barra.add(
            scroll,
            BorderLayout.CENTER
        );


        // ======================================
        // PARTE INFERIOR
        // ======================================

        JPanel panelInferior = new JPanel();

        panelInferior.setLayout(new BoxLayout(
            panelInferior,
            BoxLayout.Y_AXIS
        ));

        panelInferior.setBackground(AZUL_OSCURO);

        panelInferior.setBorder(
            new EmptyBorder(10, 15, 22, 15)
        );


        // LÍNEA SEPARADORA

        JSeparator separador = new JSeparator();

        separador.setForeground(
            new Color(75, 95, 125)
        );

        separador.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 1)
        );

        panelInferior.add(separador);

        panelInferior.add(
            Box.createVerticalStrut(15)
        );


        // ======================================
        // CERRAR SESIÓN
        // ======================================

        JButton botonSalir = crearBotonMenu(
            "salir",
            "Cerrar sesión"
        );

        botonSalir.addActionListener(e -> {

            int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Deseas cerrar tu sesión?",
                "Cerrar sesión",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );

            if (respuesta == JOptionPane.YES_OPTION) {

                tienda.guardarProductos();
                new VentanaLogin(tienda).setVisible(true);

                dispose();

            }

        });


        panelInferior.add(botonSalir);

        panelInferior.add(
            Box.createVerticalStrut(22)
        );


        // ======================================
        // LOGO DE LETRAS
        // ======================================

        JLabel letras = new JLabel();

        letras.setAlignmentX(Component.CENTER_ALIGNMENT);

        URL recursoLetras = getClass().getResource(
            "/recursos/letra_contiinuo.png"
        );

        if (recursoLetras != null) {

            ImageIcon imagenLetras = new ImageIcon(recursoLetras);

            Image escalada = imagenLetras.getImage()
                .getScaledInstance(55,
                    42,
                    Image.SCALE_SMOOTH
                );

            letras.setIcon(new ImageIcon(escalada));

        } else {

            letras.setText("CONTIINUO");

            letras.setFont(
                new Font("Arial", Font.BOLD, 20)
            );

            letras.setForeground(Color.WHITE);

        }


        panelInferior.add(letras);

        panelInferior.add(
            Box.createVerticalStrut(5)
        );


        // DESCRIPCIÓN

        JLabel descripcion = new JLabel(
            "Gestión empresarial"
        );

        descripcion.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        descripcion.setFont(
            new Font("Arial", Font.PLAIN, 11)
        );

        descripcion.setForeground(
            new Color(170, 185, 210)
        );


        panelInferior.add(descripcion);


        barra.add(
            panelInferior,
            BorderLayout.SOUTH
        );


        return barra;

    }


    // ==========================================
    // AGREGAR BOTONES AL MENÚ
    // ==========================================

    private void agregarBotonMenu(
        JPanel barra,
        String icono,
        String texto,
        String modulo
    ) {

        JButton boton = crearBotonMenu(
            icono,
            texto
        );

        botonesMenu.put(modulo, boton);

        boton.addActionListener(
            e -> mostrarModulo(modulo)
        );

        barra.add(boton);

    }


    // ==========================================
    // CREAR BOTÓN DEL MENÚ
    // ==========================================

    private JButton crearBotonMenu(
        String icono,
        String texto
    ) {

        JButton boton = new JButton(texto);

        boton.setFont(
            new Font("Arial", Font.PLAIN, 14)
        );

        boton.setForeground(TEXTO_MENU);

        boton.setBackground(AZUL_OSCURO);

        boton.setIcon(
            new IconoMenu(icono, TEXTO_MENU)
        );

        boton.setHorizontalAlignment(
            SwingConstants.LEFT
        );

        boton.setIconTextGap(16);

        boton.setFocusPainted(false);

        boton.setBorder(
            new EmptyBorder(12, 15, 12, 10)
        );

        boton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        boton.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 48)
        );

        boton.setPreferredSize(
            new Dimension(220, 48)
        );

        boton.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        boton.setBorderPainted(false);

        boton.setContentAreaFilled(true);
        boton.setOpaque(true);


        // EFECTO HOVER

        boton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                if (boton != botonActivo) {

                    boton.setBackground(AZUL_HOVER);

                }

            }

            @Override
            public void mouseExited(MouseEvent e) {

                if (boton != botonActivo) {

                    boton.setBackground(AZUL_OSCURO);

                }

            }

        });


        return boton;

    }

        // ==========================================
    // BARRA SUPERIOR
    // ==========================================

    private JPanel crearBarraSuperior() {

        JPanel barra = new JPanel(new BorderLayout());

        barra.setBackground(Color.WHITE);

        barra.setBorder(
            BorderFactory.createCompoundBorder(
                new javax.swing.border.MatteBorder(
                    0, 0, 1, 0, BORDE
                ),
                new EmptyBorder(15, 25, 15, 25)
            )
        );


        // ======================================
        // PARTE IZQUIERDA
        // ======================================

        JPanel panelTitulo = new JPanel();

        panelTitulo.setLayout(
            new BoxLayout(
                panelTitulo,
                BoxLayout.Y_AXIS
            )
        );

        panelTitulo.setBackground(Color.WHITE);


        JLabel titulo = new JLabel(
            "Bienvenido a Contiinuo"
        );

        titulo.setFont(
            new Font("Arial", Font.BOLD, 20)
        );

        titulo.setForeground(TEXTO);


        JLabel subtitulo = new JLabel(
            "Sistema de gestión empresarial"
        );

        subtitulo.setFont(
            new Font("Arial", Font.PLAIN, 12)
        );

        subtitulo.setForeground(TEXTO_SECUNDARIO);


        panelTitulo.add(titulo);

        panelTitulo.add(
            Box.createVerticalStrut(4)
        );

        panelTitulo.add(subtitulo);


        barra.add(
            panelTitulo,
            BorderLayout.WEST
        );


        // ======================================
        // PARTE DERECHA
        // ======================================

        JPanel panelBotones = new JPanel(
            new FlowLayout(
                FlowLayout.RIGHT,
                12,
                5
            )
        );

        panelBotones.setBackground(Color.WHITE);


        // BOTÓN AYUDA

        JButton botonAyuda = crearBotonSuperior(
            "Ayuda",
            "?"
        );

        botonAyuda.addActionListener(
            e -> mostrarModulo("Ayuda")
        );


        // BOTÓN AJUSTES

        JButton botonConfiguracion = crearBotonSuperior(
            "Ajustes",
            "⚙"
        );

        botonConfiguracion.addActionListener(
            e -> mostrarModulo("Configuracion")
        );


        // BOTÓN ADMINISTRADOR

        JButton botonAdministrador = crearBotonSuperior(
            "Administrador",
            "●"
        );

        botonAdministrador.addActionListener(
            e -> mostrarModulo("Administrador")
        );


        panelBotones.add(botonAyuda);

        panelBotones.add(botonConfiguracion);

        panelBotones.add(botonAdministrador);


        barra.add(
            panelBotones,
            BorderLayout.EAST
        );


        return barra;

    }


    // ==========================================
    // CREAR BOTONES SUPERIORES
    // ==========================================

    private JButton crearBotonSuperior(
        String texto,
        String icono
    ) {

        JButton boton = new JButton(
            icono + "  " + texto
        );

        boton.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );

        boton.setForeground(TEXTO);

        boton.setBackground(Color.WHITE);

        boton.setFocusPainted(false);

        boton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        boton.setBorder(
            BorderFactory.createCompoundBorder(
                new LineBorder(BORDE, 1, true),
                new EmptyBorder(9, 13, 9, 13)
            )
        );


        // EFECTO HOVER

        boton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                boton.setBackground(
                    new Color(240, 245, 252)
                );

            }

            @Override
            public void mouseExited(MouseEvent e) {

                boton.setBackground(Color.WHITE);

            }

        });


        return boton;

    }

        // ==========================================
    // PANEL DE INICIO ORIGINAL
    // ==========================================

    private JPanel crearPanelInicio() {

        JPanel inicio = new JPanel(
            new BorderLayout(0, 25)
        );

        inicio.setBackground(FONDO);

        inicio.setBorder(
            new EmptyBorder(30, 35, 30, 35)
        );


        // ======================================
        // ENCABEZADO
        // ======================================

        JPanel encabezado = new JPanel();

        encabezado.setBackground(FONDO);

        encabezado.setLayout(
            new BoxLayout(
                encabezado,
                BoxLayout.Y_AXIS
            )
        );


        JLabel titulo = new JLabel("Inicio");

        titulo.setFont(
            new Font("Arial", Font.BOLD, 30)
        );

        titulo.setForeground(TEXTO);


        JLabel subtitulo = new JLabel(
            "Administra tu negocio desde un solo lugar."
        );

        subtitulo.setFont(
            new Font("Arial", Font.PLAIN, 15)
        );

        subtitulo.setForeground(
            new Color(115, 125, 145)
        );


        encabezado.add(titulo);

        encabezado.add(
            Box.createVerticalStrut(7)
        );

        encabezado.add(subtitulo);


        inicio.add(
            encabezado,
            BorderLayout.NORTH
        );


        // ======================================
        // CONTENIDO
        // ======================================

        JPanel contenido = new JPanel();

        contenido.setBackground(FONDO);

        contenido.setLayout(
            new BoxLayout(
                contenido,
                BoxLayout.Y_AXIS
            )
        );


        // ======================================
        // TARJETAS DE INFORMACIÓN
        // ======================================

        JPanel estadisticas = new JPanel(
            new GridLayout(1, 4, 18, 0)
        );

        estadisticas.setBackground(FONDO);

        estadisticas.setMaximumSize(
            new Dimension(2000, 125)
        );

        estadisticas.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );


        valorVentasDia = new JLabel("$ 0");
        valorProductos = new JLabel("0");
        valorFacturas = new JLabel("0");
        valorGananciaDia = new JLabel("$ 0");

        estadisticas.add(
            crearTarjeta(
                "Ventas del día",
                valorVentasDia,
                "Ingresos registrados"
            )
        );

        estadisticas.add(
            crearTarjeta(
                "Productos",
                valorProductos,
                "Productos registrados"
            )
        );

        estadisticas.add(
            crearTarjeta(
                "Facturas",
                valorFacturas,
                "Facturas realizadas"
            )
        );

        estadisticas.add(
            crearTarjeta(
                "Ganancia del día",
                valorGananciaDia,
                "Utilidad acumulada"
            )
        );

        actualizarInicio();


        contenido.add(estadisticas);

        contenido.add(
            Box.createVerticalStrut(30)
        );


        // ======================================
        // ACCESOS DIRECTOS
        // ======================================

        JLabel tituloAccesos = new JLabel(
            "Accesos directos"
        );

        tituloAccesos.setFont(
            new Font("Arial", Font.BOLD, 21)
        );

        tituloAccesos.setForeground(TEXTO);

        tituloAccesos.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );


        contenido.add(tituloAccesos);

        contenido.add(
            Box.createVerticalStrut(18)
        );


        JPanel accesos = new JPanel(
            new GridLayout(1, 4, 18, 0)
        );

        accesos.setBackground(FONDO);

        accesos.setMaximumSize(
            new Dimension(2000, 190)
        );

        accesos.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );


        accesos.add(
            crearAcceso(
                "＋",
                "Crear una factura",
                "Ventas"
            )
        );

        JButton accesoCrearProducto = crearAcceso(
            "▣",
            "Crear un producto",
            "Inventario"
        );
        accesoCrearProducto.addActionListener(e -> {
            panelInventario.registrarProducto();
            actualizarInicio();
        });
        accesos.add(accesoCrearProducto);

        accesos.add(
            crearAcceso(
                "▤",
                "Registrar una compra",
                "Compras"
            )
        );

        accesos.add(
            crearAcceso(
                "$",
                "Abrir caja",
                "Caja"
            )
        );


        contenido.add(accesos);


        inicio.add(
            contenido,
            BorderLayout.CENTER
        );


        return inicio;

    }


    // ==========================================
    // CREAR TARJETAS DE INFORMACIÓN
    // ==========================================

    private JPanel crearTarjeta(
        String titulo,
        JLabel etiquetaValor,
        String descripcion
    ) {

        JPanel tarjeta = new JPanel(
            new BorderLayout(0, 10)
        );

        tarjeta.setBackground(Color.WHITE);

        tarjeta.setBorder(
            BorderFactory.createCompoundBorder(
                new LineBorder(BORDE, 1, true),
                new EmptyBorder(18, 20, 18, 20)
            )
        );


        // TÍTULO

        JLabel etiquetaTitulo = new JLabel(titulo);

        etiquetaTitulo.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );

        etiquetaTitulo.setForeground(
            TEXTO_SECUNDARIO
        );


        // VALOR

        etiquetaValor.setFont(
            new Font("Arial", Font.BOLD, 25)
        );

        etiquetaValor.setForeground(TEXTO);


        // DESCRIPCIÓN

        JLabel etiquetaDescripcion = new JLabel(
            descripcion
        );

        etiquetaDescripcion.setFont(
            new Font("Arial", Font.PLAIN, 11)
        );

        etiquetaDescripcion.setForeground(
            TEXTO_SECUNDARIO
        );


        // PANEL INTERNO

        JPanel informacion = new JPanel();

        informacion.setLayout(
            new BoxLayout(
                informacion,
                BoxLayout.Y_AXIS
            )
        );

        informacion.setBackground(Color.WHITE);


        informacion.add(etiquetaTitulo);

        informacion.add(
            Box.createVerticalStrut(8)
        );

        informacion.add(etiquetaValor);

        informacion.add(
            Box.createVerticalStrut(5)
        );

        informacion.add(etiquetaDescripcion);


        tarjeta.add(
            informacion,
            BorderLayout.CENTER
        );


        return tarjeta;

    }


    // ==========================================
    // CREAR ACCESOS DIRECTOS
    // ==========================================

    private JButton crearAcceso(
        String icono,
        String texto,
        String modulo
    ) {

        JButton boton = new JButton();

        boton.setLayout(
            new BorderLayout(0, 15)
        );

        boton.setBackground(Color.WHITE);

        boton.setFocusPainted(false);

        boton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        boton.setBorder(
            BorderFactory.createCompoundBorder(
                new LineBorder(BORDE, 1, true),
                new EmptyBorder(20, 15, 20, 15)
            )
        );


        // ======================================
        // ICONO
        // ======================================

        JLabel etiquetaIcono = new JLabel(icono);

        etiquetaIcono.setFont(
            new Font("Arial", Font.BOLD, 30)
        );

        etiquetaIcono.setForeground(AZUL);

        etiquetaIcono.setHorizontalAlignment(
            SwingConstants.CENTER
        );


        boton.add(
            etiquetaIcono,
            BorderLayout.NORTH
        );


        // ======================================
        // TEXTO
        // ======================================

        JLabel etiquetaTexto = new JLabel(texto);

        etiquetaTexto.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        etiquetaTexto.setForeground(TEXTO);

        etiquetaTexto.setHorizontalAlignment(
            SwingConstants.CENTER
        );


        boton.add(
            etiquetaTexto,
            BorderLayout.CENTER
        );


        // ======================================
        // ACCIÓN
        // ======================================

        boton.addActionListener(
            e -> mostrarModulo(modulo)
        );


        // ======================================
        // EFECTO HOVER
        // ======================================

        boton.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                boton.setBackground(
                    new Color(247, 250, 255)
                );

            }

            @Override
            public void mouseExited(MouseEvent e) {

                boton.setBackground(Color.WHITE);

            }

        });


        return boton;

    }

        // ==========================================
    // CAMBIAR ENTRE MÓDULOS
    // ==========================================

    private void actualizarInicio() {
        if (valorVentasDia == null) {
            return;
        }
        Locale co = Locale.forLanguageTag("es-CO");
        valorVentasDia.setText("$ " + String.format(co, "%,d", tienda.getCaja().getTotalVendido()));
        valorProductos.setText(String.valueOf(tienda.getInventario().getCantidadProductos()));
        valorFacturas.setText(String.valueOf(tienda.getCaja().getFacturasEmitidas()));
        valorGananciaDia.setText("$ " + String.format(co, "%,d", tienda.getCaja().getGananciaTotal()));
    }

    private void mostrarModulo(String modulo) {

        cardLayout.show(panelContenido, modulo);

        switch (modulo) {
            case "Inicio":
                actualizarInicio();
                break;
            case "Inventario":
                if (panelInventario != null) panelInventario.actualizarTabla();
                break;
            case "Ventas":
                if (panelVentas != null) panelVentas.actualizarProductos();
                break;
            case "Compras":
                if (panelCompras != null) panelCompras.actualizarTabla();
                break;
            case "Caja":
                if (panelCaja != null) panelCaja.actualizarInformacion();
                break;
            case "Contabilidad":
                if (panelContabilidad != null) panelContabilidad.actualizarInformacion();
                break;
            case "Buscar":
                if (panelBuscar != null) panelBuscar.actualizarBusquedas();
                break;
            case "Cierre":
                if (panelCierreDia != null) panelCierreDia.actualizarDatos();
                break;
            case "Administrador":
                if (panelAdministrador != null) panelAdministrador.sincronizarUsuariosDesdeTienda();
                break;
            default:
                break;
        }


        // Restaurar botón anterior

        if (botonActivo != null) {

            botonActivo.setBackground(AZUL_OSCURO);

            botonActivo.setForeground(TEXTO_MENU);

            botonActivo.setIcon(
                new IconoMenu(
                    obtenerNombreIcono(moduloActivo),
                    TEXTO_MENU
                )
            );

        }


        // Buscar nuevo botón

        JButton nuevoBoton = botonesMenu.get(modulo);


        if (nuevoBoton != null) {

            botonActivo = nuevoBoton;

            moduloActivo = modulo;

            botonActivo.setBackground(AZUL);

            botonActivo.setForeground(Color.WHITE);

            botonActivo.setIcon(
                new IconoMenu(
                    obtenerNombreIcono(modulo),
                    Color.WHITE
                )
            );

        } else {

            botonActivo = null;

            moduloActivo = null;

        }

    }


    // ==========================================
    // OBTENER NOMBRE DEL ICONO
    // ==========================================

    private String obtenerNombreIcono(String modulo) {

        if (modulo == null) {
            return "inicio";
        }

        switch (modulo) {

            case "Inicio":
                return "inicio";

            case "Inventario":
                return "inventario";

            case "Ventas":
                return "ventas";

            case "Compras":
                return "compras";

            case "Caja":
                return "caja";

            case "Contabilidad":
                return "contabilidad";

            case "Buscar":
                return "buscar";

            case "Cierre":
                return "cierre";

            default:
                return "inicio";

        }

    }


    // ==========================================
    // ICONOS PERSONALIZADOS
    // ==========================================

    private class IconoMenu implements Icon {

        private String tipo;

        private Color color;


        public IconoMenu(String tipo, Color color) {

            this.tipo = tipo;

            this.color = color;

        }


        @Override
        public int getIconWidth() {

            return 22;

        }


        @Override
        public int getIconHeight() {

            return 22;

        }


        @Override
        public void paintIcon(
            Component componente,
            Graphics grafico,
            int x,
            int y
        ) {

            Graphics2D g2 = (Graphics2D) grafico.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(color);

            g2.setStroke(
                new BasicStroke(
                    1.8f,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND
                )
            );


            int cx = x + 11;

            int cy = y + 11;


            switch (tipo) {


                // INICIO

                case "inicio":

                    g2.drawLine(
                        cx - 8, cy,
                        cx, cy - 7
                    );

                    g2.drawLine(
                        cx, cy - 7,
                        cx + 8, cy
                    );

                    g2.drawRect(
                        cx - 6, cy,
                        12, 8
                    );

                    g2.drawRect(
                        cx - 2, cy + 3,
                        4, 5
                    );

                    break;


                // INVENTARIO

                case "inventario":

                    g2.drawRoundRect(
                        cx - 8,
                        cy - 8,
                        16,
                        16,
                        3,
                        3
                    );

                    g2.drawLine(
                        cx - 8,
                        cy - 2,
                        cx + 8,
                        cy - 2
                    );

                    g2.drawLine(
                        cx,
                        cy - 8,
                        cx,
                        cy + 8
                    );

                    break;


                // VENTAS

                case "ventas":

                    g2.drawOval(
                        cx - 8,
                        cy - 8,
                        16,
                        16
                    );

                    g2.drawString(
                        "$",
                        cx - 4,
                        cy + 5
                    );

                    break;


                // COMPRAS

                case "compras":

                    g2.drawRect(
                        cx - 7,
                        cy - 6,
                        14,
                        12
                    );

                    g2.drawArc(
                        cx - 5,
                        cy - 10,
                        10,
                        10,
                        0,
                        180
                    );

                    g2.drawOval(
                        cx - 6,
                        cy + 5,
                        4,
                        4
                    );

                    g2.drawOval(
                        cx + 2,
                        cy + 5,
                        4,
                        4
                    );

                    break;


                // CAJA

                case "caja":

                    g2.drawRoundRect(
                        cx - 8,
                        cy - 6,
                        16,
                        13,
                        2,
                        2
                    );

                    g2.drawLine(
                        cx - 8,
                        cy - 2,
                        cx + 8,
                        cy - 2
                    );

                    g2.drawLine(
                        cx - 4,
                        cy + 2,
                        cx + 4,
                        cy + 2
                    );

                    break;


                // CONTABILIDAD

                case "contabilidad":

                    g2.drawRect(
                        cx - 7,
                        cy - 9,
                        14,
                        18
                    );

                    g2.drawLine(
                        cx - 4,
                        cy - 4,
                        cx + 4,
                        cy - 4
                    );

                    g2.drawLine(
                        cx - 4,
                        cy,
                        cx + 4,
                        cy
                    );

                    g2.drawLine(
                        cx - 4,
                        cy + 4,
                        cx + 4,
                        cy + 4
                    );

                    break;


                // BUSCAR

                case "buscar":

                    g2.drawOval(
                        cx - 7,
                        cy - 7,
                        11,
                        11
                    );

                    g2.drawLine(
                        cx + 2,
                        cy + 2,
                        cx + 8,
                        cy + 8
                    );

                    break;


                // CIERRE

                case "cierre":

                    g2.drawRoundRect(
                        cx - 7,
                        cy - 8,
                        14,
                        16,
                        3,
                        3
                    );

                    g2.drawLine(
                        cx - 4,
                        cy - 3,
                        cx + 4,
                        cy - 3
                    );

                    g2.drawLine(
                        cx - 4,
                        cy + 1,
                        cx + 4,
                        cy + 1
                    );

                    g2.drawLine(
                        cx - 4,
                        cy + 5,
                        cx + 1,
                        cy + 5
                    );

                    break;


                // CERRAR SESIÓN

                case "salir":

                    g2.drawRect(
                        cx - 8,
                        cy - 7,
                        10,
                        14
                    );

                    g2.drawLine(
                        cx,
                        cy,
                        cx + 9,
                        cy
                    );

                    g2.drawLine(
                        cx + 5,
                        cy - 4,
                        cx + 9,
                        cy
                    );

                    g2.drawLine(
                        cx + 5,
                        cy + 4,
                        cx + 9,
                        cy
                    );

                    break;

            }


            g2.dispose();

        }

    }


    // ==========================================
    // MÉTODO PRINCIPAL
    // ==========================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new VentanaPrincipal().setVisible(true);

        });

    }

}


