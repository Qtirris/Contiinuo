package interfaz;

// ======================================================
// IMPORTACIONES
// ======================================================

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.util.prefs.Preferences;


// ======================================================
// CLASE PANEL CONFIGURACIÓN
// ======================================================

public class PanelConfiguracion extends JPanel {

    // ==================================================
    // 1. COLORES DEL SISTEMA
    // ==================================================

    private final Color AZUL_OSCURO = new Color(25, 48, 85);
    private final Color AZUL = new Color(30, 105, 210);
    private final Color AZUL_CLARO = new Color(232, 241, 255);

    private final Color FONDO = new Color(245, 247, 251);
    private final Color BLANCO = Color.WHITE;

    private final Color TEXTO = new Color(35, 45, 65);
    private final Color TEXTO_SECUNDARIO = new Color(115, 125, 145);

    private final Color VERDE = new Color(35, 160, 105);
    private final Color ROJO = new Color(220, 75, 75);
    private final Color NARANJA = new Color(235, 155, 55);

    private final Color BORDE = new Color(230, 234, 241);


    // ==================================================
    // 2. ALMACENAMIENTO DE PREFERENCIAS
    // ==================================================

    private final Preferences preferencias =
        Preferences.userNodeForPackage(PanelConfiguracion.class);


    // ==================================================
    // 3. COMPONENTES PRINCIPALES
    // ==================================================

    private JPanel panelMenu;
    private JPanel panelContenido;

    private CardLayout cardLayout;

    private JButton botonActivo;

    // Botones de navegación
    private JButton botonGeneral;
    private JButton botonVentas;
    private JButton botonInventario;
    private JButton botonCaja;
    private JButton botonSeguridad;
    private JButton botonApariencia;


    // ==================================================
    // 4. COMPONENTES DE PREFERENCIAS GENERALES
    // ==================================================

    private JComboBox<String> comboIdioma;
    private JComboBox<String> comboFormatoFecha;
    private JComboBox<String> comboMoneda;
    private JComboBox<String> comboZonaHoraria;

    private JCheckBox checkInicioAutomatico;


    // ==================================================
    // 5. COMPONENTES DE VENTAS
    // ==================================================

    private JComboBox<String> comboMedioPago;

    private JCheckBox checkNombreCliente;
    private JCheckBox checkTelefonoCliente;
    private JCheckBox checkDescuentos;
    private JCheckBox checkConfirmarVenta;


    // ==================================================
    // 6. COMPONENTES DE INVENTARIO
    // ==================================================

    private JCheckBox checkAlertaStock;
    private JSpinner spinnerStockMinimo;

    private JCheckBox checkProductosAgotados;
    private JCheckBox checkConfirmarRetiro;
    private JCheckBox checkProductosInactivos;


    // ==================================================
    // 7. COMPONENTES DE CAJA
    // ==================================================

    private JSpinner spinnerSaldoInicial;

    private JCheckBox checkConfirmarCierre;
    private JCheckBox checkMostrarEfectivo;
    private JCheckBox checkMostrarTransferencias;
    private JCheckBox checkGenerarReporte;


    // ==================================================
    // 8. COMPONENTES DE SEGURIDAD
    // ==================================================

    private JSpinner spinnerTiempoInactividad;

    private JCheckBox checkCierreAutomatico;
    private JCheckBox checkConfirmarCerrarSesion;


    // ==================================================
    // 9. COMPONENTES DE APARIENCIA
    // ==================================================

    private JRadioButton radioTemaClaro;
    private JRadioButton radioTemaOscuro;

    private JComboBox<String> comboTamanoLetra;
    private JComboBox<String> comboDensidad;

    private JButton botonRestaurarApariencia;


    // ==================================================
    // 10. CONSTRUCTOR
    // ==================================================

    public PanelConfiguracion() {

        setLayout(new BorderLayout());

        setBackground(FONDO);

        // Construir estructura
        construirInterfaz();

        // Cargar preferencias guardadas
        cargarPreferencias();

        // Mostrar sección inicial
        mostrarSeccion(
            "General",
            botonGeneral
        );
    }


    // ==================================================
    // 11. CONSTRUIR INTERFAZ
    // ==================================================

    private void construirInterfaz() {

        // Panel principal
        setBackground(FONDO);

        // Crear menú lateral
        panelMenu = crearMenuLateral();

        add(
            panelMenu,
            BorderLayout.WEST
        );


        // Crear contenido
        cardLayout = new CardLayout();

        panelContenido = new JPanel(cardLayout);

        panelContenido.setBackground(FONDO);


        // Agregar las seis secciones
        panelContenido.add(
            crearPanelGeneral(),
            "General"
        );

        panelContenido.add(
            crearPanelVentas(),
            "Ventas"
        );

        panelContenido.add(
            crearPanelInventario(),
            "Inventario"
        );

        panelContenido.add(
            crearPanelCaja(),
            "Caja"
        );

        panelContenido.add(
            crearPanelSeguridad(),
            "Seguridad"
        );

        panelContenido.add(
            crearPanelApariencia(),
            "Apariencia"
        );


        add(
            panelContenido,
            BorderLayout.CENTER
        );
    }


    // ==================================================
    // 12. MENÚ LATERAL
    // ==================================================

