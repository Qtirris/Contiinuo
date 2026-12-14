package interfaz;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import servicio.Tienda;

public class PanelAdministrador extends JPanel {

    private final Tienda tienda;

    // ======================================================
    // 1. COLORES GENERALES
    // ======================================================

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


    // ======================================================
    // 2. INFORMACIÓN DE LA EMPRESA
    // ======================================================

    private String nombreEmpresa = "";
    private String nitEmpresa = "";
    private String estadoEmpresa = "Activa";


    // ======================================================
    // 3. INFORMACIÓN DE LOS USUARIOS
    // ======================================================

    /*
     * Estructura del arreglo de cada usuario:
     *
     * 0 = Nombre completo
     * 1 = Tipo de documento
     * 2 = Número de documento
     * 3 = Correo electrónico
     * 4 = Teléfono
     * 5 = Dirección
     * 6 = Nombre de usuario
     * 7 = Rol
     * 8 = Estado
     * 9 = Fecha de registro
     */

    private ArrayList<String[]> usuarios = new ArrayList<>();


    // ======================================================
    // 4. COMPONENTES PRINCIPALES
    // ======================================================

    private JPanel panelMenu;
    private JPanel panelContenido;

    private CardLayout cardLayout;

    private JButton botonActivo;

    private JButton botonResumen;
    private JButton botonUsuarios;
    private JButton botonRoles;
    private JButton botonEmpresa;
    private JButton botonActividad;


    // ======================================================
    // 5. COMPONENTES DEL RESUMEN
    // ======================================================

    private JLabel etiquetaTotalUsuarios;
    private JLabel etiquetaAdministradores;
    private JLabel etiquetaUsuariosActivos;
    private JLabel etiquetaUsuariosInactivos;


    // ======================================================
    // 6. COMPONENTES DE USUARIOS
    // ======================================================

    private JTable tablaUsuarios;
    private DefaultTableModel modeloUsuarios;

    private JTextField campoBuscarUsuario;


    // ======================================================
    // 7. COMPONENTES DE EMPRESA
    // ======================================================

    private JTextField campoNombreEmpresa;
    private JTextField campoNitEmpresa;

    private JLabel etiquetaNombreEmpresa;
    private JLabel etiquetaNitEmpresa;


    // ======================================================
    // 8. COMPONENTES DE ACTIVIDAD
    // ======================================================

    private DefaultTableModel modeloActividad;
    private JTable tablaActividad;


    // ======================================================
    // 9. CONSTRUCTOR
    // ======================================================

    public PanelAdministrador() {
        this(null);
    }

    public PanelAdministrador(Tienda tienda) {

        this.tienda = tienda;

        setLayout(new BorderLayout());
        setBackground(FONDO);

        // Cargar usuarios iniciales de demostración y cuentas registradas
        cargarUsuariosIniciales();
        sincronizarUsuariosDesdeTienda();

        // Construir la interfaz
        construirInterfaz();

        // Actualizar información
        actualizarTablaUsuarios();
        actualizarEstadisticas();
        actualizarInformacionEmpresa();
    }


    // ======================================================
    // 10. CONSTRUIR INTERFAZ PRINCIPAL
    // ======================================================

    private void construirInterfaz() {

        // Menú interno de administración
        panelMenu = crearMenuAdministracion();

        // Contenedor de secciones
        cardLayout = new CardLayout();

        panelContenido = new JPanel(cardLayout);
        panelContenido.setBackground(FONDO);

        // Agregar secciones
        panelContenido.add(
            crearPanelResumen(),
            "Resumen"
        );

        panelContenido.add(
            crearPanelUsuarios(),
            "Usuarios"
        );

        panelContenido.add(
            crearPanelRoles(),
            "Roles"
        );

        panelContenido.add(
            crearPanelEmpresa(),
            "Empresa"
        );

        panelContenido.add(
            crearPanelActividad(),
            "Actividad"
        );

        // Agregar componentes principales
        add(panelMenu, BorderLayout.WEST);
        add(panelContenido, BorderLayout.CENTER);

        // Mostrar sección inicial
        mostrarSeccion("Resumen", botonResumen);
    }


    // ======================================================
    // 11. MENÚ INTERNO DE ADMINISTRACIÓN
    // ======================================================

    private JPanel crearMenuAdministracion() {

        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));

        menu.setBackground(BLANCO);
        menu.setPreferredSize(new Dimension(225, 0));

        menu.setBorder(
            BorderFactory.createMatteBorder(
                0, 0, 0, 1, BORDE
            )
        );

        // Encabezado
        JPanel encabezado = new JPanel();
        encabezado.setLayout(new BoxLayout(
            encabezado, BoxLayout.Y_AXIS
        ));

        encabezado.setBackground(BLANCO);
        encabezado.setBorder(
            new EmptyBorder(28, 20, 25, 15)
        );

        JLabel titulo = new JLabel("ADMINISTRACIÓN");

        titulo.setFont(
            new Font("Segoe UI", Font.BOLD, 17)
        );

        titulo.setForeground(AZUL_OSCURO);

        JLabel subtitulo = new JLabel(
            "Configuración del sistema"
        );

        subtitulo.setFont(
            new Font("Segoe UI", Font.PLAIN, 11)
        );

        subtitulo.setForeground(TEXTO_SECUNDARIO);

        encabezado.add(titulo);
        encabezado.add(Box.createVerticalStrut(5));
        encabezado.add(subtitulo);

        menu.add(encabezado);


        // Separador
        JSeparator separador = new JSeparator();

        separador.setForeground(BORDE);

        menu.add(separador);

        menu.add(Box.createVerticalStrut(20));


        // Botones del menú
        botonResumen = crearBotonMenu(
            "▦",
            "Resumen"
        );

        botonUsuarios = crearBotonMenu(
            "♙",
            "Usuarios"
        );

        botonRoles = crearBotonMenu(
            "♧",
            "Roles y permisos"
        );

        botonEmpresa = crearBotonMenu(
            "▣",
            "Empresa"
        );

        botonActividad = crearBotonMenu(
            "◷",
            "Actividad"
        );


        // Acciones
        botonResumen.addActionListener(e ->
            mostrarSeccion("Resumen", botonResumen)
        );

        botonUsuarios.addActionListener(e ->
            mostrarSeccion("Usuarios", botonUsuarios)
        );

        botonRoles.addActionListener(e ->
            mostrarSeccion("Roles", botonRoles)
        );

        botonEmpresa.addActionListener(e ->
            mostrarSeccion("Empresa", botonEmpresa)
        );

        botonActividad.addActionListener(e ->
            mostrarSeccion("Actividad", botonActividad)
        );


        // Agregar botones
        menu.add(botonResumen);
        menu.add(Box.createVerticalStrut(7));

        menu.add(botonUsuarios);
        menu.add(Box.createVerticalStrut(7));

        menu.add(botonRoles);
        menu.add(Box.createVerticalStrut(7));

        menu.add(botonEmpresa);
        menu.add(Box.createVerticalStrut(7));

        menu.add(botonActividad);


        // Espacio flexible
        menu.add(Box.createVerticalGlue());


        // Información inferior
        JLabel version = new JLabel(
            "CONTIIINUO  |  Administración"
        );

        version.setFont(
            new Font("Segoe UI", Font.PLAIN, 10)
        );

        version.setForeground(TEXTO_SECUNDARIO);

        version.setBorder(
            new EmptyBorder(15, 15, 20, 15)
        );

        menu.add(version);

        return menu;
    }


    // ======================================================
    // 12. CREAR BOTONES DEL MENÚ
    // ======================================================

    private JButton crearBotonMenu(
            String icono,
            String texto) {

        JButton boton = new JButton();

        boton.setLayout(new BorderLayout(12, 0));

        boton.setPreferredSize(
            new Dimension(195, 44)
        );

        boton.setMaximumSize(
            new Dimension(195, 44)
        );

        boton.setMinimumSize(
            new Dimension(195, 44)
        );

        boton.setBackground(BLANCO);
        boton.setForeground(TEXTO_SECUNDARIO);

        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setContentAreaFilled(true);

        boton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        boton.setBorder(
            new EmptyBorder(0, 14, 0, 10)
        );

        JLabel etiquetaIcono = new JLabel(icono);

        etiquetaIcono.setFont(
            new Font("Segoe UI Symbol", Font.PLAIN, 19)
        );

        etiquetaIcono.setForeground(AZUL);

        JLabel etiquetaTexto = new JLabel(texto);

        etiquetaTexto.setFont(
            new Font("Segoe UI", Font.PLAIN, 13)
        );

        etiquetaTexto.setForeground(TEXTO_SECUNDARIO);

        boton.add(etiquetaIcono, BorderLayout.WEST);
        boton.add(etiquetaTexto, BorderLayout.CENTER);

        return boton;
    }


    // ======================================================
    // 13. CAMBIAR ENTRE SECCIONES
    // ======================================================

    private void mostrarSeccion(
            String seccion,
            JButton boton) {

        cardLayout.show(panelContenido, seccion);

        // Restaurar botón anterior
        if (botonActivo != null) {

            botonActivo.setBackground(BLANCO);
            botonActivo.setForeground(TEXTO_SECUNDARIO);
        }

        // Activar botón seleccionado
        botonActivo = boton;

        botonActivo.setBackground(AZUL_CLARO);
        botonActivo.setForeground(AZUL);
    }

    // ======================================================
// 14. PANEL DE RESUMEN
// ======================================================

