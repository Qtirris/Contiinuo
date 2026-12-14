package interfaz;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class PanelAyuda extends JPanel {

    // ==========================================
    // COLORES
    // ==========================================

    private final Color AZUL_OSCURO = new Color(25, 48, 85);
    private final Color AZUL = new Color(30, 105, 210);
    private final Color AZUL_CLARO = new Color(232, 241, 255);
    private final Color FONDO = new Color(245, 247, 251);
    private final Color BLANCO = Color.WHITE;
    private final Color TEXTO = new Color(35, 45, 65);
    private final Color TEXTO_SECUNDARIO = new Color(115, 125, 145);
    private final Color BORDE = new Color(230, 234, 241);
    private final Color VERDE = new Color(35, 155, 105);

    // ==========================================
    // COMPONENTES PRINCIPALES
    // ==========================================

    private JPanel panelContenido;
    private CardLayout cardLayout;

    private JButton botonActivo;

    private JTextField campoBuscar;

    private JButton botonInicio;
    private JButton botonGuias;
    private JButton botonPreguntas;
    private JButton botonProblemas;
    private JButton botonSoporte;
    private JButton botonAcerca;

    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public PanelAyuda() {

        setLayout(new BorderLayout());
        setBackground(FONDO);

        construirInterfaz();

        mostrarSeccion("Inicio", botonInicio);
    }

    // ==========================================
    // CONSTRUIR INTERFAZ
    // ==========================================

    private void construirInterfaz() {

        // MENÚ LATERAL
        add(crearMenuLateral(), BorderLayout.WEST);

        // CONTENIDO DERECHO
        JPanel derecha = new JPanel(new BorderLayout());
        derecha.setBackground(FONDO);

        derecha.add(crearEncabezado(), BorderLayout.NORTH);

        // CONTENIDO CENTRAL
        cardLayout = new CardLayout();
        panelContenido = new JPanel(cardLayout);
        panelContenido.setBackground(FONDO);

        panelContenido.add(crearInicio(), "Inicio");
        panelContenido.add(crearGuias(), "Guias");
        panelContenido.add(crearPreguntas(), "Preguntas");
        panelContenido.add(crearProblemas(), "Problemas");
        panelContenido.add(crearSoporte(), "Soporte");
        panelContenido.add(crearAcerca(), "Acerca");

        derecha.add(panelContenido, BorderLayout.CENTER);

        add(derecha, BorderLayout.CENTER);
    }

    // ==========================================
    // MENÚ LATERAL
    // ==========================================

    private JPanel crearMenuLateral() {

        JPanel menu = new JPanel();

        menu.setPreferredSize(new Dimension(235, 0));
        menu.setBackground(BLANCO);
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));

        menu.setBorder(BorderFactory.createMatteBorder(
            0, 0, 0, 1, BORDE
        ));

        JLabel titulo = new JLabel("CENTRO DE AYUDA");

        titulo.setFont(new Font("Arial", Font.BOLD, 17));
        titulo.setForeground(AZUL_OSCURO);
        titulo.setBorder(new EmptyBorder(30, 20, 30, 10));
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        menu.add(titulo);

        botonInicio = crearBotonMenu("⌂", "Inicio");
        botonGuias = crearBotonMenu("▤", "Guías de uso");
        botonPreguntas = crearBotonMenu("?", "Preguntas frecuentes");
        botonProblemas = crearBotonMenu("⚠", "Solución de problemas");
        botonSoporte = crearBotonMenu("✉", "Contactar soporte");
        botonAcerca = crearBotonMenu("ⓘ", "Acerca de Contiinuo");

        menu.add(botonInicio);
        menu.add(botonGuias);
        menu.add(botonPreguntas);
        menu.add(botonProblemas);
        menu.add(botonSoporte);
        menu.add(botonAcerca);

        return menu;
    }

    // ==========================================
    // BOTONES DEL MENÚ
    // ==========================================

    private JButton crearBotonMenu(String icono, String texto) {

        JButton boton = new JButton(icono + "    " + texto);

        boton.setFont(new Font("Arial", Font.PLAIN, 13));
        boton.setForeground(TEXTO_SECUNDARIO);
        boton.setBackground(BLANCO);

        boton.setHorizontalAlignment(SwingConstants.LEFT);

        boton.setMaximumSize(new Dimension(235, 52));
        boton.setPreferredSize(new Dimension(235, 52));

        boton.setBorder(new EmptyBorder(0, 20, 0, 8));

        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        boton.addActionListener(e -> {

            String seccion = "";

            if (boton == botonInicio) {
                seccion = "Inicio";
            } else if (boton == botonGuias) {
                seccion = "Guias";
            } else if (boton == botonPreguntas) {
                seccion = "Preguntas";
            } else if (boton == botonProblemas) {
                seccion = "Problemas";
            } else if (boton == botonSoporte) {
                seccion = "Soporte";
            } else if (boton == botonAcerca) {
                seccion = "Acerca";
            }

            mostrarSeccion(seccion, boton);
        });

        return boton;
    }

    // ==========================================
    // ENCABEZADO
    // ==========================================

    private JPanel crearEncabezado() {

        JPanel encabezado = new JPanel(new BorderLayout());

        encabezado.setBackground(BLANCO);
        encabezado.setPreferredSize(new Dimension(0, 85));

        encabezado.setBorder(BorderFactory.createMatteBorder(
            0, 0, 1, 0, BORDE
        ));

        JPanel textos = new JPanel();

        textos.setLayout(new BoxLayout(
            textos, BoxLayout.Y_AXIS
        ));

        textos.setBackground(BLANCO);
        textos.setBorder(new EmptyBorder(17, 30, 12, 10));

        JLabel titulo = new JLabel("Centro de ayuda");

        titulo.setFont(new Font("Arial", Font.BOLD, 21));
        titulo.setForeground(AZUL_OSCURO);

        JLabel subtitulo = new JLabel(
            "Encuentra respuestas y aprende a utilizar Contiinuo."
        );

        subtitulo.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitulo.setForeground(TEXTO_SECUNDARIO);

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(5));
        textos.add(subtitulo);

        encabezado.add(textos, BorderLayout.WEST);

        return encabezado;
    }

    // ==========================================
    // CAMBIAR SECCIÓN
    // ==========================================

    private void mostrarSeccion(String seccion, JButton boton) {

        cardLayout.show(panelContenido, seccion);

        if (botonActivo != null) {

            botonActivo.setBackground(BLANCO);
            botonActivo.setForeground(TEXTO_SECUNDARIO);
        }

        botonActivo = boton;

        if (botonActivo != null) {

            botonActivo.setBackground(AZUL_CLARO);
            botonActivo.setForeground(AZUL);
        }
    }

        // ==========================================
    // PANEL DE INICIO
    // ==========================================

    private JPanel crearInicio() {

        JPanel panel = crearPanelBase();

        JPanel contenido = new JPanel();

        contenido.setLayout(new BoxLayout(
            contenido, BoxLayout.Y_AXIS
        ));

        contenido.setBackground(FONDO);

        // PRESENTACIÓN
        JPanel bienvenida = new JPanel(
            new BorderLayout(20, 10)
        );

        bienvenida.setBackground(AZUL_OSCURO);

        bienvenida.setBorder(new EmptyBorder(
            30, 30, 30, 30
        ));

        JLabel titulo = new JLabel(
            "<html><font color='white' size='6'>¿Cómo podemos ayudarte?</font>"
            + "<br><br><font color='#DCE7F7' size='3'>"
            + "Encuentra información para aprovechar todas las herramientas "
            + "de Contiinuo.</font></html>"
        );

        bienvenida.add(titulo, BorderLayout.CENTER);

        contenido.add(bienvenida);
        contenido.add(Box.createVerticalStrut(25));

        // BUSCADOR
        JLabel tituloBuscar = new JLabel(
            "¿Qué necesitas encontrar?"
        );

        tituloBuscar.setFont(new Font("Arial", Font.BOLD, 19));
        tituloBuscar.setForeground(TEXTO);

        tituloBuscar.setAlignmentX(Component.LEFT_ALIGNMENT);

        contenido.add(tituloBuscar);
        contenido.add(Box.createVerticalStrut(12));

        JPanel buscador = new JPanel(new BorderLayout(10, 0));

        buscador.setBackground(BLANCO);
        buscador.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDE),
            new EmptyBorder(8, 10, 8, 8)
        ));

        campoBuscar = new JTextField();

        campoBuscar.setFont(new Font("Arial", Font.PLAIN, 14));
        campoBuscar.setBorder(null);

        campoBuscar.setToolTipText(
            "Ejemplo: registrar producto, ventas, caja..."
        );

        JButton botonBuscar = new JButton("Buscar");

        botonBuscar.setBackground(AZUL);
        botonBuscar.setForeground(BLANCO);
        botonBuscar.setFont(new Font("Arial", Font.BOLD, 13));
        botonBuscar.setFocusPainted(false);
        botonBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        botonBuscar.addActionListener(e -> buscarAyuda());

        campoBuscar.addActionListener(e -> buscarAyuda());

        buscador.add(campoBuscar, BorderLayout.CENTER);
        buscador.add(botonBuscar, BorderLayout.EAST);

        buscador.setMaximumSize(new Dimension(
            Integer.MAX_VALUE, 48
        ));

        buscador.setAlignmentX(Component.LEFT_ALIGNMENT);

        contenido.add(buscador);
        contenido.add(Box.createVerticalStrut(30));

        // ACCESOS RÁPIDOS
        JLabel tituloAccesos = new JLabel("Explora el centro de ayuda");

        tituloAccesos.setFont(new Font("Arial", Font.BOLD, 19));
        tituloAccesos.setForeground(TEXTO);
        tituloAccesos.setAlignmentX(Component.LEFT_ALIGNMENT);

        contenido.add(tituloAccesos);
        contenido.add(Box.createVerticalStrut(18));

        JPanel tarjetas = new JPanel(
            new GridLayout(2, 2, 15, 15)
        );

        tarjetas.setBackground(FONDO);
        tarjetas.setMaximumSize(new Dimension(
            Integer.MAX_VALUE, 250
        ));

        tarjetas.setAlignmentX(Component.LEFT_ALIGNMENT);

        tarjetas.add(crearTarjetaAcceso(
            "▤",
            "Guías de uso",
            "Aprende a utilizar los módulos.",
            "Guias",
            botonGuias
        ));

        tarjetas.add(crearTarjetaAcceso(
            "?",
            "Preguntas frecuentes",
            "Encuentra respuestas rápidas.",
            "Preguntas",
            botonPreguntas
        ));

        tarjetas.add(crearTarjetaAcceso(
            "⚠",
            "Solución de problemas",
            "Resuelve inconvenientes comunes.",
            "Problemas",
            botonProblemas
        ));

        tarjetas.add(crearTarjetaAcceso(
            "✉",
            "Contactar soporte",
            "Conoce cómo solicitar asistencia.",
            "Soporte",
            botonSoporte
        ));

        contenido.add(tarjetas);

        contenido.add(Box.createVerticalStrut(25));

        JLabel nota = new JLabel(
            "Contiinuo | Tu negocio, organizado en un solo lugar."
        );

        nota.setFont(new Font("Arial", Font.PLAIN, 13));
        nota.setForeground(TEXTO_SECUNDARIO);
        nota.setAlignmentX(Component.LEFT_ALIGNMENT);

        contenido.add(nota);

        panel.add(contenido, BorderLayout.NORTH);

        return panel;
    }

    // ==========================================
    // TARJETAS DE ACCESO
    // ==========================================

    private JButton crearTarjetaAcceso(
        String icono,
        String titulo,
        String descripcion,
        String seccion,
        JButton botonMenu
    ) {

        JButton tarjeta = new JButton();

        tarjeta.setLayout(new BorderLayout(10, 8));
        tarjeta.setBackground(BLANCO);

        tarjeta.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDE),
            new EmptyBorder(15, 18, 15, 18)
        ));

        tarjeta.setFocusPainted(false);
        tarjeta.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JPanel contenido = new JPanel();

        contenido.setLayout(new BoxLayout(
            contenido, BoxLayout.Y_AXIS
        ));

        contenido.setBackground(BLANCO);

        JLabel etiquetaIcono = new JLabel(icono);

        etiquetaIcono.setFont(new Font("Arial", Font.BOLD, 26));
        etiquetaIcono.setForeground(AZUL);

        JLabel etiquetaTitulo = new JLabel(titulo);

        etiquetaTitulo.setFont(new Font("Arial", Font.BOLD, 15));
        etiquetaTitulo.setForeground(AZUL_OSCURO);

        JLabel etiquetaDescripcion = new JLabel(
            "<html>" + descripcion + "</html>"
        );

        etiquetaDescripcion.setFont(
            new Font("Arial", Font.PLAIN, 12)
        );

        etiquetaDescripcion.setForeground(TEXTO_SECUNDARIO);

        contenido.add(etiquetaIcono);
        contenido.add(Box.createVerticalStrut(8));
        contenido.add(etiquetaTitulo);
        contenido.add(Box.createVerticalStrut(6));
        contenido.add(etiquetaDescripcion);

        tarjeta.add(contenido, BorderLayout.CENTER);

        tarjeta.addActionListener(e ->
            mostrarSeccion(seccion, botonMenu)
        );

        return tarjeta;
    }

    // ==========================================
    // PANEL DE GUÍAS DE USO
    // ==========================================

    private JPanel crearGuias() {

        JPanel panel = crearPanelBase();

        JPanel contenido = crearContenidoVertical();

        agregarEncabezadoSeccion(
            contenido,
            "Guías de uso",
            "Aprende paso a paso cómo utilizar las herramientas de Contiinuo."
        );

        agregarGuia(
            contenido,
            "Inventario",
            "Aprende a registrar, consultar y administrar tus productos.",
            "1. Ingresa al módulo Inventario.\n"
            + "2. Selecciona la opción para registrar un producto.\n"
            + "3. Completa la información solicitada.\n"
            + "4. Guarda el registro.\n"
            + "5. Consulta los productos desde la tabla."
        );

        agregarGuia(
            contenido,
            "Ventas",
            "Aprende a realizar ventas y gestionar el carrito.",
            "1. Ingresa al módulo Ventas.\n"
            + "2. Busca el producto que deseas vender.\n"
            + "3. Agrégalo al carrito.\n"
            + "4. Completa los datos del cliente.\n"
            + "5. Selecciona el medio de pago.\n"
            + "6. Finaliza la venta."
        );

        agregarGuia(
            contenido,
            "Compras",
            "Conoce cómo registrar las compras de mercancía.",
            "1. Ingresa al módulo Compras.\n"
            + "2. Selecciona la opción de registrar compra.\n"
            + "3. Completa los datos del proveedor.\n"
            + "4. Agrega los productos adquiridos.\n"
            + "5. Revisa la información.\n"
            + "6. Guarda la compra."
        );

        agregarGuia(
            contenido,
            "Caja",
            "Consulta los movimientos y valores registrados.",
            "1. Ingresa al módulo Caja.\n"
            + "2. Consulta los ingresos registrados.\n"
            + "3. Revisa los medios de pago.\n"
            + "4. Verifica los movimientos de caja."
        );

        agregarGuia(
            contenido,
            "Contabilidad",
            "Consulta los resultados y movimientos del negocio.",
            "1. Ingresa al módulo Contabilidad.\n"
            + "2. Revisa los ingresos y ganancias.\n"
            + "3. Consulta los datos disponibles.\n"
            + "4. Verifica la información registrada."
        );

        agregarGuia(
            contenido,
            "Cierre del día",
            "Aprende a consultar y finalizar la jornada.",
            "1. Ingresa a Cierre del día.\n"
            + "2. Revisa las ventas realizadas.\n"
            + "3. Verifica los valores de caja.\n"
            + "4. Consulta el resumen de la jornada."
        );

        agregarGuia(
            contenido,
            "Administrador",
            "Conoce cómo gestionar usuarios y datos de la empresa.",
            "1. Abre la sección Administrador.\n"
            + "2. Consulta la información de la empresa.\n"
            + "3. Gestiona los usuarios registrados.\n"
            + "4. Revisa los roles y permisos disponibles."
        );

        panel.add(contenido, BorderLayout.NORTH);

        return panel;
    }

    // ==========================================
    // AGREGAR GUÍA
    // ==========================================

    private void agregarGuia(
        JPanel panel,
        String titulo,
        String descripcion,
        String instrucciones
    ) {

        JPanel tarjeta = crearTarjetaBase();

        tarjeta.setLayout(new BorderLayout(15, 5));

        JPanel textos = new JPanel();

        textos.setLayout(new BoxLayout(
            textos, BoxLayout.Y_AXIS
        ));

        textos.setBackground(BLANCO);

        JLabel nombre = new JLabel(titulo);

        nombre.setFont(new Font("Arial", Font.BOLD, 16));
        nombre.setForeground(AZUL_OSCURO);

        JLabel detalle = new JLabel(descripcion);

        detalle.setFont(new Font("Arial", Font.PLAIN, 12));
        detalle.setForeground(TEXTO_SECUNDARIO);

        textos.add(nombre);
        textos.add(Box.createVerticalStrut(6));
        textos.add(detalle);

        JButton boton = crearBotonAccion("Ver guía");

        boton.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                this,
                instrucciones,
                "Guía de " + titulo,
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        tarjeta.add(textos, BorderLayout.CENTER);
        tarjeta.add(boton, BorderLayout.EAST);

        panel.add(tarjeta);
        panel.add(Box.createVerticalStrut(12));
    }

        // ==========================================
    // PREGUNTAS FRECUENTES
    // ==========================================

    private JPanel crearPreguntas() {

        JPanel panel = crearPanelBase();

        JPanel contenido = crearContenidoVertical();

        agregarEncabezadoSeccion(
            contenido,
            "Preguntas frecuentes",
            "Respuestas a las dudas más comunes sobre Contiinuo."
        );

        agregarPregunta(
            contenido,
            "¿Cómo puedo registrar un producto?",
            "Ingresa al módulo Inventario, selecciona registrar "
            + "producto, completa los campos solicitados y guarda "
            + "la información."
        );

        agregarPregunta(
            contenido,
            "¿Cómo puedo realizar una venta?",
            "Ingresa a Ventas, busca los productos, agrégalos al "
            + "carrito, completa los datos necesarios y finaliza "
            + "la operación."
        );

        agregarPregunta(
            contenido,
            "¿Dónde puedo consultar mis ventas?",
            "Puedes consultar las operaciones desde los módulos "
            + "Ventas, Caja y Buscar, según la información que necesites."
        );

        agregarPregunta(
            contenido,
            "¿Cómo puedo modificar los datos de mi empresa?",
            "Ingresa al apartado Administrador y consulta la sección "
            + "de información de la empresa."
        );

        agregarPregunta(
            contenido,
            "¿Cómo puedo agregar un empleado?",
            "Ingresa a Administrador, abre la sección Usuarios y "
            + "utiliza la opción de registrar un nuevo usuario."
        );

        agregarPregunta(
            contenido,
            "¿Cómo puedo cambiar mi contraseña?",
            "Utiliza la opción de recuperación o cambio de contraseña "
            + "disponible en el acceso al sistema."
        );

        agregarPregunta(
            contenido,
            "¿Dónde puedo consultar el cierre del día?",
            "Ingresa al módulo Cierre del día para consultar el "
            + "resumen de la jornada."
        );

        agregarPregunta(
            contenido,
            "¿Puedo cambiar las preferencias del sistema?",
            "Sí. Ingresa al botón de Configuración para modificar "
            + "las preferencias disponibles."
        );

        panel.add(contenido, BorderLayout.NORTH);

        return panel;
    }

    // ==========================================
    // AGREGAR PREGUNTA
    // ==========================================

    private void agregarPregunta(
        JPanel panel,
        String pregunta,
        String respuesta
    ) {

        JPanel tarjeta = crearTarjetaBase();

        tarjeta.setLayout(new BorderLayout(10, 0));

        JLabel texto = new JLabel(
            "<html><b>" + pregunta + "</b></html>"
        );

        texto.setFont(new Font("Arial", Font.PLAIN, 14));
        texto.setForeground(TEXTO);

        JButton boton = crearBotonAccion("Consultar");

        boton.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                respuesta,
                pregunta,
                JOptionPane.INFORMATION_MESSAGE
            )
        );

        tarjeta.add(texto, BorderLayout.CENTER);
        tarjeta.add(boton, BorderLayout.EAST);

        panel.add(tarjeta);
        panel.add(Box.createVerticalStrut(10));
    }

    // ==========================================
    // SOLUCIÓN DE PROBLEMAS
    // ==========================================

    private JPanel crearProblemas() {

        JPanel panel = crearPanelBase();

        JPanel contenido = crearContenidoVertical();

        agregarEncabezadoSeccion(
            contenido,
            "Solución de problemas",
            "Consulta algunas recomendaciones cuando tengas inconvenientes."
        );

        agregarProblema(
            contenido,
            "No puedo iniciar sesión",
            "Verifica que el correo y la contraseña sean correctos. "
            + "Comprueba también que no existan espacios adicionales "
            + "en los campos."
        );

        agregarProblema(
            contenido,
            "No aparecen mis productos",
            "Verifica que los productos hayan sido registrados "
            + "correctamente y revisa los filtros de búsqueda."
        );

        agregarProblema(
            contenido,
            "No puedo registrar una venta",
            "Comprueba que el producto tenga existencias disponibles "
            + "y que los datos solicitados estén completos."
        );

        agregarProblema(
            contenido,
            "No se guardan mis cambios",
            "Comprueba que hayas utilizado el botón Guardar cambios "
            + "y que los datos ingresados sean válidos."
        );

        agregarProblema(
            contenido,
            "Tengo inconvenientes con la caja",
            "Verifica los movimientos registrados y revisa la "
            + "información de los medios de pago."
        );

        agregarProblema(
            contenido,
            "No puedo cambiar las preferencias",
            "Comprueba que estés utilizando las opciones disponibles "
            + "y que hayas guardado los cambios."
        );

        panel.add(contenido, BorderLayout.NORTH);

        return panel;
    }

    // ==========================================
    // AGREGAR PROBLEMA
    // ==========================================

    private void agregarProblema(
        JPanel panel,
        String titulo,
        String solucion
    ) {

        JPanel tarjeta = crearTarjetaBase();

        tarjeta.setLayout(new BorderLayout(12, 5));

        JLabel icono = new JLabel("⚠");

        icono.setFont(new Font("Arial", Font.BOLD, 23));
        icono.setForeground(new Color(225, 150, 35));

        JPanel textos = new JPanel();

        textos.setLayout(new BoxLayout(
            textos, BoxLayout.Y_AXIS
        ));

        textos.setBackground(BLANCO);

        JLabel nombre = new JLabel(titulo);

        nombre.setFont(new Font("Arial", Font.BOLD, 14));
        nombre.setForeground(TEXTO);

        JLabel detalle = new JLabel(
            "<html>" + solucion + "</html>"
        );

        detalle.setFont(new Font("Arial", Font.PLAIN, 12));
        detalle.setForeground(TEXTO_SECUNDARIO);

        textos.add(nombre);
        textos.add(Box.createVerticalStrut(7));
        textos.add(detalle);

        tarjeta.add(icono, BorderLayout.WEST);
        tarjeta.add(textos, BorderLayout.CENTER);

        panel.add(tarjeta);
        panel.add(Box.createVerticalStrut(12));
    }

    // ==========================================
    // CONTACTAR SOPORTE
    // ==========================================

    private JPanel crearSoporte() {

        JPanel panel = crearPanelBase();

        JPanel contenido = crearContenidoVertical();

        agregarEncabezadoSeccion(
            contenido,
            "Contactar soporte",
            "Estamos aquí para ayudarte a resolver tus inquietudes."
        );

        JPanel tarjeta = crearTarjetaBase();

        tarjeta.setLayout(new BoxLayout(
            tarjeta, BoxLayout.Y_AXIS
        ));

        JLabel titulo = new JLabel("Centro de atención");

        titulo.setFont(new Font("Arial", Font.BOLD, 21));
        titulo.setForeground(AZUL_OSCURO);

        JLabel descripcion = new JLabel(
            "<html>Si tienes problemas utilizando Contiinuo, "
            + "puedes comunicarte con el administrador de tu empresa "
            + "o con el equipo encargado del soporte del sistema.</html>"
        );

        descripcion.setFont(new Font("Arial", Font.PLAIN, 14));
        descripcion.setForeground(TEXTO_SECUNDARIO);

        JLabel correo = new JLabel(
            "Correo electrónico: pendiente de configurar"
        );

        JLabel telefono = new JLabel(
            "Teléfono de soporte: pendiente de configurar"
        );

        JLabel horario = new JLabel(
            "Horario de atención: pendiente de configurar"
        );

        correo.setFont(new Font("Arial", Font.PLAIN, 14));
        telefono.setFont(new Font("Arial", Font.PLAIN, 14));
        horario.setFont(new Font("Arial", Font.PLAIN, 14));

        correo.setForeground(TEXTO);
        telefono.setForeground(TEXTO);
        horario.setForeground(TEXTO);

        tarjeta.add(titulo);
        tarjeta.add(Box.createVerticalStrut(15));
        tarjeta.add(descripcion);
        tarjeta.add(Box.createVerticalStrut(25));
        tarjeta.add(correo);
        tarjeta.add(Box.createVerticalStrut(12));
        tarjeta.add(telefono);
        tarjeta.add(Box.createVerticalStrut(12));
        tarjeta.add(horario);

        contenido.add(tarjeta);

        contenido.add(Box.createVerticalStrut(20));

        JLabel recomendacion = new JLabel(
            "<html><b>Recomendación:</b> cuando reportes un problema, "
            + "describe qué estabas haciendo y qué mensaje apareció.</html>"
        );

        recomendacion.setFont(new Font("Arial", Font.PLAIN, 13));
        recomendacion.setForeground(TEXTO_SECUNDARIO);

        contenido.add(recomendacion);

        panel.add(contenido, BorderLayout.NORTH);

        return panel;
    }

        // ==========================================
    // ACERCA DE CONTIINUO
    // ==========================================

    private JPanel crearAcerca() {

        JPanel panel = crearPanelBase();

        JPanel contenido = crearContenidoVertical();

        JPanel tarjeta = crearTarjetaBase();

        tarjeta.setLayout(new BoxLayout(
            tarjeta, BoxLayout.Y_AXIS
        ));

        JLabel logo = new JLabel("CONTIIINUO");

        logo.setFont(new Font("Arial", Font.BOLD, 32));
        logo.setForeground(AZUL);

        JLabel nombre = new JLabel(
            "Sistema de gestión empresarial"
        );

        nombre.setFont(new Font("Arial", Font.BOLD, 19));
        nombre.setForeground(AZUL_OSCURO);

        JLabel version = new JLabel(
            "Versión del sistema: 1.0"
        );

        version.setFont(new Font("Arial", Font.PLAIN, 14));
        version.setForeground(TEXTO_SECUNDARIO);

        JLabel descripcion = new JLabel(
            "<html>Contiinuo es un sistema diseñado para facilitar "
            + "la administración y organización de las operaciones "
            + "de un negocio desde una sola plataforma.</html>"
        );

        descripcion.setFont(new Font("Arial", Font.PLAIN, 14));
        descripcion.setForeground(TEXTO);

        JLabel modulos = new JLabel(
            "<html><b>Módulos disponibles</b><br><br>"
            + "• Inicio<br>"
            + "• Inventario<br>"
            + "• Ventas<br>"
            + "• Compras<br>"
            + "• Caja<br>"
            + "• Contabilidad<br>"
            + "• Buscar<br>"
            + "• Cierre del día<br>"
            + "• Administrador<br>"
            + "• Configuración</html>"
        );

        modulos.setFont(new Font("Arial", Font.PLAIN, 14));
        modulos.setForeground(TEXTO);

        JLabel derechos = new JLabel(
            "Contiinuo | Todos los derechos reservados."
        );

        derechos.setFont(new Font("Arial", Font.PLAIN, 12));
        derechos.setForeground(TEXTO_SECUNDARIO);

        tarjeta.add(logo);
        tarjeta.add(Box.createVerticalStrut(15));
        tarjeta.add(nombre);
        tarjeta.add(Box.createVerticalStrut(8));
        tarjeta.add(version);
        tarjeta.add(Box.createVerticalStrut(25));
        tarjeta.add(descripcion);
        tarjeta.add(Box.createVerticalStrut(25));
        tarjeta.add(modulos);
        tarjeta.add(Box.createVerticalStrut(25));
        tarjeta.add(derechos);

        contenido.add(tarjeta);

        panel.add(contenido, BorderLayout.NORTH);

        return panel;
    }

    // ==========================================
    // BUSCADOR DE AYUDA
    // ==========================================

    private void buscarAyuda() {

        String busqueda = campoBuscar.getText()
            .trim()
            .toLowerCase();

        if (busqueda.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Escribe qué necesitas encontrar.",
                "Buscar ayuda",
                JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        if (busqueda.contains("producto")
            || busqueda.contains("inventario")
            || busqueda.contains("stock")) {

            mostrarSeccion("Guias", botonGuias);

            JOptionPane.showMessageDialog(
                this,
                "Encontramos información relacionada con Inventario.",
                "Resultado de búsqueda",
                JOptionPane.INFORMATION_MESSAGE
            );

        } else if (busqueda.contains("venta")
            || busqueda.contains("factura")
            || busqueda.contains("carrito")) {

            mostrarSeccion("Guias", botonGuias);

            JOptionPane.showMessageDialog(
                this,
                "Encontramos información relacionada con Ventas.",
                "Resultado de búsqueda",
                JOptionPane.INFORMATION_MESSAGE
            );

        } else if (busqueda.contains("compra")
            || busqueda.contains("proveedor")) {

            mostrarSeccion("Guias", botonGuias);

            JOptionPane.showMessageDialog(
                this,
                "Encontramos información relacionada con Compras.",
                "Resultado de búsqueda",
                JOptionPane.INFORMATION_MESSAGE
            );

        } else if (busqueda.contains("caja")
            || busqueda.contains("dinero")
            || busqueda.contains("pago")) {

            mostrarSeccion("Guias", botonGuias);

            JOptionPane.showMessageDialog(
                this,
                "Encontramos información relacionada con Caja.",
                "Resultado de búsqueda",
                JOptionPane.INFORMATION_MESSAGE
            );

        } else if (busqueda.contains("error")
            || busqueda.contains("problema")
            || busqueda.contains("falla")) {

            mostrarSeccion("Problemas", botonProblemas);

        } else if (busqueda.contains("usuario")
            || busqueda.contains("empresa")
            || busqueda.contains("administrador")) {

            mostrarSeccion("Guias", botonGuias);

        } else if (busqueda.contains("contraseña")
            || busqueda.contains("contrasena")
            || busqueda.contains("sesión")
            || busqueda.contains("sesion")) {

            mostrarSeccion("Preguntas", botonPreguntas);

        } else {

            JOptionPane.showMessageDialog(
                this,
                "No encontramos resultados exactos.\n"
                + "Prueba con palabras como ventas, productos, "
                + "inventario, caja o usuarios.",
                "Sin resultados",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // ==========================================
    // MÉTODOS DE DISEÑO
    // ==========================================

    private JPanel crearPanelBase() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(FONDO);
        panel.setBorder(new EmptyBorder(30, 35, 30, 35));

        JScrollPane scroll = new JScrollPane(panel);

        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        return panel;
    }

    private JPanel crearContenidoVertical() {

        JPanel contenido = new JPanel();

        contenido.setLayout(new BoxLayout(
            contenido, BoxLayout.Y_AXIS
        ));

        contenido.setBackground(FONDO);

        return contenido;
    }

    private JPanel crearTarjetaBase() {

        JPanel tarjeta = new JPanel();

        tarjeta.setBackground(BLANCO);

        tarjeta.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDE),
            new EmptyBorder(18, 20, 18, 20)
        ));

        tarjeta.setAlignmentX(Component.LEFT_ALIGNMENT);

        return tarjeta;
    }

    private void agregarEncabezadoSeccion(
        JPanel panel,
        String titulo,
        String descripcion
    ) {

        JLabel nombre = new JLabel(titulo);

        nombre.setFont(new Font("Arial", Font.BOLD, 25));
        nombre.setForeground(AZUL_OSCURO);

        JLabel detalle = new JLabel(descripcion);

        detalle.setFont(new Font("Arial", Font.PLAIN, 14));
        detalle.setForeground(TEXTO_SECUNDARIO);

        panel.add(nombre);
        panel.add(Box.createVerticalStrut(8));
        panel.add(detalle);
        panel.add(Box.createVerticalStrut(25));
    }

    private JButton crearBotonAccion(String texto) {

        JButton boton = new JButton(texto);

        boton.setFont(new Font("Arial", Font.BOLD, 12));
        boton.setForeground(AZUL);
        boton.setBackground(AZUL_CLARO);

        boton.setFocusPainted(false);
        boton.setBorder(new EmptyBorder(9, 15, 9, 15));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return boton;
    }
}