    private JPanel crearMenuLateral() {

        JPanel menu = new JPanel();

        menu.setLayout(
            new BoxLayout(
                menu,
                BoxLayout.Y_AXIS
            )
        );

        menu.setBackground(BLANCO);

        menu.setPreferredSize(
            new Dimension(235, 0)
        );

        menu.setBorder(
            BorderFactory.createMatteBorder(
                0, 0, 0, 1, BORDE
            )
        );


        // Encabezado
        JPanel encabezado = new JPanel();

        encabezado.setLayout(
            new BoxLayout(
                encabezado,
                BoxLayout.Y_AXIS
            )
        );

        encabezado.setBackground(BLANCO);

        encabezado.setBorder(
            new EmptyBorder(28, 22, 25, 15)
        );


        JLabel titulo = new JLabel("CONFIGURACIÓN");

        titulo.setFont(
            new Font("Segoe UI", Font.BOLD, 17)
        );

        titulo.setForeground(AZUL_OSCURO);


        JLabel subtitulo = new JLabel(
            "Personaliza Contiinuo"
        );

        subtitulo.setFont(
            new Font("Segoe UI", Font.PLAIN, 11)
        );

        subtitulo.setForeground(TEXTO_SECUNDARIO);


        encabezado.add(titulo);

        encabezado.add(
            Box.createVerticalStrut(6)
        );

        encabezado.add(subtitulo);


        menu.add(encabezado);


        // Separador
        JSeparator separador = new JSeparator();

        separador.setForeground(BORDE);

        menu.add(separador);

        menu.add(
            Box.createVerticalStrut(18)
        );


        // ==================================================
        // BOTONES DE NAVEGACIÓN
        // ==================================================

        botonGeneral = crearBotonMenu(
            "⚙   Preferencias generales"
        );

        botonVentas = crearBotonMenu(
            "🛒   Ventas"
        );

        botonInventario = crearBotonMenu(
            "▣   Inventario"
        );

        botonCaja = crearBotonMenu(
            "💰   Caja"
        );

        botonSeguridad = crearBotonMenu(
            "🔒   Seguridad"
        );

        botonApariencia = crearBotonMenu(
            "🎨   Apariencia"
        );


        menu.add(botonGeneral);

        menu.add(botonVentas);

        menu.add(botonInventario);

        menu.add(botonCaja);

        menu.add(botonSeguridad);

        menu.add(botonApariencia);


        // Espacio flexible
        menu.add(
            Box.createVerticalGlue()
        );


        // Información inferior
        JLabel version = new JLabel(
            "Contiinuo | Configuración"
        );

        version.setFont(
            new Font("Segoe UI", Font.PLAIN, 10)
        );

        version.setForeground(
            TEXTO_SECUNDARIO
        );

        version.setBorder(
            new EmptyBorder(15, 20, 20, 20)
        );

        menu.add(version);


        // Eventos
        botonGeneral.addActionListener(e ->
            mostrarSeccion("General", botonGeneral)
        );

        botonVentas.addActionListener(e ->
            mostrarSeccion("Ventas", botonVentas)
        );

        botonInventario.addActionListener(e ->
            mostrarSeccion("Inventario", botonInventario)
        );

        botonCaja.addActionListener(e ->
            mostrarSeccion("Caja", botonCaja)
        );

        botonSeguridad.addActionListener(e ->
            mostrarSeccion("Seguridad", botonSeguridad)
        );

        botonApariencia.addActionListener(e ->
            mostrarSeccion("Apariencia", botonApariencia)
        );


        return menu;
    }


    // ==================================================
    // 13. CREAR BOTONES DEL MENÚ
    // ==================================================

    private JButton crearBotonMenu(String texto) {

        JButton boton = new JButton(texto);

        boton.setFont(
            new Font("Segoe UI", Font.PLAIN, 12)
        );

        boton.setForeground(TEXTO);

        boton.setBackground(BLANCO);

        boton.setHorizontalAlignment(
            SwingConstants.LEFT
        );

        boton.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 46)
        );

        boton.setPreferredSize(
            new Dimension(220, 46)
        );

        boton.setBorder(
            new EmptyBorder(0, 20, 0, 10)
        );

        boton.setFocusPainted(false);

        boton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return boton;
    }


    // ==================================================
    // 14. CAMBIAR DE SECCIÓN
    // ==================================================

    private void mostrarSeccion(
            String seccion,
            JButton boton) {

        cardLayout.show(
            panelContenido,
            seccion
        );

        // Restaurar botón anterior
        if (botonActivo != null) {

            botonActivo.setBackground(BLANCO);

            botonActivo.setForeground(TEXTO);
        }


        // Activar nuevo botón
        botonActivo = boton;

        botonActivo.setBackground(AZUL_CLARO);

        botonActivo.setForeground(AZUL);


        revalidate();

        repaint();
    }

    // ======================================================
// PARTE 2: CONFIGURACIÓN GENERAL
// ======================================================

private JPanel crearPanelGeneral() {

    JPanel panel = crearPanelBase();

    panel.add(
        crearEncabezado(
            "Preferencias generales",
            "Personaliza los ajustes principales de Contiinuo."
        ),
        BorderLayout.NORTH
    );

    JPanel contenido = new JPanel();
    contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
    contenido.setBackground(FONDO);

    // --------------------------------------------------
    // TARJETA: IDIOMA Y REGIÓN
    // --------------------------------------------------

    JPanel tarjetaRegional = crearTarjeta();
    tarjetaRegional.setLayout(new BorderLayout(10, 15));

    tarjetaRegional.add(
        crearTituloTarjeta(
            "Idioma y región",
            "Configura el idioma, la moneda y los formatos utilizados en el sistema."
        ),
        BorderLayout.NORTH
    );

    JPanel formularioRegional = new JPanel(new GridLayout(2, 2, 15, 15));
    formularioRegional.setBackground(BLANCO);

    comboIdioma = new JComboBox<>(
        new String[]{"Español", "English"}
    );

    comboFormatoFecha = new JComboBox<>(
        new String[]{"dd/MM/yyyy", "MM/dd/yyyy", "yyyy-MM-dd"}
    );

    comboMoneda = new JComboBox<>(
        new String[]{"COP - Peso colombiano", "USD - Dólar estadounidense", "EUR - Euro"}
    );

    comboZonaHoraria = new JComboBox<>(
        new String[]{
            "America/Bogota",
            "America/Mexico_City",
            "America/New_York",
            "Europe/Madrid"
        }
    );

    agregarCampoConfiguracion(
        formularioRegional,
        "Idioma del sistema",
        comboIdioma
    );

    agregarCampoConfiguracion(
        formularioRegional,
        "Formato de fecha",
        comboFormatoFecha
    );

    agregarCampoConfiguracion(
        formularioRegional,
        "Moneda principal",
        comboMoneda
    );

    agregarCampoConfiguracion(
        formularioRegional,
        "Zona horaria",
        comboZonaHoraria
    );

    tarjetaRegional.add(
        formularioRegional,
        BorderLayout.CENTER
    );

    // --------------------------------------------------
    // TARJETA: INICIO DEL SISTEMA
    // --------------------------------------------------

    JPanel tarjetaInicio = crearTarjeta();
    tarjetaInicio.setLayout(new BorderLayout(10, 15));

    tarjetaInicio.add(
        crearTituloTarjeta(
            "Inicio del sistema",
            "Personaliza el comportamiento de Contiinuo al iniciar."
        ),
        BorderLayout.NORTH
    );

    JPanel opcionInicio = crearCheckConfiguracion(
        "Recordar el último módulo utilizado",
        "Al abrir Contiinuo, regresar a la última sección visitada."
    );

    tarjetaInicio.add(
        opcionInicio,
        BorderLayout.CENTER
    );

    // --------------------------------------------------
    // AGREGAR TARJETAS
    // --------------------------------------------------

    contenido.add(tarjetaRegional);
    contenido.add(Box.createVerticalStrut(18));
    contenido.add(tarjetaInicio);

    panel.add(
        contenido,
        BorderLayout.CENTER
    );

    // --------------------------------------------------
    // BOTONES
    // --------------------------------------------------

    panel.add(
        crearPanelBotones(
            () -> cargarPreferencias(),
            () -> guardarPreferencias()
        ),
        BorderLayout.SOUTH
    );

    return panel;
}

// ======================================================
// COMPONENTE: OPCIÓN CON CASILLA DE VERIFICACIÓN
// ======================================================