private JPanel crearPanelResumen() {

    JPanel panel = new JPanel(new BorderLayout(0, 25));
    panel.setBackground(FONDO);
    panel.setBorder(new EmptyBorder(30, 35, 30, 35));

    // ==================================================
    // ENCABEZADO
    // ==================================================

    JPanel encabezado = new JPanel();
    encabezado.setLayout(new BoxLayout(
        encabezado, BoxLayout.Y_AXIS
    ));
    encabezado.setOpaque(false);

    JLabel titulo = new JLabel("Panel de administración");

    titulo.setFont(new Font("Segoe UI", Font.BOLD, 25));
    titulo.setForeground(TEXTO);

    JLabel subtitulo = new JLabel(
        "Gestiona los usuarios, permisos y datos de tu empresa."
    );

    subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    subtitulo.setForeground(TEXTO_SECUNDARIO);

    encabezado.add(titulo);
    encabezado.add(Box.createVerticalStrut(6));
    encabezado.add(subtitulo);

    panel.add(encabezado, BorderLayout.NORTH);


    // ==================================================
    // CONTENIDO CENTRAL
    // ==================================================

    JPanel contenido = new JPanel();
    contenido.setLayout(new BoxLayout(
        contenido, BoxLayout.Y_AXIS
    ));
    contenido.setOpaque(false);


    // ==================================================
    // TARJETAS ESTADÍSTICAS
    // ==================================================

    JPanel estadisticas = new JPanel(
        new GridLayout(1, 4, 15, 0)
    );

    estadisticas.setOpaque(false);
    estadisticas.setMaximumSize(
        new Dimension(Integer.MAX_VALUE, 125)
    );

    etiquetaTotalUsuarios = new JLabel("0");
    etiquetaAdministradores = new JLabel("0");
    etiquetaUsuariosActivos = new JLabel("0");
    etiquetaUsuariosInactivos = new JLabel("0");

    estadisticas.add(
        crearTarjetaEstadistica(
            "Usuarios registrados",
            etiquetaTotalUsuarios,
            "Total de cuentas",
            AZUL
        )
    );

    estadisticas.add(
        crearTarjetaEstadistica(
            "Administradores",
            etiquetaAdministradores,
            "Acceso principal",
            new Color(115, 90, 190)
        )
    );

    estadisticas.add(
        crearTarjetaEstadistica(
            "Usuarios activos",
            etiquetaUsuariosActivos,
            "Cuentas habilitadas",
            VERDE
        )
    );

    estadisticas.add(
        crearTarjetaEstadistica(
            "Usuarios inactivos",
            etiquetaUsuariosInactivos,
            "Cuentas deshabilitadas",
            ROJO
        )
    );

    contenido.add(estadisticas);
    contenido.add(Box.createVerticalStrut(25));


    // ==================================================
    // INFORMACIÓN DE LA EMPRESA
    // ==================================================

    JPanel tarjetaEmpresa = crearTarjetaBase();

    tarjetaEmpresa.setLayout(new BorderLayout(0, 18));
    tarjetaEmpresa.setBorder(
        new EmptyBorder(22, 24, 22, 24)
    );

    tarjetaEmpresa.setMaximumSize(
        new Dimension(Integer.MAX_VALUE, 220)
    );

    // Encabezado de la tarjeta
    JPanel encabezadoEmpresa = new JPanel(
        new BorderLayout()
    );

    encabezadoEmpresa.setOpaque(false);

    JLabel tituloEmpresa = new JLabel(
        "Información de la empresa"
    );

    tituloEmpresa.setFont(
        new Font("Segoe UI", Font.BOLD, 17)
    );

    tituloEmpresa.setForeground(TEXTO);

    JButton botonVerEmpresa = crearBotonAccion(
        "Administrar empresa"
    );

    botonVerEmpresa.addActionListener(e ->
        mostrarSeccion("Empresa", botonEmpresa)
    );

    encabezadoEmpresa.add(
        tituloEmpresa,
        BorderLayout.WEST
    );

    encabezadoEmpresa.add(
        botonVerEmpresa,
        BorderLayout.EAST
    );


    // Datos de la empresa
    JPanel datosEmpresa = new JPanel(
        new GridLayout(2, 2, 20, 15)
    );

    datosEmpresa.setOpaque(false);

    etiquetaNombreEmpresa = new JLabel(
        "No configurada"
    );

    etiquetaNitEmpresa = new JLabel(
        "No registrado"
    );

    configurarEtiquetaInformacion(
        etiquetaNombreEmpresa
    );

    configurarEtiquetaInformacion(
        etiquetaNitEmpresa
    );

    datosEmpresa.add(
        crearBloqueInformacion(
            "Nombre de la empresa",
            etiquetaNombreEmpresa
        )
    );

    datosEmpresa.add(
        crearBloqueInformacion(
            "NIT",
            etiquetaNitEmpresa
        )
    );

    JLabel etiquetaAdministrador = new JLabel(
        obtenerAdministradorPrincipal()
    );

    configurarEtiquetaInformacion(
        etiquetaAdministrador
    );

    datosEmpresa.add(
        crearBloqueInformacion(
            "Administrador principal",
            etiquetaAdministrador
        )
    );

    JLabel etiquetaEstado = new JLabel(
        estadoEmpresa
    );

    configurarEtiquetaInformacion(
        etiquetaEstado
    );

    datosEmpresa.add(
        crearBloqueInformacion(
            "Estado de la empresa",
            etiquetaEstado
        )
    );

    tarjetaEmpresa.add(
        encabezadoEmpresa,
        BorderLayout.NORTH
    );

    tarjetaEmpresa.add(
        datosEmpresa,
        BorderLayout.CENTER
    );

    contenido.add(tarjetaEmpresa);
    contenido.add(Box.createVerticalStrut(25));


    // ==================================================
    // ACCESOS RÁPIDOS
    // ==================================================

    JLabel tituloAccesos = new JLabel(
        "Accesos rápidos"
    );

    tituloAccesos.setFont(
        new Font("Segoe UI", Font.BOLD, 17)
    );

    tituloAccesos.setForeground(TEXTO);

    contenido.add(tituloAccesos);
    contenido.add(Box.createVerticalStrut(12));

    JPanel accesos = new JPanel(
        new GridLayout(1, 3, 15, 0)
    );

    accesos.setOpaque(false);

    accesos.add(
        crearBotonAcceso(
            "Usuarios",
            "Administra las cuentas de empleados",
            "♙",
            () -> mostrarSeccion("Usuarios", botonUsuarios)
        )
    );

    accesos.add(
        crearBotonAcceso(
            "Roles y permisos",
            "Consulta los niveles de acceso",
            "♧",
            () -> mostrarSeccion("Roles", botonRoles)
        )
    );

    accesos.add(
        crearBotonAcceso(
            "Actividad",
            "Revisa los movimientos registrados",
            "◷",
            () -> mostrarSeccion("Actividad", botonActividad)
        )
    );

    contenido.add(accesos);

    // Permitir desplazamiento si la ventana es pequeña
    JScrollPane scroll = new JScrollPane(contenido);

    scroll.setBorder(BorderFactory.createEmptyBorder());
    scroll.setOpaque(false);
    scroll.getViewport().setOpaque(false);

    scroll.getVerticalScrollBar().setUnitIncrement(15);

    panel.add(scroll, BorderLayout.CENTER);

    return panel;
}


// ======================================================
// 15. CREAR TARJETA ESTADÍSTICA
// ======================================================

private JPanel crearTarjetaEstadistica(
        String titulo,
        JLabel valor,
        String descripcion,
        Color color) {

    JPanel tarjeta = crearTarjetaBase();

    tarjeta.setLayout(new BorderLayout(0, 8));

    tarjeta.setBorder(
        new EmptyBorder(15, 16, 15, 16)
    );

    // Título
    JLabel etiquetaTitulo = new JLabel(titulo);

    etiquetaTitulo.setFont(
        new Font("Segoe UI", Font.PLAIN, 12)
    );

    etiquetaTitulo.setForeground(TEXTO_SECUNDARIO);

    // Valor
    valor.setFont(
        new Font("Segoe UI", Font.BOLD, 28)
    );

    valor.setForeground(color);

    // Descripción
    JLabel etiquetaDescripcion = new JLabel(
        descripcion
    );

    etiquetaDescripcion.setFont(
        new Font("Segoe UI", Font.PLAIN, 11)
    );

    etiquetaDescripcion.setForeground(
        TEXTO_SECUNDARIO
    );

    JPanel centro = new JPanel();
    centro.setLayout(new BoxLayout(
        centro, BoxLayout.Y_AXIS
    ));

    centro.setOpaque(false);

    centro.add(etiquetaTitulo);
    centro.add(Box.createVerticalStrut(5));
    centro.add(valor);
    centro.add(Box.createVerticalStrut(2));
    centro.add(etiquetaDescripcion);

    tarjeta.add(centro, BorderLayout.CENTER);

    return tarjeta;
}


// ======================================================
// 16. TARJETA BASE
// ======================================================

private JPanel crearTarjetaBase() {

    JPanel tarjeta = new JPanel();

    tarjeta.setBackground(BLANCO);

    tarjeta.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDE),
            new EmptyBorder(15, 15, 15, 15)
        )
    );

    return tarjeta;
}


// ======================================================
// 17. BLOQUE DE INFORMACIÓN
// ======================================================

private JPanel crearBloqueInformacion(
        String titulo,
        JLabel valor) {

    JPanel bloque = new JPanel();

    bloque.setLayout(new BoxLayout(
        bloque, BoxLayout.Y_AXIS
    ));

    bloque.setOpaque(false);

    JLabel etiquetaTitulo = new JLabel(titulo);

    etiquetaTitulo.setFont(
        new Font("Segoe UI", Font.PLAIN, 11)
    );

    etiquetaTitulo.setForeground(
        TEXTO_SECUNDARIO
    );

    configurarEtiquetaInformacion(valor);

    bloque.add(etiquetaTitulo);
    bloque.add(Box.createVerticalStrut(5));
    bloque.add(valor);

    return bloque;
}


// ======================================================
// 18. CONFIGURAR ETIQUETAS DE INFORMACIÓN
// ======================================================

private void configurarEtiquetaInformacion(
        JLabel etiqueta) {

    etiqueta.setFont(
        new Font("Segoe UI", Font.BOLD, 13)
    );

    etiqueta.setForeground(TEXTO);
}


// ======================================================
// 19. BOTÓN DE ACCIÓN
// ======================================================