private JPanel crearCheckConfiguracion(
        String titulo,
        String descripcion) {

    JPanel contenedor = new JPanel(new BorderLayout(12, 0));

    contenedor.setBackground(BLANCO);
    contenedor.setBorder(
        new EmptyBorder(8, 5, 8, 5)
    );

    JCheckBox check = new JCheckBox();
    check.setName(titulo);

    check.setBackground(BLANCO);
    check.setFocusPainted(false);
    check.setCursor(
        new Cursor(Cursor.HAND_CURSOR)
    );

    check.setPreferredSize(new Dimension(25, 25));

    // Guardar la referencia de la opción general.
    if (titulo.equals("Recordar el último módulo utilizado")) {
        checkInicioAutomatico = check;
    }

    JPanel textos = new JPanel();
    textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
    textos.setBackground(BLANCO);

    JLabel etiquetaTitulo = new JLabel(titulo);
    etiquetaTitulo.setFont(
        new Font("Segoe UI", Font.BOLD, 13)
    );
    etiquetaTitulo.setForeground(TEXTO);

    JLabel etiquetaDescripcion = new JLabel(descripcion);
    etiquetaDescripcion.setFont(
        new Font("Segoe UI", Font.PLAIN, 11)
    );
    etiquetaDescripcion.setForeground(TEXTO_SECUNDARIO);

    textos.add(etiquetaTitulo);
    textos.add(Box.createVerticalStrut(4));
    textos.add(etiquetaDescripcion);

    contenedor.add(check, BorderLayout.WEST);
    contenedor.add(textos, BorderLayout.CENTER);

    return contenedor;
}

// ======================================================
// COMPONENTE: CAMPO DE CONFIGURACIÓN
// ======================================================

private void agregarCampoConfiguracion(
        JPanel panel,
        String titulo,
        JComponent componente) {

    JPanel contenedor = new JPanel();
    contenedor.setLayout(new BoxLayout(contenedor, BoxLayout.Y_AXIS));
    contenedor.setBackground(BLANCO);

    JLabel etiqueta = new JLabel(titulo);

    etiqueta.setFont(
        new Font("Segoe UI", Font.BOLD, 12)
    );

    etiqueta.setForeground(TEXTO);

    componente.setFont(
        new Font("Segoe UI", Font.PLAIN, 12)
    );

    componente.setMaximumSize(
        new Dimension(Integer.MAX_VALUE, 36)
    );

    contenedor.add(etiqueta);
    contenedor.add(Box.createVerticalStrut(7));
    contenedor.add(componente);

    panel.add(contenedor);
}

// ======================================================
// PARTE 3: CONFIGURACIÓN DE VENTAS
// ======================================================

private JPanel crearPanelVentas() {

    JPanel panel = crearPanelBase();

    panel.add(
        crearEncabezado(
            "Configuración de ventas",
            "Personaliza el proceso de venta y la información solicitada al cliente."
        ),
        BorderLayout.NORTH
    );

    JPanel contenido = new JPanel();
    contenido.setLayout(
        new BoxLayout(contenido, BoxLayout.Y_AXIS)
    );
    contenido.setBackground(FONDO);

    // ==================================================
    // TARJETA 1: MEDIO DE PAGO
    // ==================================================

    JPanel tarjetaPago = crearTarjeta();

    tarjetaPago.setLayout(
        new BorderLayout(10, 15)
    );

    tarjetaPago.add(
        crearTituloTarjeta(
            "Medio de pago predeterminado",
            "Selecciona el medio de pago que aparecerá inicialmente al registrar una venta."
        ),
        BorderLayout.NORTH
    );

    JPanel formularioPago = new JPanel(
        new GridLayout(1, 2, 15, 0)
    );

    formularioPago.setBackground(BLANCO);

    comboMedioPago = new JComboBox<>(
        new String[]{
            "Efectivo",
            "Transferencia",
            "Nequi",
            "Otro"
        }
    );

    agregarCampoConfiguracion(
        formularioPago,
        "Medio de pago",
        comboMedioPago
    );

    tarjetaPago.add(
        formularioPago,
        BorderLayout.CENTER
    );

    // ==================================================
    // TARJETA 2: INFORMACIÓN DEL CLIENTE
    // ==================================================

    JPanel tarjetaCliente = crearTarjeta();

    tarjetaCliente.setLayout(
        new BorderLayout(10, 15)
    );

    tarjetaCliente.add(
        crearTituloTarjeta(
            "Información del cliente",
            "Define qué información se solicitará durante el registro de una venta."
        ),
        BorderLayout.NORTH
    );

    JPanel opcionesCliente = new JPanel();

    opcionesCliente.setLayout(
        new BoxLayout(opcionesCliente, BoxLayout.Y_AXIS)
    );

    opcionesCliente.setBackground(BLANCO);

    // Nombre del cliente

    opcionesCliente.add(
        crearCheckConfiguracion(
            "Solicitar nombre del cliente",
            "Permite identificar a la persona que realiza la compra."
        )
    );

    opcionesCliente.add(
        Box.createVerticalStrut(12)
    );

    // Teléfono del cliente

    opcionesCliente.add(
        crearCheckConfiguracion(
            "Solicitar teléfono del cliente",
            "Permite registrar un número de contacto."
        )
    );

    tarjetaCliente.add(
        opcionesCliente,
        BorderLayout.CENTER
    );

    // ==================================================
    // TARJETA 3: CONTROL DE VENTAS
    // ==================================================

    JPanel tarjetaControl = crearTarjeta();

    tarjetaControl.setLayout(
        new BorderLayout(10, 15)
    );

    tarjetaControl.add(
        crearTituloTarjeta(
            "Control de ventas",
            "Establece algunas condiciones antes de finalizar una operación."
        ),
        BorderLayout.NORTH
    );

    JPanel opcionesControl = new JPanel();

    opcionesControl.setLayout(
        new BoxLayout(opcionesControl, BoxLayout.Y_AXIS)
    );

    opcionesControl.setBackground(BLANCO);

    // Permitir descuentos

    opcionesControl.add(
        crearCheckConfiguracion(
            "Permitir aplicar descuentos",
            "Habilita la posibilidad de aplicar descuentos a los productos."
        )
    );

    opcionesControl.add(
        Box.createVerticalStrut(12)
    );

    // Confirmar venta

    opcionesControl.add(
        crearCheckConfiguracion(
            "Confirmar antes de registrar una venta",
            "Solicita confirmación antes de finalizar la operación."
        )
    );

    tarjetaControl.add(
        opcionesControl,
        BorderLayout.CENTER
    );

    // ==================================================
    // ORGANIZACIÓN DEL CONTENIDO
    // ==================================================

    contenido.add(tarjetaPago);

    contenido.add(
        Box.createVerticalStrut(18)
    );

    contenido.add(tarjetaCliente);

    contenido.add(
        Box.createVerticalStrut(18)
    );

    contenido.add(tarjetaControl);

    // ==================================================
    // SCROLL PARA EL CONTENIDO
    // ==================================================

    JScrollPane scroll = new JScrollPane(contenido);

    scroll.setBorder(null);
    scroll.setBackground(FONDO);
    scroll.getViewport().setBackground(FONDO);

    scroll.getVerticalScrollBar().setUnitIncrement(16);

    panel.add(
        scroll,
        BorderLayout.CENTER
    );

    // ==================================================
    // BOTONES INFERIORES
    // ==================================================

    panel.add(
        crearPanelBotones(
            () -> cargarPreferencias(),
            () -> guardarPreferencias()
        ),
        BorderLayout.SOUTH
    );

    return panel;
}