private JButton crearBotonAccion(String texto) {

    JButton boton = new JButton(texto);

    boton.setFont(
        new Font("Segoe UI", Font.BOLD, 11)
    );

    boton.setForeground(AZUL);

    boton.setBackground(AZUL_CLARO);

    boton.setFocusPainted(false);

    boton.setBorder(
        new EmptyBorder(9, 14, 9, 14)
    );

    boton.setCursor(
        new Cursor(Cursor.HAND_CURSOR)
    );

    return boton;
}


// ======================================================
// 20. BOTÓN DE ACCESO RÁPIDO
// ======================================================

private JButton crearBotonAcceso(
        String titulo,
        String descripcion,
        String icono,
        Runnable accion) {

    JButton boton = new JButton();

    boton.setLayout(new BorderLayout(12, 0));

    boton.setBackground(BLANCO);

    boton.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDE),
            new EmptyBorder(15, 15, 15, 15)
        )
    );

    boton.setFocusPainted(false);

    boton.setCursor(
        new Cursor(Cursor.HAND_CURSOR)
    );

    // Icono
    JLabel etiquetaIcono = new JLabel(icono);

    etiquetaIcono.setFont(
        new Font("Segoe UI Symbol", Font.PLAIN, 25)
    );

    etiquetaIcono.setForeground(AZUL);

    // Textos
    JPanel textos = new JPanel();

    textos.setLayout(new BoxLayout(
        textos, BoxLayout.Y_AXIS
    ));

    textos.setOpaque(false);

    JLabel etiquetaTitulo = new JLabel(titulo);

    etiquetaTitulo.setFont(
        new Font("Segoe UI", Font.BOLD, 13)
    );

    etiquetaTitulo.setForeground(TEXTO);

    JLabel etiquetaDescripcion = new JLabel(
        descripcion
    );

    etiquetaDescripcion.setFont(
        new Font("Segoe UI", Font.PLAIN, 10)
    );

    etiquetaDescripcion.setForeground(
        TEXTO_SECUNDARIO
    );

    textos.add(etiquetaTitulo);
    textos.add(Box.createVerticalStrut(5));
    textos.add(etiquetaDescripcion);

    boton.add(etiquetaIcono, BorderLayout.WEST);
    boton.add(textos, BorderLayout.CENTER);

    boton.addActionListener(e -> accion.run());

    return boton;
}

// ======================================================
// 21. PANEL DE USUARIOS
// ======================================================

private JPanel crearPanelUsuarios() {

    JPanel panel = new JPanel(new BorderLayout(0, 22));
    panel.setBackground(FONDO);
    panel.setBorder(new EmptyBorder(30, 35, 30, 35));

    // ENCABEZADO
    JPanel encabezado = new JPanel(new BorderLayout());
    encabezado.setOpaque(false);

    JPanel textos = new JPanel();
    textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
    textos.setOpaque(false);

    JLabel titulo = new JLabel("Gestión de usuarios");
    titulo.setFont(new Font("Segoe UI", Font.BOLD, 25));
    titulo.setForeground(TEXTO);

    JLabel subtitulo = new JLabel(
        "Administra las cuentas y los perfiles de los empleados."
    );
    subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    subtitulo.setForeground(TEXTO_SECUNDARIO);

    textos.add(titulo);
    textos.add(Box.createVerticalStrut(6));
    textos.add(subtitulo);

    JButton botonRegistrar = crearBotonAccion("+ Registrar usuario");

    botonRegistrar.setBackground(AZUL);
    botonRegistrar.setForeground(BLANCO);

    botonRegistrar.addActionListener(e -> mostrarFormularioRegistro());

    encabezado.add(textos, BorderLayout.WEST);
    encabezado.add(botonRegistrar, BorderLayout.EAST);

    panel.add(encabezado, BorderLayout.NORTH);


    // CONTENIDO CENTRAL
    JPanel contenido = new JPanel(new BorderLayout(0, 15));
    contenido.setOpaque(false);


    // ==================================================
    // BUSCADOR
    // ==================================================

    JPanel tarjetaBusqueda = crearTarjetaBase();
    tarjetaBusqueda.setLayout(new BorderLayout(12, 0));
    tarjetaBusqueda.setBorder(new EmptyBorder(13, 17, 13, 17));

    JLabel etiquetaBuscar = new JLabel("Buscar usuario:");

    etiquetaBuscar.setFont(
        new Font("Segoe UI", Font.BOLD, 12)
    );

    etiquetaBuscar.setForeground(TEXTO);

    campoBuscarUsuario = new JTextField();

    campoBuscarUsuario.setFont(
        new Font("Segoe UI", Font.PLAIN, 13)
    );

    campoBuscarUsuario.setPreferredSize(
        new Dimension(250, 36)
    );

    campoBuscarUsuario.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDE),
            new EmptyBorder(5, 10, 5, 10)
        )
    );

    JLabel ayudaBusqueda = new JLabel(
        "Busca por nombre, documento, correo o usuario."
    );

    ayudaBusqueda.setFont(
        new Font("Segoe UI", Font.PLAIN, 11)
    );

    ayudaBusqueda.setForeground(TEXTO_SECUNDARIO);

    JPanel grupoBusqueda = new JPanel(new BorderLayout(12, 0));
    grupoBusqueda.setOpaque(false);

    grupoBusqueda.add(etiquetaBuscar, BorderLayout.WEST);
    grupoBusqueda.add(campoBuscarUsuario, BorderLayout.CENTER);

    tarjetaBusqueda.add(grupoBusqueda, BorderLayout.CENTER);
    tarjetaBusqueda.add(ayudaBusqueda, BorderLayout.EAST);

    contenido.add(tarjetaBusqueda, BorderLayout.NORTH);


    // ==================================================
    // TABLA DE USUARIOS
    // ==================================================

    JPanel tarjetaTabla = crearTarjetaBase();

    tarjetaTabla.setLayout(new BorderLayout(0, 15));
    tarjetaTabla.setBorder(new EmptyBorder(20, 20, 20, 20));

    JLabel tituloTabla = new JLabel("Usuarios registrados");

    tituloTabla.setFont(
        new Font("Segoe UI", Font.BOLD, 17)
    );

    tituloTabla.setForeground(TEXTO);

    String[] columnas = {
        "Nombre completo",
        "Documento",
        "Correo electrónico",
        "Usuario",
        "Rol",
        "Estado",
        "Registro"
    };

    modeloUsuarios = new DefaultTableModel(
        columnas, 0
    ) {
        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };

    tablaUsuarios = new JTable(modeloUsuarios);

    configurarTablaAdministracion(tablaUsuarios);

    tablaUsuarios.getColumnModel().getColumn(0).setPreferredWidth(160);
    tablaUsuarios.getColumnModel().getColumn(1).setPreferredWidth(110);
    tablaUsuarios.getColumnModel().getColumn(2).setPreferredWidth(180);
    tablaUsuarios.getColumnModel().getColumn(3).setPreferredWidth(100);
    tablaUsuarios.getColumnModel().getColumn(4).setPreferredWidth(100);
    tablaUsuarios.getColumnModel().getColumn(5).setPreferredWidth(90);
    tablaUsuarios.getColumnModel().getColumn(6).setPreferredWidth(100);

    JScrollPane scroll = new JScrollPane(tablaUsuarios);

    scroll.setBorder(BorderFactory.createEmptyBorder());
    scroll.getViewport().setBackground(BLANCO);

    tarjetaTabla.add(tituloTabla, BorderLayout.NORTH);
    tarjetaTabla.add(scroll, BorderLayout.CENTER);


    // ==================================================
    // BOTONES DE GESTIÓN
    // ==================================================

    JPanel acciones = new JPanel(
        new FlowLayout(FlowLayout.RIGHT, 10, 0)
    );

    acciones.setOpaque(false);

    JButton botonPerfil = crearBotonSecundario("Ver perfil");
    JButton botonEditar = crearBotonSecundario("Editar usuario");
    JButton botonEstado = crearBotonSecundario("Cambiar estado");
    JButton botonEliminar = crearBotonSecundario("Eliminar usuario");
    botonEliminar.setForeground(ROJO);

    botonPerfil.addActionListener(e -> verPerfilUsuario());

    botonEditar.addActionListener(e -> editarUsuario());

    botonEstado.addActionListener(e -> cambiarEstadoUsuario());

    botonEliminar.addActionListener(e -> eliminarUsuario());

    acciones.add(botonPerfil);
    acciones.add(botonEditar);
    acciones.add(botonEstado);
    acciones.add(botonEliminar);

    tarjetaTabla.add(acciones, BorderLayout.SOUTH);

    contenido.add(tarjetaTabla, BorderLayout.CENTER);

    panel.add(contenido, BorderLayout.CENTER);


    // ==================================================
    // EVENTO DE BÚSQUEDA
    // ==================================================

    campoBuscarUsuario.getDocument().addDocumentListener(
        new javax.swing.event.DocumentListener() {

            @Override
            public void insertUpdate(
                    javax.swing.event.DocumentEvent e) {
                actualizarTablaUsuarios();
            }

            @Override
            public void removeUpdate(
                    javax.swing.event.DocumentEvent e) {
                actualizarTablaUsuarios();
            }

            @Override
            public void changedUpdate(
                    javax.swing.event.DocumentEvent e) {
                actualizarTablaUsuarios();
            }
        }
    );

    return panel;
}


// ======================================================
// 22. BOTÓN SECUNDARIO
// ======================================================

private JButton crearBotonSecundario(String texto) {

    JButton boton = new JButton(texto);

    boton.setFont(
        new Font("Segoe UI", Font.BOLD, 11)
    );

    boton.setForeground(AZUL_OSCURO);
    boton.setBackground(BLANCO);

    boton.setFocusPainted(false);

    boton.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDE),
            new EmptyBorder(9, 14, 9, 14)
        )
    );

    boton.setCursor(
        new Cursor(Cursor.HAND_CURSOR)
    );

    return boton;
}


// ======================================================
// 23. ACTUALIZAR TABLA DE USUARIOS
// ======================================================