// ======================================================
// PARTE 4: CONFIGURACIÓN DE INVENTARIO
// ======================================================

private JPanel crearPanelInventario() {

    JPanel panel = crearPanelBase();

    panel.add(
        crearEncabezado(
            "Configuración de inventario",
            "Administra las alertas y los controles relacionados con tus productos."
        ),
        BorderLayout.NORTH
    );

    JPanel contenido = new JPanel();
    contenido.setLayout(
        new BoxLayout(contenido, BoxLayout.Y_AXIS)
    );
    contenido.setBackground(FONDO);

    // ==================================================
    // TARJETA 1: ALERTAS DE EXISTENCIAS
    // ==================================================

    JPanel tarjetaAlertas = crearTarjeta();

    tarjetaAlertas.setLayout(
        new BorderLayout(10, 15)
    );

    tarjetaAlertas.add(
        crearTituloTarjeta(
            "Alertas de existencias",
            "Controla los niveles de inventario y recibe avisos cuando las existencias sean bajas."
        ),
        BorderLayout.NORTH
    );

    JPanel opcionesAlertas = new JPanel();
    opcionesAlertas.setLayout(
        new BoxLayout(opcionesAlertas, BoxLayout.Y_AXIS)
    );
    opcionesAlertas.setBackground(BLANCO);

    opcionesAlertas.add(
        crearCheckConfiguracion(
            "Activar alerta de stock bajo",
            "Identifica los productos que necesitan reposición."
        )
    );

    opcionesAlertas.add(
        Box.createVerticalStrut(15)
    );

    // Cantidad mínima de existencias

    JPanel formularioStock = new JPanel(
        new GridLayout(1, 2, 15, 0)
    );

    formularioStock.setBackground(BLANCO);

    spinnerStockMinimo = new JSpinner(
        new SpinnerNumberModel(3, 0, 10000, 1)
    );

    agregarCampoConfiguracion(
        formularioStock,
        "Cantidad mínima de unidades",
        spinnerStockMinimo
    );

    opcionesAlertas.add(formularioStock);

    tarjetaAlertas.add(
        opcionesAlertas,
        BorderLayout.CENTER
    );

    // ==================================================
    // TARJETA 2: VISUALIZACIÓN DE PRODUCTOS
    // ==================================================

    JPanel tarjetaVisualizacion = crearTarjeta();

    tarjetaVisualizacion.setLayout(
        new BorderLayout(10, 15)
    );

    tarjetaVisualizacion.add(
        crearTituloTarjeta(
            "Visualización de productos",
            "Personaliza qué productos aparecen en las consultas de inventario."
        ),
        BorderLayout.NORTH
    );

    JPanel opcionesVisualizacion = new JPanel();

    opcionesVisualizacion.setLayout(
        new BoxLayout(opcionesVisualizacion, BoxLayout.Y_AXIS)
    );

    opcionesVisualizacion.setBackground(BLANCO);

    opcionesVisualizacion.add(
        crearCheckConfiguracion(
            "Mostrar productos agotados",
            "Permite visualizar productos cuyo stock actual es cero."
        )
    );

    opcionesVisualizacion.add(
        Box.createVerticalStrut(12)
    );

    opcionesVisualizacion.add(
        crearCheckConfiguracion(
            "Mostrar productos inactivos",
            "Permite consultar productos que no se encuentran disponibles."
        )
    );

    tarjetaVisualizacion.add(
        opcionesVisualizacion,
        BorderLayout.CENTER
    );

    // ==================================================
    // TARJETA 3: CONTROL DE MOVIMIENTOS
    // ==================================================

    JPanel tarjetaMovimientos = crearTarjeta();

    tarjetaMovimientos.setLayout(
        new BorderLayout(10, 15)
    );

    tarjetaMovimientos.add(
        crearTituloTarjeta(
            "Control de movimientos",
            "Evita operaciones accidentales sobre las existencias."
        ),
        BorderLayout.NORTH
    );

    JPanel opcionesMovimientos = new JPanel();

    opcionesMovimientos.setLayout(
        new BoxLayout(opcionesMovimientos, BoxLayout.Y_AXIS)
    );

    opcionesMovimientos.setBackground(BLANCO);

    opcionesMovimientos.add(
        crearCheckConfiguracion(
            "Confirmar antes de retirar productos",
            "Solicita autorización antes de disminuir las existencias."
        )
    );

    tarjetaMovimientos.add(
        opcionesMovimientos,
        BorderLayout.CENTER
    );

    // ==================================================
    // ORGANIZACIÓN DEL CONTENIDO
    // ==================================================

    contenido.add(tarjetaAlertas);

    contenido.add(
        Box.createVerticalStrut(18)
    );

    contenido.add(tarjetaVisualizacion);

    contenido.add(
        Box.createVerticalStrut(18)
    );

    contenido.add(tarjetaMovimientos);

    // ==================================================
    // SCROLL
    // ==================================================

    JScrollPane scroll = new JScrollPane(contenido);

    scroll.setBorder(null);
    scroll.setBackground(FONDO);

    scroll.getViewport().setBackground(FONDO);

    scroll.getVerticalScrollBar().setUnitIncrement(16);

    panel.add(
        scroll,
        BorderLayout.CENTER
    );

    // ==================================================
    // BOTONES INFERIORES
    // ==================================================

    panel.add(
        crearPanelBotones(
            () -> cargarPreferencias(),
            () -> guardarPreferencias()
        ),
        BorderLayout.SOUTH
    );

    return panel;
}

// ======================================================
// PARTE 5: CONFIGURACIÓN DE CAJA
// ======================================================

private JPanel crearPanelCaja() {

    JPanel panel = crearPanelBase();

    panel.add(
        crearEncabezado(
            "Configuración de caja",
            "Personaliza los controles y la información de los movimientos de caja."
        ),
        BorderLayout.NORTH
    );

    JPanel contenido = new JPanel();
    contenido.setLayout(
        new BoxLayout(contenido, BoxLayout.Y_AXIS)
    );
    contenido.setBackground(FONDO);

    // ==================================================
    // TARJETA 1: APERTURA DE CAJA
    // ==================================================

    JPanel tarjetaApertura = crearTarjeta();

    tarjetaApertura.setLayout(
        new BorderLayout(10, 15)
    );

    tarjetaApertura.add(
        crearTituloTarjeta(
            "Apertura de caja",
            "Establece el efectivo disponible al comenzar la jornada."
        ),
        BorderLayout.NORTH
    );

    JPanel formularioApertura = new JPanel(
        new GridLayout(1, 2, 15, 0)
    );

    formularioApertura.setBackground(BLANCO);

    spinnerSaldoInicial = new JSpinner(
        new SpinnerNumberModel(0, 0, 1000000000, 1000)
    );

    JSpinner.NumberEditor editorSaldo =
        new JSpinner.NumberEditor(spinnerSaldoInicial, "#,##0");

    spinnerSaldoInicial.setEditor(editorSaldo);

    agregarCampoConfiguracion(
        formularioApertura,
        "Saldo inicial de caja (COP)",
        spinnerSaldoInicial
    );

    tarjetaApertura.add(
        formularioApertura,
        BorderLayout.CENTER
    );

    // ==================================================
    // TARJETA 2: CIERRE DE CAJA
    // ==================================================

    JPanel tarjetaCierre = crearTarjeta();

    tarjetaCierre.setLayout(
        new BorderLayout(10, 15)
    );

    tarjetaCierre.add(
        crearTituloTarjeta(
            "Cierre de caja",
            "Configura las confirmaciones necesarias al finalizar la jornada."
        ),
        BorderLayout.NORTH
    );

    JPanel opcionesCierre = new JPanel();

    opcionesCierre.setLayout(
        new BoxLayout(opcionesCierre, BoxLayout.Y_AXIS)
    );

    opcionesCierre.setBackground(BLANCO);

    opcionesCierre.add(
        crearCheckConfiguracion(
            "Confirmar antes de cerrar la caja",
            "Evita cerrar accidentalmente la jornada de trabajo."
        )
    );

    opcionesCierre.add(
        Box.createVerticalStrut(12)
    );

    opcionesCierre.add(
        crearCheckConfiguracion(
            "Generar reporte al cerrar la caja",
            "Permite preparar un resumen de los movimientos del día."
        )
    );

    tarjetaCierre.add(
        opcionesCierre,
        BorderLayout.CENTER
    );

    // ==================================================
    // TARJETA 3: INFORMACIÓN DE MOVIMIENTOS
    // ==================================================

    JPanel tarjetaMovimientos = crearTarjeta();

    tarjetaMovimientos.setLayout(
        new BorderLayout(10, 15)
    );

    tarjetaMovimientos.add(
        crearTituloTarjeta(
            "Información de movimientos",
            "Selecciona los datos que deseas visualizar en el módulo de caja."
        ),
        BorderLayout.NORTH
    );

    JPanel opcionesMovimientos = new JPanel();

    opcionesMovimientos.setLayout(
        new BoxLayout(opcionesMovimientos, BoxLayout.Y_AXIS)
    );

    opcionesMovimientos.setBackground(BLANCO);

    opcionesMovimientos.add(
        crearCheckConfiguracion(
            "Mostrar ingresos en efectivo",
            "Incluye los movimientos realizados mediante efectivo."
        )
    );

    opcionesMovimientos.add(
        Box.createVerticalStrut(12)
    );

    opcionesMovimientos.add(
        crearCheckConfiguracion(
            "Mostrar ingresos por transferencia",
            "Incluye los movimientos realizados mediante transferencias."
        )
    );

    tarjetaMovimientos.add(
        opcionesMovimientos,
        BorderLayout.CENTER
    );

    // ==================================================
    // ORGANIZACIÓN DEL CONTENIDO
    // ==================================================

    contenido.add(tarjetaApertura);

    contenido.add(
        Box.createVerticalStrut(18)
    );

    contenido.add(tarjetaCierre);

    contenido.add(
        Box.createVerticalStrut(18)
    );

    contenido.add(tarjetaMovimientos);

    // ==================================================
    // SCROLL
    // ==================================================

    JScrollPane scroll = new JScrollPane(contenido);

    scroll.setBorder(null);
    scroll.setBackground(FONDO);

    scroll.getViewport().setBackground(FONDO);

    scroll.getVerticalScrollBar().setUnitIncrement(16);

    panel.add(
        scroll,
        BorderLayout.CENTER
    );

    // ==================================================
    // BOTONES INFERIORES
    // ==================================================

    panel.add(
        crearPanelBotones(
            () -> cargarPreferencias(),
            () -> guardarPreferencias()
        ),
        BorderLayout.SOUTH
    );

    return panel;
}

// ======================================================
// PARTE 6: CONFIGURACIÓN DE SEGURIDAD
// ======================================================