private void actualizarTablaUsuarios() {

    if (modeloUsuarios == null) {
        return;
    }

    modeloUsuarios.setRowCount(0);

    String busqueda = "";

    if (campoBuscarUsuario != null) {
        busqueda = campoBuscarUsuario.getText()
            .trim()
            .toLowerCase();
    }

    for (String[] usuario : usuarios) {

        String nombre = usuario[0].toLowerCase();
        String documento = (
            usuario[1] + " " + usuario[2]
        ).toLowerCase();

        String correo = usuario[3].toLowerCase();
        String nombreUsuario = usuario[6].toLowerCase();

        boolean coincide =
            nombre.contains(busqueda)
            || documento.contains(busqueda)
            || correo.contains(busqueda)
            || nombreUsuario.contains(busqueda);

        if (coincide) {

            modeloUsuarios.addRow(new Object[]{
                usuario[0],
                usuario[1] + " " + usuario[2],
                usuario[3],
                usuario[6],
                usuario[7],
                usuario[8],
                usuario[9]
            });
        }
    }
}


// ======================================================
// 24. OBTENER USUARIO SELECCIONADO
// ======================================================

private int obtenerIndiceUsuarioSeleccionado() {

    int fila = tablaUsuarios.getSelectedRow();

    if (fila == -1) {

        JOptionPane.showMessageDialog(
            this,
            "Selecciona un usuario de la tabla.",
            "Usuario no seleccionado",
            JOptionPane.WARNING_MESSAGE
        );

        return -1;
    }

    fila = tablaUsuarios.convertRowIndexToModel(fila);

    String documentoTabla = modeloUsuarios
        .getValueAt(fila, 1)
        .toString();

    String[] partes = documentoTabla.split(" ", 2);

    if (partes.length < 2) {
        return -1;
    }

    String numeroDocumento = partes[1];

    for (int i = 0; i < usuarios.size(); i++) {

        if (usuarios.get(i)[2].equals(numeroDocumento)) {
            return i;
        }
    }

    return -1;
}


// ======================================================
// 25. FORMULARIO DE REGISTRO
// ======================================================

private void mostrarFormularioRegistro() {

    JDialog dialogo = new JDialog(
        (Frame) SwingUtilities.getWindowAncestor(this),
        "Registrar usuario",
        true
    );

    dialogo.setSize(520, 650);
    dialogo.setLocationRelativeTo(this);
    dialogo.setResizable(false);

    JPanel principal = new JPanel(new BorderLayout(0, 15));

    principal.setBackground(BLANCO);
    principal.setBorder(new EmptyBorder(25, 30, 25, 30));


    // ENCABEZADO
    JPanel encabezado = new JPanel();
    encabezado.setLayout(new BoxLayout(
        encabezado, BoxLayout.Y_AXIS
    ));

    encabezado.setOpaque(false);

    JLabel titulo = new JLabel("Registrar nuevo usuario");

    titulo.setFont(
        new Font("Segoe UI", Font.BOLD, 21)
    );

    titulo.setForeground(TEXTO);

    JLabel subtitulo = new JLabel(
        "Completa los datos del empleado."
    );

    subtitulo.setFont(
        new Font("Segoe UI", Font.PLAIN, 12)
    );

    subtitulo.setForeground(TEXTO_SECUNDARIO);

    encabezado.add(titulo);
    encabezado.add(Box.createVerticalStrut(5));
    encabezado.add(subtitulo);

    principal.add(encabezado, BorderLayout.NORTH);


    // FORMULARIO
    JPanel formulario = new JPanel(new GridLayout(0, 2, 12, 12));

    formulario.setOpaque(false);

    JTextField campoNombre = new JTextField();
    JComboBox<String> comboDocumento = new JComboBox<>(
        new String[]{"CC", "CE", "Pasaporte", "NIT"}
    );

    JTextField campoDocumento = new JTextField();
    JTextField campoCorreo = new JTextField();
    JTextField campoTelefono = new JTextField();
    JTextField campoDireccion = new JTextField();
    JTextField campoUsuario = new JTextField();
    JPasswordField campoContrasena = new JPasswordField();

    JComboBox<String> comboRol = new JComboBox<>(
        new String[]{
            "Gerente",
            "Vendedor",
            "Cajero",
            "Contador"
        }
    );

    agregarCampoFormulario(formulario, "Nombre completo", campoNombre);
    agregarCampoFormulario(formulario, "Tipo de documento", comboDocumento);
    agregarCampoFormulario(formulario, "Número de documento", campoDocumento);
    agregarCampoFormulario(formulario, "Correo electrónico", campoCorreo);
    agregarCampoFormulario(formulario, "Teléfono", campoTelefono);
    agregarCampoFormulario(formulario, "Dirección", campoDireccion);
    agregarCampoFormulario(formulario, "Nombre de usuario", campoUsuario);
    agregarCampoFormulario(formulario, "Contraseña", campoContrasena);
    agregarCampoFormulario(formulario, "Rol del empleado", comboRol);

    JScrollPane scroll = new JScrollPane(formulario);

    scroll.setBorder(BorderFactory.createEmptyBorder());
    scroll.getViewport().setBackground(BLANCO);

    principal.add(scroll, BorderLayout.CENTER);


    // BOTONES
    JPanel botones = new JPanel(
        new FlowLayout(FlowLayout.RIGHT, 10, 0)
    );

    botones.setOpaque(false);

    JButton botonCancelar = crearBotonSecundario("Cancelar");

    JButton botonGuardar = crearBotonAccion("Registrar usuario");

    botonGuardar.setBackground(AZUL);
    botonGuardar.setForeground(BLANCO);

    botonCancelar.addActionListener(e -> dialogo.dispose());

    botonGuardar.addActionListener(e -> {

        String nombre = campoNombre.getText().trim();
        String tipoDocumento = comboDocumento.getSelectedItem().toString();
        String documento = campoDocumento.getText().trim();
        String correo = campoCorreo.getText().trim();
        String telefono = campoTelefono.getText().trim();
        String direccion = campoDireccion.getText().trim();
        String nombreUsuario = campoUsuario.getText().trim();
        String contrasena = new String(campoContrasena.getPassword());
        String rol = comboRol.getSelectedItem().toString();

        String fecha = LocalDate.now().format(
            DateTimeFormatter.ofPattern("dd/MM/yyyy")
        );

        String[] datos = {
            nombre,
            tipoDocumento,
            documento,
            correo,
            telefono,
            direccion,
            nombreUsuario,
            rol,
            "Activo",
            fecha
        };

        if (!validarUsuario(datos, contrasena)) {
            return;
        }

        usuarios.add(datos);

        if (tienda != null) {
            tienda.registrarUsuario(nombre, correo, contrasena);
        }

        registrarActividadUsuario(
            "Usuario creado",
            nombre,
            "Se registró un nuevo usuario con el rol " + rol + "."
        );

        actualizarInformacionGeneral();

        JOptionPane.showMessageDialog(
            dialogo,
            "El usuario fue registrado correctamente.",
            "Registro exitoso",
            JOptionPane.INFORMATION_MESSAGE
        );

        dialogo.dispose();
    });

    botones.add(botonCancelar);
    botones.add(botonGuardar);

    principal.add(botones, BorderLayout.SOUTH);

    dialogo.setContentPane(principal);
    dialogo.setVisible(true);
}


// ======================================================
// 26. AGREGAR CAMPO AL FORMULARIO
// ======================================================

private void agregarCampoFormulario(
        JPanel formulario,
        String titulo,
        JComponent campo) {

    JLabel etiqueta = new JLabel(titulo);

    etiqueta.setFont(
        new Font("Segoe UI", Font.BOLD, 12)
    );

    etiqueta.setForeground(TEXTO);

    if (campo instanceof JTextField) {

        campo.setPreferredSize(
            new Dimension(180, 34)
        );

        campo.setFont(
            new Font("Segoe UI", Font.PLAIN, 12)
        );
    }

    if (campo instanceof JComboBox) {

        campo.setPreferredSize(
            new Dimension(180, 34)
        );

        campo.setFont(
            new Font("Segoe UI", Font.PLAIN, 12)
        );
    }

    formulario.add(etiqueta);
    formulario.add(campo);
}


// ======================================================
// 27. VALIDAR REGISTRO DE USUARIO
// ======================================================

private boolean validarUsuario(
        String[] datos,
        String contrasena) {

    // Validar campos obligatorios
    for (int i = 0; i <= 7; i++) {

        if (datos[i] == null || datos[i].trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Todos los campos son obligatorios.",
                "Datos incompletos",
                JOptionPane.WARNING_MESSAGE
            );

            return false;
        }
    }

    // Validar contraseña
    if (contrasena.length() < 6) {

        JOptionPane.showMessageDialog(
            this,
            "La contraseña debe tener al menos 6 caracteres.",
            "Contraseña inválida",
            JOptionPane.WARNING_MESSAGE
        );

        return false;
    }

    // Validar documento
    if (!datos[2].matches("[A-Za-z0-9-]{5,20}")) {

        JOptionPane.showMessageDialog(
            this,
            "El número de documento no tiene un formato válido.",
            "Documento inválido",
            JOptionPane.WARNING_MESSAGE
        );

        return false;
    }

    // Validar correo
    if (!datos[3].matches(
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    )) {

        JOptionPane.showMessageDialog(
            this,
            "Ingresa un correo electrónico válido.",
            "Correo inválido",
            JOptionPane.WARNING_MESSAGE
        );

        return false;
    }

    // Validar teléfono
    if (!datos[4].matches("[0-9+() -]{7,20}")) {

        JOptionPane.showMessageDialog(
            this,
            "Ingresa un número de teléfono válido.",
            "Teléfono inválido",
            JOptionPane.WARNING_MESSAGE
        );

        return false;
    }

    // Evitar documentos, correos y usuarios duplicados
    for (String[] usuario : usuarios) {

        if (usuario[2].equalsIgnoreCase(datos[2])) {

            JOptionPane.showMessageDialog(
                this,
                "Ya existe un usuario con ese documento.",
                "Documento duplicado",
                JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        if (usuario[3].equalsIgnoreCase(datos[3])) {

            JOptionPane.showMessageDialog(
                this,
                "Ya existe un usuario con ese correo.",
                "Correo duplicado",
                JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        if (usuario[6].equalsIgnoreCase(datos[6])) {

            JOptionPane.showMessageDialog(
                this,
                "Ese nombre de usuario ya está ocupado.",
                "Usuario duplicado",
                JOptionPane.WARNING_MESSAGE
            );

            return false;
        }
    }

    return true;
}

// ======================================================
// 28. VER PERFIL DE USUARIO
// ======================================================

private void eliminarUsuario() {

    int indice = obtenerIndiceUsuarioSeleccionado();

    if (indice == -1) {
        return;
    }

    String[] usuario = usuarios.get(indice);
    String nombre = usuario[0];
    String correo = usuario[3];

    if ("admin@contiinuo.com".equalsIgnoreCase(correo)) {
        JOptionPane.showMessageDialog(
            this,
            "No es posible eliminar la cuenta del administrador principal.",
            "Acción no permitida",
            JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    int confirmacion = JOptionPane.showConfirmDialog(
        this,
        "¿Estás seguro de eliminar al usuario:\n" + nombre + " (" + correo + ")?",
        "Confirmar eliminación",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE
    );

    if (confirmacion != JOptionPane.YES_OPTION) {
        return;
    }

    usuarios.remove(indice);
    if (tienda != null) {
        tienda.eliminarUsuario(correo);
    }

    registrarActividadUsuario(
        "Usuario eliminado",
        nombre,
        "Se eliminó la cuenta con correo " + correo + "."
    );

    actualizarInformacionGeneral();

    JOptionPane.showMessageDialog(
        this,
        "Usuario eliminado correctamente.",
        "Eliminación exitosa",
        JOptionPane.INFORMATION_MESSAGE
    );
}

public void sincronizarUsuariosDesdeTienda() {
    if (tienda == null) {
        return;
    }
    String fecha = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    for (String correo : tienda.obtenerCorreosUsuarios()) {
        boolean yaExiste = false;
        for (String[] u : usuarios) {
            if (u[3].equalsIgnoreCase(correo)) {
                yaExiste = true;
                break;
            }
        }
        if (!yaExiste) {
            String nombre = tienda.obtenerNombreUsuario(correo);
            String alias = correo.contains("@") ? correo.substring(0, correo.indexOf('@')) : correo;
            String rol = "admin@contiinuo.com".equalsIgnoreCase(correo) ? "Administrador" : "Vendedor";
            usuarios.add(new String[]{
                nombre,
                "CC",
                "---",
                correo,
                "---",
                "Sede principal",
                alias,
                rol,
                "Activo",
                fecha
            });
        }
    }
    actualizarInformacionGeneral();
}

private void verPerfilUsuario() {

    int indice = obtenerIndiceUsuarioSeleccionado();

    if (indice == -1) {
        return;
    }

    String[] usuario = usuarios.get(indice);

    JDialog dialogo = new JDialog(
        (Frame) SwingUtilities.getWindowAncestor(this),
        "Perfil del usuario",
        true
    );

    dialogo.setSize(480, 570);
    dialogo.setLocationRelativeTo(this);
    dialogo.setResizable(false);

    JPanel principal = new JPanel(new BorderLayout(0, 20));

    principal.setBackground(FONDO);
    principal.setBorder(new EmptyBorder(25, 30, 25, 30));

    // ENCABEZADO
    JPanel encabezado = new JPanel();
    encabezado.setLayout(new BoxLayout(
        encabezado, BoxLayout.Y_AXIS
    ));

    encabezado.setOpaque(false);

    JLabel titulo = new JLabel("Perfil del usuario");

    titulo.setFont(
        new Font("Segoe UI", Font.BOLD, 22)
    );

    titulo.setForeground(TEXTO);

    JLabel subtitulo = new JLabel(
        "Información registrada en Contiinuo."
    );

    subtitulo.setFont(
        new Font("Segoe UI", Font.PLAIN, 12)
    );

    subtitulo.setForeground(TEXTO_SECUNDARIO);

    encabezado.add(titulo);
    encabezado.add(Box.createVerticalStrut(5));
    encabezado.add(subtitulo);

    principal.add(encabezado, BorderLayout.NORTH);


    // TARJETA DE INFORMACIÓN
    JPanel tarjeta = crearTarjetaBase();

    tarjeta.setLayout(new GridLayout(0, 1, 0, 12));

    tarjeta.setBorder(
        new EmptyBorder(20, 22, 20, 22)
    );

    agregarDatoPerfil(tarjeta, "Nombre completo", usuario[0]);

    agregarDatoPerfil(
        tarjeta,
        "Tipo de documento",
        usuario[1]
    );

    agregarDatoPerfil(
        tarjeta,
        "Número de documento",
        usuario[2]
    );

    agregarDatoPerfil(
        tarjeta,
        "Correo electrónico",
        usuario[3]
    );

    agregarDatoPerfil(
        tarjeta,
        "Teléfono",
        usuario[4]
    );

    agregarDatoPerfil(
        tarjeta,
        "Dirección",
        usuario[5]
    );

    agregarDatoPerfil(
        tarjeta,
        "Nombre de usuario",
        usuario[6]
    );

    agregarDatoPerfil(
        tarjeta,
        "Rol asignado",
        usuario[7]
    );

    agregarDatoPerfil(
        tarjeta,
        "Estado",
        usuario[8]
    );

    agregarDatoPerfil(
        tarjeta,
        "Fecha de registro",
        usuario[9]
    );

    principal.add(tarjeta, BorderLayout.CENTER);


    // BOTÓN CERRAR
    JButton botonCerrar = crearBotonAccion("Cerrar");

    botonCerrar.addActionListener(e -> dialogo.dispose());

    JPanel inferior = new JPanel(
        new FlowLayout(FlowLayout.RIGHT)
    );

    inferior.setOpaque(false);
    inferior.add(botonCerrar);

    principal.add(inferior, BorderLayout.SOUTH);

    dialogo.setContentPane(principal);
    dialogo.setVisible(true);
}


// ======================================================
// 29. AGREGAR DATO AL PERFIL
// ======================================================

private void agregarDatoPerfil(
        JPanel panel,
        String titulo,
        String valor) {

    JPanel bloque = new JPanel(new BorderLayout(10, 0));

    bloque.setOpaque(false);

    JLabel etiquetaTitulo = new JLabel(titulo);

    etiquetaTitulo.setFont(
        new Font("Segoe UI", Font.PLAIN, 12)
    );

    etiquetaTitulo.setForeground(TEXTO_SECUNDARIO);

    JLabel etiquetaValor = new JLabel(valor);

    etiquetaValor.setFont(
        new Font("Segoe UI", Font.BOLD, 12)
    );

    etiquetaValor.setForeground(TEXTO);

    bloque.add(etiquetaTitulo, BorderLayout.WEST);
    bloque.add(etiquetaValor, BorderLayout.EAST);

    panel.add(bloque);
}


// ======================================================
// 30. EDITAR USUARIO
// ======================================================

private void editarUsuario() {

    int indice = obtenerIndiceUsuarioSeleccionado();

    if (indice == -1) {
        return;
    }

    String[] usuario = usuarios.get(indice);

    // Evitar modificar al administrador principal
    if (usuario[7].equalsIgnoreCase("Administrador")) {

        JOptionPane.showMessageDialog(
            this,
            "El administrador principal no se modifica desde esta sección.",
            "Acceso restringido",
            JOptionPane.WARNING_MESSAGE
        );

        return;
    }


    JDialog dialogo = new JDialog(
        (Frame) SwingUtilities.getWindowAncestor(this),
        "Editar usuario",
        true
    );

    dialogo.setSize(520, 620);
    dialogo.setLocationRelativeTo(this);
    dialogo.setResizable(false);

    JPanel principal = new JPanel(new BorderLayout(0, 15));

    principal.setBackground(BLANCO);
    principal.setBorder(new EmptyBorder(25, 30, 25, 30));


    // ENCABEZADO
    JPanel encabezado = new JPanel();

    encabezado.setLayout(new BoxLayout(
        encabezado, BoxLayout.Y_AXIS
    ));

    encabezado.setOpaque(false);

    JLabel titulo = new JLabel("Editar usuario");

    titulo.setFont(
        new Font("Segoe UI", Font.BOLD, 21)
    );

    titulo.setForeground(TEXTO);

    JLabel subtitulo = new JLabel(
        "Modifica la información del empleado."
    );

    subtitulo.setFont(
        new Font("Segoe UI", Font.PLAIN, 12)
    );

    subtitulo.setForeground(TEXTO_SECUNDARIO);

    encabezado.add(titulo);
    encabezado.add(Box.createVerticalStrut(5));
    encabezado.add(subtitulo);

    principal.add(encabezado, BorderLayout.NORTH);


    // FORMULARIO
    JPanel formulario = new JPanel(
        new GridLayout(0, 2, 12, 12)
    );

    formulario.setOpaque(false);

    JTextField campoNombre = new JTextField(usuario[0]);

    JComboBox<String> comboDocumento = new JComboBox<>(
        new String[]{"CC", "CE", "Pasaporte", "NIT"}
    );

    comboDocumento.setSelectedItem(usuario[1]);

    JTextField campoDocumento = new JTextField(usuario[2]);

    JTextField campoCorreo = new JTextField(usuario[3]);

    JTextField campoTelefono = new JTextField(usuario[4]);

    JTextField campoDireccion = new JTextField(usuario[5]);

    JTextField campoUsuario = new JTextField(usuario[6]);

    JComboBox<String> comboRol = new JComboBox<>(
        new String[]{
            "Gerente",
            "Vendedor",
            "Cajero",
            "Contador"
        }
    );

    comboRol.setSelectedItem(usuario[7]);

    agregarCampoFormulario(
        formulario, "Nombre completo", campoNombre
    );

    agregarCampoFormulario(
        formulario, "Tipo de documento", comboDocumento
    );

    agregarCampoFormulario(
        formulario, "Número de documento", campoDocumento
    );

    agregarCampoFormulario(
        formulario, "Correo electrónico", campoCorreo
    );

    agregarCampoFormulario(
        formulario, "Teléfono", campoTelefono
    );

    agregarCampoFormulario(
        formulario, "Dirección", campoDireccion
    );

    agregarCampoFormulario(
        formulario, "Nombre de usuario", campoUsuario
    );

    agregarCampoFormulario(
        formulario, "Rol asignado", comboRol
    );

    JScrollPane scroll = new JScrollPane(formulario);

    scroll.setBorder(BorderFactory.createEmptyBorder());
    scroll.getViewport().setBackground(BLANCO);

    principal.add(scroll, BorderLayout.CENTER);


    // BOTONES
    JPanel botones = new JPanel(
        new FlowLayout(FlowLayout.RIGHT, 10, 0)
    );

    botones.setOpaque(false);

    JButton botonCancelar = crearBotonSecundario("Cancelar");

    JButton botonGuardar = crearBotonAccion("Guardar cambios");

    botonGuardar.setBackground(AZUL);
    botonGuardar.setForeground(BLANCO);

    botonCancelar.addActionListener(e -> dialogo.dispose());

    botonGuardar.addActionListener(e -> {

        String[] datos = {
            campoNombre.getText().trim(),
            comboDocumento.getSelectedItem().toString(),
            campoDocumento.getText().trim(),
            campoCorreo.getText().trim(),
            campoTelefono.getText().trim(),
            campoDireccion.getText().trim(),
            campoUsuario.getText().trim(),
            comboRol.getSelectedItem().toString(),
            usuario[8],
            usuario[9]
        };

        if (!validarEdicionUsuario(datos, indice)) {
            return;
        }

        // Guardar información actualizada
        usuarios.set(indice, datos);

        registrarActividadUsuario(
            "Usuario editado",
            datos[0],
            "Se modificó la información del usuario."
        );

        actualizarInformacionGeneral();

        JOptionPane.showMessageDialog(
            dialogo,
            "La información fue actualizada correctamente.",
            "Cambios guardados",
            JOptionPane.INFORMATION_MESSAGE
        );

        dialogo.dispose();
    });

    botones.add(botonCancelar);
    botones.add(botonGuardar);

    principal.add(botones, BorderLayout.SOUTH);

    dialogo.setContentPane(principal);
    dialogo.setVisible(true);
}


// ======================================================
// 31. VALIDAR EDICIÓN DE USUARIO
// ======================================================

private boolean validarEdicionUsuario(
        String[] datos,
        int indiceActual) {

    // Validar campos obligatorios
    for (int i = 0; i <= 7; i++) {

        if (datos[i] == null || datos[i].trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Todos los campos son obligatorios.",
                "Datos incompletos",
                JOptionPane.WARNING_MESSAGE
            );

            return false;
        }
    }


    // Validar documento
    if (!datos[2].matches("[A-Za-z0-9-]{5,20}")) {

        JOptionPane.showMessageDialog(
            this,
            "El número de documento no tiene un formato válido.",
            "Documento inválido",
            JOptionPane.WARNING_MESSAGE
        );

        return false;
    }


    // Validar correo
    if (!datos[3].matches(
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    )) {

        JOptionPane.showMessageDialog(
            this,
            "Ingresa un correo electrónico válido.",
            "Correo inválido",
            JOptionPane.WARNING_MESSAGE
        );

        return false;
    }


    // Validar teléfono
    if (!datos[4].matches("[0-9+() -]{7,20}")) {

        JOptionPane.showMessageDialog(
            this,
            "Ingresa un número de teléfono válido.",
            "Teléfono inválido",
            JOptionPane.WARNING_MESSAGE
        );

        return false;
    }


    // Evitar duplicados
    for (int i = 0; i < usuarios.size(); i++) {

        if (i == indiceActual) {
            continue;
        }

        String[] usuario = usuarios.get(i);

        if (usuario[2].equalsIgnoreCase(datos[2])) {

            JOptionPane.showMessageDialog(
                this,
                "Ya existe otro usuario con ese documento.",
                "Documento duplicado",
                JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        if (usuario[3].equalsIgnoreCase(datos[3])) {

            JOptionPane.showMessageDialog(
                this,
                "Ya existe otro usuario con ese correo.",
                "Correo duplicado",
                JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        if (usuario[6].equalsIgnoreCase(datos[6])) {

            JOptionPane.showMessageDialog(
                this,
                "Ese nombre de usuario ya está ocupado.",
                "Usuario duplicado",
                JOptionPane.WARNING_MESSAGE
            );

            return false;
        }
    }

    return true;
}


// ======================================================
// 32. CAMBIAR ESTADO DEL USUARIO
// ======================================================

private void cambiarEstadoUsuario() {

    int indice = obtenerIndiceUsuarioSeleccionado();

    if (indice == -1) {
        return;
    }

    String[] usuario = usuarios.get(indice);

    // No permitir desactivar al administrador principal
    if (usuario[7].equalsIgnoreCase("Administrador")) {

        JOptionPane.showMessageDialog(
            this,
            "No puedes cambiar el estado del administrador principal.",
            "Acción no permitida",
            JOptionPane.WARNING_MESSAGE
        );

        return;
    }

    String estadoActual = usuario[8];

    String nuevoEstado = estadoActual.equalsIgnoreCase("Activo")
        ? "Inactivo"
        : "Activo";

    int confirmacion = JOptionPane.showConfirmDialog(
        this,
        "¿Deseas cambiar el estado de "
        + usuario[0]
        + " a "
        + nuevoEstado
        + "?",
        "Confirmar cambio de estado",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.QUESTION_MESSAGE
    );

    if (confirmacion != JOptionPane.YES_OPTION) {
        return;
    }

    usuario[8] = nuevoEstado;

    registrarActividadUsuario(
        "Estado modificado",
        usuario[0],
        "El usuario ahora se encuentra " + nuevoEstado + "."
    );

    actualizarInformacionGeneral();

    JOptionPane.showMessageDialog(
        this,
        "El estado del usuario fue actualizado.",
        "Estado actualizado",
        JOptionPane.INFORMATION_MESSAGE
    );
}

// ======================================================
// 33. PANEL DE INFORMACIÓN DE LA EMPRESA
// ======================================================

private JPanel crearPanelEmpresa() {

    JPanel panel = new JPanel(new BorderLayout(0, 22));
    panel.setBackground(FONDO);
    panel.setBorder(new EmptyBorder(30, 35, 30, 35));

    // ==================================================
    // ENCABEZADO
    // ==================================================

    JPanel encabezado = new JPanel();
    encabezado.setLayout(new BoxLayout(
        encabezado, BoxLayout.Y_AXIS
    ));
    encabezado.setOpaque(false);

    JLabel titulo = new JLabel("Información de la empresa");

    titulo.setFont(
        new Font("Segoe UI", Font.BOLD, 25)
    );

    titulo.setForeground(TEXTO);

    JLabel subtitulo = new JLabel(
        "Configura los datos generales de tu empresa en Contiinuo."
    );

    subtitulo.setFont(
        new Font("Segoe UI", Font.PLAIN, 13)
    );

    subtitulo.setForeground(TEXTO_SECUNDARIO);

    encabezado.add(titulo);
    encabezado.add(Box.createVerticalStrut(6));
    encabezado.add(subtitulo);

    panel.add(encabezado, BorderLayout.NORTH);


    // ==================================================
    // CONTENIDO
    // ==================================================

    JPanel contenido = new JPanel();
    contenido.setLayout(new BoxLayout(
        contenido, BoxLayout.Y_AXIS
    ));
    contenido.setOpaque(false);


    // ==================================================
    // TARJETA DE INFORMACIÓN GENERAL
    // ==================================================

    JPanel tarjeta = crearTarjetaBase();

    tarjeta.setLayout(new BorderLayout(0, 20));

    tarjeta.setBorder(
        new EmptyBorder(25, 28, 25, 28)
    );

    tarjeta.setMaximumSize(
        new Dimension(Integer.MAX_VALUE, 430)
    );


    // TÍTULO DE TARJETA
    JLabel tituloTarjeta = new JLabel(
        "Datos generales"
    );

    tituloTarjeta.setFont(
        new Font("Segoe UI", Font.BOLD, 18)
    );

    tituloTarjeta.setForeground(TEXTO);


    // ==================================================
    // FORMULARIO DE EMPRESA
    // ==================================================

    JPanel formulario = new JPanel(
        new GridLayout(0, 1, 0, 8)
    );

    formulario.setOpaque(false);

    // Nombre de la empresa
    JLabel etiquetaNombre = new JLabel(
        "Nombre o razón social"
    );

    configurarEtiquetaFormulario(etiquetaNombre);

    campoNombreEmpresa = new JTextField();

    configurarCampoEmpresa(campoNombreEmpresa);

    // NIT
    JLabel etiquetaNit = new JLabel(
        "Número de identificación tributaria (NIT)"
    );

    configurarEtiquetaFormulario(etiquetaNit);

    campoNitEmpresa = new JTextField();

    configurarCampoEmpresa(campoNitEmpresa);

    JLabel ayudaNit = new JLabel(
        "Ingresa el NIT de la empresa, incluyendo el dígito de verificación si corresponde."
    );

    ayudaNit.setFont(
        new Font("Segoe UI", Font.PLAIN, 11)
    );

    ayudaNit.setForeground(TEXTO_SECUNDARIO);


    // Agregar campos
    formulario.add(etiquetaNombre);
    formulario.add(campoNombreEmpresa);

    formulario.add(Box.createVerticalStrut(8));

    formulario.add(etiquetaNit);
    formulario.add(campoNitEmpresa);
    formulario.add(ayudaNit);


    // ==================================================
    // INFORMACIÓN DEL ADMINISTRADOR PRINCIPAL
    // ==================================================

    JPanel tarjetaAdministrador = new JPanel(
        new GridLayout(2, 1, 0, 8)
    );

    tarjetaAdministrador.setBackground(
        new Color(245, 248, 253)
    );

    tarjetaAdministrador.setBorder(
        new EmptyBorder(15, 17, 15, 17)
    );

    JLabel tituloAdministrador = new JLabel(
        "Administrador principal"
    );

    tituloAdministrador.setFont(
        new Font("Segoe UI", Font.BOLD, 13)
    );

    tituloAdministrador.setForeground(AZUL_OSCURO);

    JLabel valorAdministrador = new JLabel(
        obtenerAdministradorPrincipal()
    );

    valorAdministrador.setFont(
        new Font("Segoe UI", Font.PLAIN, 13)
    );

    valorAdministrador.setForeground(TEXTO);

    tarjetaAdministrador.add(tituloAdministrador);
    tarjetaAdministrador.add(valorAdministrador);


    // ==================================================
    // ESTADO DE LA EMPRESA
    // ==================================================

    JPanel tarjetaEstado = new JPanel(
        new BorderLayout()
    );

    tarjetaEstado.setOpaque(false);

    JLabel tituloEstado = new JLabel(
        "Estado de la empresa"
    );

    tituloEstado.setFont(
        new Font("Segoe UI", Font.BOLD, 12)
    );

    tituloEstado.setForeground(TEXTO_SECUNDARIO);

    JLabel valorEstado = new JLabel(estadoEmpresa);

    valorEstado.setFont(
        new Font("Segoe UI", Font.BOLD, 13)
    );

    valorEstado.setForeground(VERDE);

    tarjetaEstado.add(
        tituloEstado,
        BorderLayout.WEST
    );

    tarjetaEstado.add(
        valorEstado,
        BorderLayout.EAST
    );


    // ==================================================
    // CONTENEDOR DE INFORMACIÓN
    // ==================================================

    JPanel informacion = new JPanel();

    informacion.setLayout(new BoxLayout(
        informacion, BoxLayout.Y_AXIS
    ));

    informacion.setOpaque(false);

    informacion.add(tarjetaAdministrador);
    informacion.add(Box.createVerticalStrut(18));
    informacion.add(tarjetaEstado);


    // ==================================================
    // BOTONES
    // ==================================================

    JPanel botones = new JPanel(
        new FlowLayout(FlowLayout.RIGHT, 10, 0)
    );

    botones.setOpaque(false);

    JButton botonLimpiar = crearBotonSecundario(
        "Limpiar"
    );

    JButton botonGuardar = crearBotonAccion(
        "Guardar información"
    );

    botonGuardar.setBackground(AZUL);
    botonGuardar.setForeground(BLANCO);


    // Acción limpiar
    botonLimpiar.addActionListener(e -> {

        campoNombreEmpresa.setText("");
        campoNitEmpresa.setText("");
    });


    // Acción guardar
    botonGuardar.addActionListener(e -> {

        if (guardarInformacionEmpresa()) {

            valorAdministrador.setText(
                obtenerAdministradorPrincipal()
            );

            valorEstado.setText(estadoEmpresa);
        }
    });


    botones.add(botonLimpiar);
    botones.add(botonGuardar);


    // ==================================================
    // ORGANIZAR TARJETA
    // ==================================================

    JPanel centroTarjeta = new JPanel(
        new BorderLayout(0, 20)
    );

    centroTarjeta.setOpaque(false);

    centroTarjeta.add(
        formulario,
        BorderLayout.NORTH
    );

    centroTarjeta.add(
        informacion,
        BorderLayout.CENTER
    );

    tarjeta.add(
        tituloTarjeta,
        BorderLayout.NORTH
    );

    tarjeta.add(
        centroTarjeta,
        BorderLayout.CENTER
    );

    tarjeta.add(
        botones,
        BorderLayout.SOUTH
    );

    contenido.add(tarjeta);

    panel.add(contenido, BorderLayout.CENTER);

    return panel;
}


// ======================================================
// 34. CONFIGURAR ETIQUETAS DEL FORMULARIO
// ======================================================

private void configurarEtiquetaFormulario(
        JLabel etiqueta) {

    etiqueta.setFont(
        new Font("Segoe UI", Font.BOLD, 12)
    );

    etiqueta.setForeground(TEXTO);
}


// ======================================================
// 35. CONFIGURAR CAMPOS DE EMPRESA
// ======================================================

private void configurarCampoEmpresa(
        JTextField campo) {

    campo.setFont(
        new Font("Segoe UI", Font.PLAIN, 13)
    );

    campo.setPreferredSize(
        new Dimension(300, 40)
    );

    campo.setMaximumSize(
        new Dimension(Integer.MAX_VALUE, 40)
    );

    campo.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDE),
            new EmptyBorder(8, 12, 8, 12)
        )
    );
}


// ======================================================
// 36. GUARDAR INFORMACIÓN DE LA EMPRESA
// ======================================================

private boolean guardarInformacionEmpresa() {

    String nombre = campoNombreEmpresa.getText().trim();

    String nit = campoNitEmpresa.getText()
        .trim()
        .replace(".", "")
        .replace(" ", "");

    // Validar nombre
    if (nombre.isEmpty()) {

        JOptionPane.showMessageDialog(
            this,
            "Ingresa el nombre o razón social de la empresa.",
            "Nombre obligatorio",
            JOptionPane.WARNING_MESSAGE
        );

        campoNombreEmpresa.requestFocus();

        return false;
    }


    // Validar NIT
    /*
     * Se admite:
     * 900123456
     * 900123456-7
     *
     * La validación comprueba el formato,
     * no verifica el NIT ante la DIAN.
     */

    if (!nit.matches("\\d{8,10}(-\\d)?")) {

        JOptionPane.showMessageDialog(
            this,
            "Ingresa un NIT válido. Puedes incluir el dígito de verificación.",
            "NIT inválido",
            JOptionPane.WARNING_MESSAGE
        );

        campoNitEmpresa.requestFocus();

        return false;
    }


    // Guardar información
    nombreEmpresa = nombre;
    nitEmpresa = nit;

    estadoEmpresa = "Activa";


    // Actualizar resumen
    actualizarInformacionEmpresa();


    // Registrar actividad
    registrarActividad(
        "Empresa actualizada",
        "Se guardó la información general de la empresa."
    );


    JOptionPane.showMessageDialog(
        this,
        "La información de la empresa fue guardada correctamente.",
        "Información actualizada",
        JOptionPane.INFORMATION_MESSAGE
    );

    return true;
}


// ======================================================
// 37. ACTUALIZAR INFORMACIÓN DE EMPRESA
// ======================================================

private void actualizarInformacionEmpresa() {

    if (etiquetaNombreEmpresa != null) {

        etiquetaNombreEmpresa.setText(
            nombreEmpresa.isEmpty()
                ? "No configurada"
                : nombreEmpresa
        );
    }

    if (etiquetaNitEmpresa != null) {

        etiquetaNitEmpresa.setText(
            nitEmpresa.isEmpty()
                ? "No registrado"
                : nitEmpresa
        );
    }

    if (campoNombreEmpresa != null) {

        campoNombreEmpresa.setText(
            nombreEmpresa
        );
    }

    if (campoNitEmpresa != null) {

        campoNitEmpresa.setText(
            nitEmpresa
        );
    }
}


// ======================================================
// 38. OBTENER ADMINISTRADOR PRINCIPAL
// ======================================================

private String obtenerAdministradorPrincipal() {

    for (String[] usuario : usuarios) {

        if (
            usuario[7].equalsIgnoreCase("Administrador")
            && usuario[8].equalsIgnoreCase("Activo")
        ) {

            return usuario[0];
        }
    }

    return "No registrado";
}

// ======================================================
// 39. PANEL DE ROLES Y PERMISOS
// ======================================================

private JPanel crearPanelRoles() {

    JPanel panel = new JPanel(new BorderLayout(0, 22));
    panel.setBackground(FONDO);
    panel.setBorder(new EmptyBorder(30, 35, 30, 35));

    JPanel encabezado = new JPanel();
    encabezado.setLayout(new BoxLayout(encabezado, BoxLayout.Y_AXIS));
    encabezado.setOpaque(false);

    JLabel titulo = new JLabel("Roles y permisos");
    titulo.setFont(new Font("Segoe UI", Font.BOLD, 25));
    titulo.setForeground(TEXTO);

    JLabel subtitulo = new JLabel(
        "Consulta los perfiles disponibles y sus niveles de acceso."
    );
    subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    subtitulo.setForeground(TEXTO_SECUNDARIO);

    encabezado.add(titulo);
    encabezado.add(Box.createVerticalStrut(6));
    encabezado.add(subtitulo);

    panel.add(encabezado, BorderLayout.NORTH);

    JPanel contenedorTarjetas = new JPanel(
        new GridLayout(0, 2, 18, 18)
    );
    contenedorTarjetas.setOpaque(false);

    contenedorTarjetas.add(
        crearTarjetaRol(
            "Administrador",
            "Tiene acceso completo a la administración de la empresa.",
            AZUL,
            new String[]{
                "Administrar usuarios",
                "Consultar todos los módulos",
                "Gestionar roles y permisos",
                "Modificar información empresarial",
                "Consultar reportes y estadísticas",
                "Consultar historial de actividad"
            }
        )
    );

    contenedorTarjetas.add(
        crearTarjetaRol(
            "Empleado",
            "Accede a las herramientas operativas según sus funciones.",
            VERDE,
            new String[]{
                "Consultar información autorizada",
                "Gestionar operaciones permitidas",
                "Consultar información de ventas",
                "Acceder a los módulos asignados"
            }
        )
    );

    contenedorTarjetas.add(
        crearTarjetaRol(
            "Vendedor",
            "Se enfoca en la atención al cliente y las operaciones de venta.",
            NARANJA,
            new String[]{
                "Consultar inventario",
                "Registrar ventas",
                "Consultar productos disponibles",
                "Consultar sus operaciones"
            }
        )
    );

    JScrollPane scroll = new JScrollPane(contenedorTarjetas);
    scroll.setBorder(null);
    scroll.getViewport().setBackground(FONDO);
    scroll.getVerticalScrollBar().setUnitIncrement(16);

    panel.add(scroll, BorderLayout.CENTER);

    return panel;
}


// ======================================================
// 40. TARJETA VISUAL DE ROL
// ======================================================

private JPanel crearTarjetaRol(
        String nombre,
        String descripcion,
        Color colorIndicador,
        String[] permisos) {

    JPanel tarjeta = crearTarjetaBase();
    tarjeta.setLayout(new BorderLayout(0, 15));

    tarjeta.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDE),
            new EmptyBorder(20, 20, 20, 20)
        )
    );

    JPanel encabezado = new JPanel(
        new BorderLayout(12, 0)
    );
    encabezado.setOpaque(false);

    JPanel indicador = new JPanel();
    indicador.setBackground(colorIndicador);
    indicador.setPreferredSize(new Dimension(5, 48));

    JPanel textos = new JPanel();
    textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
    textos.setOpaque(false);

    JLabel etiquetaNombre = new JLabel(nombre);
    etiquetaNombre.setFont(new Font("Segoe UI", Font.BOLD, 17));
    etiquetaNombre.setForeground(TEXTO);

    JLabel etiquetaDescripcion = new JLabel(
        "<html><div style='width:230px;'>" +
        descripcion +
        "</div></html>"
    );
    etiquetaDescripcion.setFont(
        new Font("Segoe UI", Font.PLAIN, 11)
    );
    etiquetaDescripcion.setForeground(TEXTO_SECUNDARIO);

    textos.add(etiquetaNombre);
    textos.add(Box.createVerticalStrut(5));
    textos.add(etiquetaDescripcion);

    encabezado.add(indicador, BorderLayout.WEST);
    encabezado.add(textos, BorderLayout.CENTER);

    JSeparator separador = new JSeparator();
    separador.setForeground(BORDE);

    JPanel listaPermisos = new JPanel();
    listaPermisos.setLayout(
        new BoxLayout(listaPermisos, BoxLayout.Y_AXIS)
    );
    listaPermisos.setOpaque(false);

    JLabel tituloPermisos = new JLabel("PERMISOS DEL ROL");
    tituloPermisos.setFont(
        new Font("Segoe UI", Font.BOLD, 10)
    );
    tituloPermisos.setForeground(TEXTO_SECUNDARIO);

    listaPermisos.add(tituloPermisos);
    listaPermisos.add(Box.createVerticalStrut(12));

    for (String permiso : permisos) {

        JPanel fila = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 8, 3)
        );
        fila.setOpaque(false);

        JLabel check = new JLabel("✓");
        check.setFont(new Font("Segoe UI", Font.BOLD, 13));
        check.setForeground(colorIndicador);

        JLabel texto = new JLabel(permiso);
        texto.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        texto.setForeground(TEXTO);

        fila.add(check);
        fila.add(texto);

        listaPermisos.add(fila);
    }

    tarjeta.add(encabezado, BorderLayout.NORTH);
    tarjeta.add(separador, BorderLayout.CENTER);
    tarjeta.add(listaPermisos, BorderLayout.SOUTH);

    return tarjeta;
}