private JPanel crearPanelSeguridad() {

    JPanel panel = crearPanelBase();

    panel.add(
        crearEncabezado(
            "Configuración de seguridad",
            "Administra las opciones de protección y control de acceso de Contiinuo."
        ),
        BorderLayout.NORTH
    );

    JPanel contenido = new JPanel();

    contenido.setLayout(
        new BoxLayout(contenido, BoxLayout.Y_AXIS)
    );

    contenido.setBackground(FONDO);

    // ==================================================
    // TARJETA 1: SESIÓN
    // ==================================================

    JPanel tarjetaSesion = crearTarjeta();

    tarjetaSesion.setLayout(
        new BorderLayout(10, 15)
    );

    tarjetaSesion.add(
        crearTituloTarjeta(
            "Control de sesión",
            "Define cuánto tiempo puede permanecer una sesión sin actividad."
        ),
        BorderLayout.NORTH
    );

    JPanel formularioSesion = new JPanel(
        new GridLayout(1, 2, 15, 0)
    );

    formularioSesion.setBackground(BLANCO);

    spinnerTiempoInactividad = new JSpinner(
        new SpinnerNumberModel(15, 1, 480, 5)
    );

    agregarCampoConfiguracion(
        formularioSesion,
        "Tiempo de inactividad (minutos)",
        spinnerTiempoInactividad
    );

    tarjetaSesion.add(
        formularioSesion,
        BorderLayout.CENTER
    );

    // ==================================================
    // TARJETA 2: PROTECCIÓN DE ACCESO
    // ==================================================

    JPanel tarjetaProteccion = crearTarjeta();

    tarjetaProteccion.setLayout(
        new BorderLayout(10, 15)
    );

    tarjetaProteccion.add(
        crearTituloTarjeta(
            "Protección de acceso",
            "Establece acciones automáticas para proteger la información."
        ),
        BorderLayout.NORTH
    );

    JPanel opcionesProteccion = new JPanel();

    opcionesProteccion.setLayout(
        new BoxLayout(opcionesProteccion, BoxLayout.Y_AXIS)
    );

    opcionesProteccion.setBackground(BLANCO);

    opcionesProteccion.add(
        crearCheckConfiguracion(
            "Cerrar sesión automáticamente",
            "Finaliza la sesión cuando se supera el tiempo de inactividad."
        )
    );

    opcionesProteccion.add(
        Box.createVerticalStrut(12)
    );

    opcionesProteccion.add(
        crearCheckConfiguracion(
            "Confirmar antes de cerrar sesión",
            "Solicita confirmación antes de abandonar la cuenta."
        )
    );

    tarjetaProteccion.add(
        opcionesProteccion,
        BorderLayout.CENTER
    );

    // ==================================================
    // TARJETA 3: RECOMENDACIÓN DE SEGURIDAD
    // ==================================================

    JPanel tarjetaRecomendacion = crearTarjeta();

    tarjetaRecomendacion.setLayout(
        new BorderLayout(10, 10)
    );

    JPanel encabezadoRecomendacion = new JPanel(
        new BorderLayout(10, 0)
    );

    encabezadoRecomendacion.setBackground(BLANCO);

    JLabel icono = new JLabel("!");

    icono.setFont(
        new Font("Segoe UI", Font.BOLD, 22)
    );

    icono.setForeground(NARANJA);

    JLabel titulo = new JLabel(
        "Recomendación de seguridad"
    );

    titulo.setFont(
        new Font("Segoe UI", Font.BOLD, 14)
    );

    titulo.setForeground(TEXTO);

    encabezadoRecomendacion.add(
        icono,
        BorderLayout.WEST
    );

    encabezadoRecomendacion.add(
        titulo,
        BorderLayout.CENTER
    );

    JLabel descripcion = new JLabel(
        "<html>Utiliza contraseñas seguras y evita compartir las credenciales " +
        "de acceso. Cada empleado debería contar con su propia cuenta.</html>"
    );

    descripcion.setFont(
        new Font("Segoe UI", Font.PLAIN, 12)
    );

    descripcion.setForeground(TEXTO_SECUNDARIO);

    tarjetaRecomendacion.add(
        encabezadoRecomendacion,
        BorderLayout.NORTH
    );

    tarjetaRecomendacion.add(
        descripcion,
        BorderLayout.CENTER
    );

    // ==================================================
    // ORGANIZACIÓN DEL CONTENIDO
    // ==================================================

    contenido.add(tarjetaSesion);

    contenido.add(
        Box.createVerticalStrut(18)
    );

    contenido.add(tarjetaProteccion);

    contenido.add(
        Box.createVerticalStrut(18)
    );

    contenido.add(tarjetaRecomendacion);

    // ==================================================
    // SCROLL
    // ==================================================

    JScrollPane scroll = new JScrollPane(contenido);

    scroll.setBorder(null);

    scroll.setBackground(FONDO);

    scroll.getViewport().setBackground(FONDO);

    scroll.getVerticalScrollBar().setUnitIncrement(16);

    panel.add(
        scroll,
        BorderLayout.CENTER
    );

    // ==================================================
    // BOTONES INFERIORES
    // ==================================================

    panel.add(
        crearPanelBotones(
            () -> cargarPreferencias(),
            () -> guardarPreferencias()
        ),
        BorderLayout.SOUTH
    );

    return panel;
}

// ======================================================
// PARTE 7: CONFIGURACIÓN DE APARIENCIA
// ======================================================