// ======================================================
// 41. PANEL DE ACTIVIDAD
// ======================================================

private JPanel crearPanelActividad() {

    JPanel panel = new JPanel(new BorderLayout(0, 22));
    panel.setBackground(FONDO);
    panel.setBorder(new EmptyBorder(30, 35, 30, 35));

    JPanel encabezado = new JPanel();
    encabezado.setLayout(new BoxLayout(encabezado, BoxLayout.Y_AXIS));
    encabezado.setOpaque(false);

    JLabel titulo = new JLabel("Historial de actividad");
    titulo.setFont(new Font("Segoe UI", Font.BOLD, 25));
    titulo.setForeground(TEXTO);

    JLabel subtitulo = new JLabel(
        "Consulta los movimientos realizados desde la administración."
    );
    subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    subtitulo.setForeground(TEXTO_SECUNDARIO);

    encabezado.add(titulo);
    encabezado.add(Box.createVerticalStrut(6));
    encabezado.add(subtitulo);

    panel.add(encabezado, BorderLayout.NORTH);

    JPanel tarjeta = crearTarjetaBase();
    tarjeta.setLayout(new BorderLayout(0, 15));
    tarjeta.setBorder(new EmptyBorder(20, 20, 20, 20));

    modeloActividad = new DefaultTableModel(
        new Object[]{
            "Fecha",
            "Hora",
            "Usuario",
            "Acción",
            "Descripción"
        },
        0
    ) {
        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };

    tablaActividad = new JTable(modeloActividad);
    configurarTablaAdministracion(tablaActividad);

    JScrollPane scroll = new JScrollPane(tablaActividad);
    scroll.setBorder(BorderFactory.createLineBorder(BORDE));
    scroll.getViewport().setBackground(BLANCO);

    JLabel etiquetaRegistros = new JLabel(
        "REGISTROS DE ACTIVIDAD"
    );
    etiquetaRegistros.setFont(
        new Font("Segoe UI", Font.BOLD, 11)
    );
    etiquetaRegistros.setForeground(TEXTO_SECUNDARIO);

    tarjeta.add(etiquetaRegistros, BorderLayout.NORTH);
    tarjeta.add(scroll, BorderLayout.CENTER);

    panel.add(tarjeta, BorderLayout.CENTER);

    return panel;
}


// ======================================================
// 42. CONFIGURAR TABLAS DE ADMINISTRACIÓN
// ======================================================

private void configurarTablaAdministracion(JTable tabla) {

    tabla.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    tabla.setForeground(TEXTO);
    tabla.setBackground(BLANCO);
    tabla.setRowHeight(38);
    tabla.setShowVerticalLines(false);
    tabla.setGridColor(BORDE);
    tabla.setSelectionBackground(AZUL_CLARO);
    tabla.setSelectionForeground(TEXTO);
    tabla.setFillsViewportHeight(true);

    tabla.getTableHeader().setFont(
        new Font("Segoe UI", Font.BOLD, 12)
    );

    tabla.getTableHeader().setBackground(
        new Color(245, 247, 251)
    );

    tabla.getTableHeader().setForeground(TEXTO);

    tabla.getTableHeader().setPreferredSize(
        new Dimension(0, 42)
    );
}


// ======================================================
// 43. REGISTRAR ACTIVIDAD
// ======================================================

private void registrarActividad(
        String accion,
        String descripcion) {

    if (modeloActividad == null) {
        return;
    }

    String fecha = LocalDate.now().format(
        DateTimeFormatter.ofPattern("dd/MM/yyyy")
    );

    String hora = LocalTime.now().format(
        DateTimeFormatter.ofPattern("hh:mm a")
    );

    modeloActividad.insertRow(
        0,
        new Object[]{
            fecha,
            hora,
            "Administrador",
            accion,
            descripcion
        }
    );
}