private JPanel crearPanelApariencia() {

    JPanel panel = crearPanelBase();

    panel.add(
        crearEncabezado(
            "Apariencia del sistema",
            "Personaliza el diseño visual de Contiinuo según tus preferencias."
        ),
        BorderLayout.NORTH
    );

    JPanel contenido = new JPanel();

    contenido.setLayout(
        new BoxLayout(contenido, BoxLayout.Y_AXIS)
    );

    contenido.setBackground(FONDO);

    // ==================================================
    // TARJETA 1: TEMA VISUAL
    // ==================================================

    JPanel tarjetaTema = crearTarjeta();

    tarjetaTema.setLayout(
        new BorderLayout(10, 15)
    );

    tarjetaTema.add(
        crearTituloTarjeta(
            "Tema visual",
            "Selecciona el aspecto general de la interfaz."
        ),
        BorderLayout.NORTH
    );

    JPanel opcionesTema = new JPanel(
        new GridLayout(1, 2, 15, 0)
    );

    opcionesTema.setBackground(BLANCO);

    ButtonGroup grupoTema = new ButtonGroup();

    radioTemaClaro = new JRadioButton("Tema claro");

    radioTemaOscuro = new JRadioButton("Tema oscuro");

    radioTemaClaro.setBackground(BLANCO);
    radioTemaOscuro.setBackground(BLANCO);

    radioTemaClaro.setFont(
        new Font("Segoe UI", Font.PLAIN, 13)
    );

    radioTemaOscuro.setFont(
        new Font("Segoe UI", Font.PLAIN, 13)
    );

    radioTemaClaro.setForeground(TEXTO);
    radioTemaOscuro.setForeground(TEXTO);

    radioTemaClaro.setFocusPainted(false);
    radioTemaOscuro.setFocusPainted(false);

    radioTemaClaro.setCursor(
        new Cursor(Cursor.HAND_CURSOR)
    );

    radioTemaOscuro.setCursor(
        new Cursor(Cursor.HAND_CURSOR)
    );

    grupoTema.add(radioTemaClaro);
    grupoTema.add(radioTemaOscuro);

    radioTemaClaro.setSelected(true);

    opcionesTema.add(radioTemaClaro);
    opcionesTema.add(radioTemaOscuro);

    tarjetaTema.add(
        opcionesTema,
        BorderLayout.CENTER
    );

    // ==================================================
    // TARJETA 2: TAMAÑO DE LETRA
    // ==================================================

    JPanel tarjetaLetra = crearTarjeta();

    tarjetaLetra.setLayout(
        new BorderLayout(10, 15)
    );

    tarjetaLetra.add(
        crearTituloTarjeta(
            "Tamaño de letra",
            "Ajusta el tamaño del texto para mejorar la lectura."
        ),
        BorderLayout.NORTH
    );

    JPanel formularioLetra = new JPanel(
        new GridLayout(1, 2, 15, 0)
    );

    formularioLetra.setBackground(BLANCO);

    comboTamanoLetra = new JComboBox<>(
        new String[]{
            "Pequeño",
            "Normal",
            "Grande"
        }
    );

    comboTamanoLetra.setSelectedItem("Normal");

    agregarCampoConfiguracion(
        formularioLetra,
        "Tamaño de fuente",
        comboTamanoLetra
    );

    tarjetaLetra.add(
        formularioLetra,
        BorderLayout.CENTER
    );

    // ==================================================
    // TARJETA 3: DENSIDAD DE INTERFAZ
    // ==================================================

    JPanel tarjetaDensidad = crearTarjeta();

    tarjetaDensidad.setLayout(
        new BorderLayout(10, 15)
    );

    tarjetaDensidad.add(
        crearTituloTarjeta(
            "Densidad de la interfaz",
            "Controla el espacio entre los elementos visuales."
        ),
        BorderLayout.NORTH
    );

    JPanel formularioDensidad = new JPanel(
        new GridLayout(1, 2, 15, 0)
    );

    formularioDensidad.setBackground(BLANCO);

    comboDensidad = new JComboBox<>(
        new String[]{
            "Compacta",
            "Normal",
            "Espaciosa"
        }
    );

    comboDensidad.setSelectedItem("Normal");

    agregarCampoConfiguracion(
        formularioDensidad,
        "Distribución de elementos",
        comboDensidad
    );

    tarjetaDensidad.add(
        formularioDensidad,
        BorderLayout.CENTER
    );

    // ==================================================
    // TARJETA 4: RESTAURAR APARIENCIA
    // ==================================================

    JPanel tarjetaRestaurar = crearTarjeta();

    tarjetaRestaurar.setLayout(
        new BorderLayout(10, 15)
    );

    tarjetaRestaurar.add(
        crearTituloTarjeta(
            "Restablecer apariencia",
            "Puedes regresar a los valores visuales originales de Contiinuo."
        ),
        BorderLayout.CENTER
    );

    botonRestaurarApariencia = crearBotonSecundario(
        "Restaurar valores predeterminados"
    );

    botonRestaurarApariencia.addActionListener(e -> {

        int respuesta = JOptionPane.showConfirmDialog(
            this,
            "¿Deseas restaurar la apariencia predeterminada?",
            "Restaurar apariencia",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        if (respuesta == JOptionPane.YES_OPTION) {

            radioTemaClaro.setSelected(true);

            comboTamanoLetra.setSelectedItem("Normal");

            comboDensidad.setSelectedItem("Normal");

            JOptionPane.showMessageDialog(
                this,
                "La apariencia predeterminada ha sido restaurada.",
                "Configuración",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    });

    JPanel panelBotonRestaurar = new JPanel(
        new FlowLayout(FlowLayout.LEFT, 0, 0)
    );

    panelBotonRestaurar.setBackground(BLANCO);

    panelBotonRestaurar.add(
        botonRestaurarApariencia
    );

    tarjetaRestaurar.add(
        panelBotonRestaurar,
        BorderLayout.SOUTH
    );

    // ==================================================
    // ORGANIZACIÓN DEL CONTENIDO
    // ==================================================

    contenido.add(tarjetaTema);

    contenido.add(
        Box.createVerticalStrut(18)
    );

    contenido.add(tarjetaLetra);

    contenido.add(
        Box.createVerticalStrut(18)
    );

    contenido.add(tarjetaDensidad);

    contenido.add(
        Box.createVerticalStrut(18)
    );

    contenido.add(tarjetaRestaurar);

    // ==================================================
    // SCROLL
    // ==================================================

    JScrollPane scroll = new JScrollPane(contenido);

    scroll.setBorder(null);

    scroll.setBackground(FONDO);

    scroll.getViewport().setBackground(FONDO);

    scroll.getVerticalScrollBar().setUnitIncrement(16);

    panel.add(
        scroll,
        BorderLayout.CENTER
    );

    // ==================================================
    // BOTONES INFERIORES
    // ==================================================

    panel.add(
        crearPanelBotones(
            () -> cargarPreferencias(),
            () -> guardarPreferencias()
        ),
        BorderLayout.SOUTH
    );

    return panel;
}

// ======================================================
// PARTE 8: MÉTODOS AUXILIARES Y PREFERENCIAS
// ======================================================

// ======================================================
// PANEL BASE
// ======================================================

private JPanel crearPanelBase() {

    JPanel panel = new JPanel(new BorderLayout(20, 20));

    panel.setBackground(FONDO);

    panel.setBorder(
        new EmptyBorder(25, 30, 20, 30)
    );

    return panel;
}

// ======================================================
// ENCABEZADO DE SECCIÓN
// ======================================================

private JPanel crearEncabezado(
        String titulo,
        String descripcion) {

    JPanel panel = new JPanel();

    panel.setLayout(
        new BoxLayout(panel, BoxLayout.Y_AXIS)
    );

    panel.setBackground(FONDO);

    JLabel etiquetaTitulo = new JLabel(titulo);

    etiquetaTitulo.setFont(
        new Font("Segoe UI", Font.BOLD, 25)
    );

    etiquetaTitulo.setForeground(AZUL_OSCURO);

    JLabel etiquetaDescripcion = new JLabel(descripcion);

    etiquetaDescripcion.setFont(
        new Font("Segoe UI", Font.PLAIN, 13)
    );

    etiquetaDescripcion.setForeground(TEXTO_SECUNDARIO);

    panel.add(etiquetaTitulo);

    panel.add(Box.createVerticalStrut(7));

    panel.add(etiquetaDescripcion);

    panel.setBorder(
        new EmptyBorder(0, 0, 10, 0)
    );

    return panel;
}

// ======================================================
// TARJETA
// ======================================================

private JPanel crearTarjeta() {

    JPanel tarjeta = new JPanel();

    tarjeta.setBackground(BLANCO);

    tarjeta.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDE, 1),
            new EmptyBorder(20, 22, 20, 22)
        )
    );

    tarjeta.setAlignmentX(Component.LEFT_ALIGNMENT);

    tarjeta.setMaximumSize(
        new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE)
    );

    return tarjeta;
}

// ======================================================
// TÍTULO DE TARJETA
// ======================================================

private JPanel crearTituloTarjeta(
        String titulo,
        String descripcion) {

    JPanel panel = new JPanel();

    panel.setLayout(
        new BoxLayout(panel, BoxLayout.Y_AXIS)
    );

    panel.setBackground(BLANCO);

    JLabel etiquetaTitulo = new JLabel(titulo);

    etiquetaTitulo.setFont(
        new Font("Segoe UI", Font.BOLD, 15)
    );

    etiquetaTitulo.setForeground(TEXTO);

    JLabel etiquetaDescripcion = new JLabel(descripcion);

    etiquetaDescripcion.setFont(
        new Font("Segoe UI", Font.PLAIN, 12)
    );

    etiquetaDescripcion.setForeground(TEXTO_SECUNDARIO);

    panel.add(etiquetaTitulo);

    panel.add(Box.createVerticalStrut(6));

    panel.add(etiquetaDescripcion);

    return panel;
}

// ======================================================
// DESCRIPCIÓN
// ======================================================

private JLabel crearDescripcion(String texto) {

    JLabel etiqueta = new JLabel(texto);

    etiqueta.setFont(
        new Font("Segoe UI", Font.PLAIN, 12)
    );

    etiqueta.setForeground(TEXTO_SECUNDARIO);

    return etiqueta;
}

// ======================================================
// BOTONES INFERIORES
// ======================================================