// ======================================================
// 44. CARGAR USUARIOS INICIALES
// ======================================================

private void cargarUsuariosIniciales() {

    usuarios.clear();

    usuarios.add(new String[]{
        "Luis Ferney Rodriguez Sanabria",
        "CC",
        "1000000001",
        "admin@contiinuo.com",
        "3000000000",
        "Sede principal",
        "admin",
        "Administrador",
        "Activo",
        LocalDate.now().format(
            DateTimeFormatter.ofPattern("dd/MM/yyyy")
        )
    });
}


// ======================================================
// 45. ACTUALIZAR ESTADÍSTICAS
// ======================================================

private void actualizarEstadisticas() {

    int total = usuarios.size();
    int administradores = 0;
    int activos = 0;
    int inactivos = 0;

    for (String[] usuario : usuarios) {

        if (usuario[7].equalsIgnoreCase("Administrador")) {
            administradores++;
        }

        if (usuario[8].equalsIgnoreCase("Activo")) {
            activos++;
        } else {
            inactivos++;
        }
    }

    if (etiquetaTotalUsuarios != null) {
        etiquetaTotalUsuarios.setText(
            String.valueOf(total)
        );
    }

    if (etiquetaAdministradores != null) {
        etiquetaAdministradores.setText(
            String.valueOf(administradores)
        );
    }

    if (etiquetaUsuariosActivos != null) {
        etiquetaUsuariosActivos.setText(
            String.valueOf(activos)
        );
    }

    if (etiquetaUsuariosInactivos != null) {
        etiquetaUsuariosInactivos.setText(
            String.valueOf(inactivos)
        );
    }
}

// ======================================================
// 46. REGISTRAR ACTIVIDAD DE USUARIOS
// ======================================================

private void registrarActividadUsuario(
        String accion,
        String nombreUsuario,
        String descripcion) {

    registrarActividad(
        accion,
        descripcion + " Usuario: " + nombreUsuario
    );
}


// ======================================================
// 47. ACTUALIZAR INFORMACIÓN GENERAL
// ======================================================

private void actualizarInformacionGeneral() {

    // Actualizar tabla de usuarios
    actualizarTablaUsuarios();

    // Actualizar estadísticas
    actualizarEstadisticas();

    // Actualizar información de la empresa
    actualizarInformacionEmpresa();

    // Actualizar visualmente el panel
    revalidate();
    repaint();
}


// ======================================================
// 48. ACTUALIZAR TODA LA INTERFAZ
// ======================================================

private void actualizarInterfazAdministrador() {

    actualizarInformacionGeneral();

    // Actualizar historial
    if (tablaActividad != null) {
        tablaActividad.revalidate();
        tablaActividad.repaint();
    }

    // Refrescar panel principal
    if (panelContenido != null) {
        panelContenido.revalidate();
        panelContenido.repaint();
    }
}

}
