private JPanel crearPanelBotones(
        Runnable accionRestablecer,
        Runnable accionGuardar) {

    JPanel panel = new JPanel(
        new FlowLayout(FlowLayout.RIGHT, 12, 10)
    );

    panel.setBackground(FONDO);

    JButton botonRestablecer = crearBotonSecundario(
        "Restablecer"
    );

    JButton botonGuardar = crearBotonPrincipal(
        "Guardar cambios"
    );

    botonRestablecer.addActionListener(e -> {

        int respuesta = JOptionPane.showConfirmDialog(
            this,
            "¿Deseas restablecer los valores de esta sección?",
            "Restablecer configuración",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        if (respuesta == JOptionPane.YES_OPTION) {
            accionRestablecer.run();
        }
    });

    botonGuardar.addActionListener(e -> {
        accionGuardar.run();
    });

    panel.add(botonRestablecer);
    panel.add(botonGuardar);

    return panel;
}

// ======================================================
// BOTÓN SECUNDARIO
// ======================================================

private JButton crearBotonSecundario(String texto) {

    JButton boton = new JButton(texto);

    boton.setFont(
        new Font("Segoe UI", Font.BOLD, 12)
    );

    boton.setForeground(AZUL_OSCURO);

    boton.setBackground(BLANCO);

    boton.setFocusPainted(false);

    boton.setCursor(
        new Cursor(Cursor.HAND_CURSOR)
    );

    boton.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDE),
            new EmptyBorder(10, 18, 10, 18)
        )
    );

    return boton;
}

// ======================================================
// BOTÓN PRINCIPAL
// ======================================================

private JButton crearBotonPrincipal(String texto) {

    JButton boton = new JButton(texto);

    boton.setFont(
        new Font("Segoe UI", Font.BOLD, 12)
    );

    boton.setForeground(BLANCO);

    boton.setBackground(AZUL);

    boton.setFocusPainted(false);

    boton.setCursor(
        new Cursor(Cursor.HAND_CURSOR)
    );

    boton.setBorder(
        new EmptyBorder(11, 20, 11, 20)
    );

    return boton;
}

// ======================================================
// GUARDAR PREFERENCIAS
// ======================================================

private void guardarPreferencias() {

    try {

        // GENERAL

        preferencias.put(
            "idioma",
            comboIdioma.getSelectedItem().toString()
        );

        preferencias.put(
            "formatoFecha",
            comboFormatoFecha.getSelectedItem().toString()
        );

        preferencias.put(
            "moneda",
            comboMoneda.getSelectedItem().toString()
        );

        preferencias.put(
            "zonaHoraria",
            comboZonaHoraria.getSelectedItem().toString()
        );

        // VENTAS

        preferencias.put(
            "medioPago",
            comboMedioPago.getSelectedItem().toString()
        );

        // INVENTARIO

        preferencias.putInt(
            "stockMinimo",
            (Integer) spinnerStockMinimo.getValue()
        );

        // CAJA

        preferencias.putInt(
            "saldoInicial",
            (Integer) spinnerSaldoInicial.getValue()
        );

        // SEGURIDAD

        preferencias.putInt(
            "tiempoInactividad",
            (Integer) spinnerTiempoInactividad.getValue()
        );

        // APARIENCIA

        preferencias.put(
            "tamanoLetra",
            comboTamanoLetra.getSelectedItem().toString()
        );

        preferencias.put(
            "densidad",
            comboDensidad.getSelectedItem().toString()
        );

        preferencias.putBoolean(
            "temaOscuro",
            radioTemaOscuro.isSelected()
        );

        // GUARDAR TODAS LAS CASILLAS

        guardarCasillas(this);

        preferencias.flush();

        JOptionPane.showMessageDialog(
            this,
            "La configuración se guardó correctamente.",
            "Configuración guardada",
            JOptionPane.INFORMATION_MESSAGE
        );

    } catch (Exception ex) {

        JOptionPane.showMessageDialog(
            this,
            "No fue posible guardar la configuración:\n" +
            ex.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
}

// ======================================================
// GUARDAR CASILLAS RECURSIVAMENTE
// ======================================================

private void guardarCasillas(Container contenedor) {

    for (Component componente : contenedor.getComponents()) {

        if (componente instanceof JCheckBox) {

            JCheckBox check = (JCheckBox) componente;

            if (check.getName() != null) {

                preferencias.putBoolean(
                    "check_" + check.getName(),
                    check.isSelected()
                );
            }
        }

        if (componente instanceof Container) {
            guardarCasillas((Container) componente);
        }
    }
}

// ======================================================
// CARGAR PREFERENCIAS
// ======================================================

private void cargarPreferencias() {

    // GENERAL

    seleccionarOpcion(
        comboIdioma,
        preferencias.get("idioma", "Español")
    );

    seleccionarOpcion(
        comboFormatoFecha,
        preferencias.get("formatoFecha", "dd/MM/yyyy")
    );

    seleccionarOpcion(
        comboMoneda,
        preferencias.get("moneda", "COP - Peso colombiano")
    );

    seleccionarOpcion(
        comboZonaHoraria,
        preferencias.get("zonaHoraria", "America/Bogota")
    );

    // VENTAS

    seleccionarOpcion(
        comboMedioPago,
        preferencias.get("medioPago", "Efectivo")
    );

    // INVENTARIO

    spinnerStockMinimo.setValue(
        preferencias.getInt("stockMinimo", 3)
    );

    // CAJA

    spinnerSaldoInicial.setValue(
        preferencias.getInt("saldoInicial", 0)
    );

    // SEGURIDAD

    spinnerTiempoInactividad.setValue(
        preferencias.getInt("tiempoInactividad", 15)
    );

    // APARIENCIA

    seleccionarOpcion(
        comboTamanoLetra,
        preferencias.get("tamanoLetra", "Normal")
    );

    seleccionarOpcion(
        comboDensidad,
        preferencias.get("densidad", "Normal")
    );

    boolean temaOscuro = preferencias.getBoolean(
        "temaOscuro",
        false
    );

    radioTemaOscuro.setSelected(temaOscuro);
    radioTemaClaro.setSelected(!temaOscuro);

    // CARGAR CASILLAS

    cargarCasillas(this);
}

// ======================================================
// CARGAR CASILLAS RECURSIVAMENTE
// ======================================================

private void cargarCasillas(Container contenedor) {

    for (Component componente : contenedor.getComponents()) {

        if (componente instanceof JCheckBox) {

            JCheckBox check = (JCheckBox) componente;

            if (check.getName() != null) {

                boolean valor = preferencias.getBoolean(
                    "check_" + check.getName(),
                    false
                );

                check.setSelected(valor);
            }
        }

        if (componente instanceof Container) {
            cargarCasillas((Container) componente);
        }
    }
}

// ======================================================
// SELECCIONAR OPCIÓN DE COMBOBOX
// ======================================================

private void seleccionarOpcion(
        JComboBox<String> combo,
        String valor) {

    combo.setSelectedItem(valor);

    if (combo.getSelectedItem() == null) {
        combo.setSelectedIndex(0);
    }
}

// ======================================================
// RESTABLECER CONFIGURACIÓN GENERAL
// ======================================================

private void restablecerConfiguracion() {

    comboIdioma.setSelectedItem("Español");

    comboFormatoFecha.setSelectedItem("dd/MM/yyyy");

    comboMoneda.setSelectedItem("COP - Peso colombiano");

    comboZonaHoraria.setSelectedItem("America/Bogota");

    checkInicioAutomatico.setSelected(false);

    guardarPreferencias();
}

}











