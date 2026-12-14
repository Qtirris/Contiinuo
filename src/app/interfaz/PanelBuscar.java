package interfaz;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.*;

import java.awt.*;
import java.util.ArrayList;

import modelo.*;
import servicio.Tienda;
import servicio.Inventario;

public class PanelBuscar extends JPanel {

    // ==================================================
    // 1. CONEXIÓN CON EL SISTEMA
    // ==================================================

    private final Tienda tienda;
    private final Inventario inventario;


    // ==================================================
    // 2. PALETA DE COLORES
    // ==================================================

    private final Color AZUL_OSCURO = new Color(25, 48, 85);
    private final Color AZUL = new Color(30, 105, 210);
    private final Color AZUL_CLARO = new Color(235, 243, 255);

    private final Color FONDO = new Color(245, 247, 251);
    private final Color BLANCO = Color.WHITE;

    private final Color TEXTO = new Color(45, 55, 75);
    private final Color GRIS = new Color(125, 135, 150);

    private final Color VERDE = new Color(32, 155, 105);
    private final Color VERDE_CLARO = new Color(230, 247, 239);

    private final Color NARANJA = new Color(220, 145, 35);
    private final Color NARANJA_CLARO = new Color(255, 246, 230);

    private final Color ROJO = new Color(205, 70, 70);
    private final Color ROJO_CLARO = new Color(255, 237, 237);

    private final Color BORDE = new Color(230, 234, 241);


    // ==================================================
    // 3. COMPONENTES GENERALES
    // ==================================================

    private JLabel etiquetaProductos;
    private JLabel etiquetaStockBajo;
    private JLabel etiquetaAgotados;
    private JLabel etiquetaFacturas;


    // ==================================================
    // 4. COMPONENTES DE PRODUCTOS
    // ==================================================

    private JTextField campoBuscarProducto;

    private JComboBox<String> filtroCategoria;
    private JComboBox<String> filtroStock;

    private JTable tablaProductos;
    private DefaultTableModel modeloProductos;

    private JTextArea areaDetalles;

    private JLabel etiquetaResultados;


    // ==================================================
    // 5. COMPONENTES DE FACTURAS
    // ==================================================

    private JTextField campoBuscarFactura;

    private JComboBox<String> filtroMedioPago;

    private JTable tablaFacturas;
    private DefaultTableModel modeloFacturas;

    private JTextArea areaDetalleFactura;

    private JLabel etiquetaResultadosFacturas;


    // ==================================================
    // 6. CONSTRUCTOR
    // ==================================================

    public PanelBuscar(Tienda tienda) {

        this.tienda = tienda;
        this.inventario = tienda.getInventario();

        setLayout(new BorderLayout());
        setBackground(FONDO);

        construirInterfaz();

        actualizarBusquedas();

        activarEventos();
    }


    // ==================================================
    // 7. CONSTRUIR INTERFAZ
    // ==================================================

    private void construirInterfaz() {

        JPanel contenido = new JPanel();

        contenido.setLayout(
            new BoxLayout(contenido, BoxLayout.Y_AXIS)
        );

        contenido.setBackground(FONDO);

        contenido.setBorder(
            new EmptyBorder(25, 30, 30, 30)
        );


        contenido.add(crearEncabezado());

        contenido.add(Box.createVerticalStrut(22));

        contenido.add(crearIndicadores());

        contenido.add(Box.createVerticalStrut(22));

        contenido.add(crearPanelPrincipal());


        JScrollPane scroll = new JScrollPane(contenido);

        scroll.setBorder(null);

        scroll.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scroll.getVerticalScrollBar().setUnitIncrement(16);

        scroll.getViewport().setBackground(FONDO);

        add(scroll, BorderLayout.CENTER);
    }


    // ==================================================
    // 8. ENCABEZADO
    // ==================================================

    private JPanel crearEncabezado() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setOpaque(false);

        panel.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 75)
        );


        JPanel textos = new JPanel();

        textos.setLayout(
            new BoxLayout(textos, BoxLayout.Y_AXIS)
        );

        textos.setOpaque(false);


        JLabel titulo = new JLabel("Centro de consultas");

        titulo.setFont(
            new Font("Arial", Font.BOLD, 27)
        );

        titulo.setForeground(AZUL_OSCURO);


        JLabel subtitulo = new JLabel(
            "Consulta productos, historial de ventas e información de clientes."
        );

        subtitulo.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );

        subtitulo.setForeground(GRIS);


        textos.add(titulo);
        textos.add(Box.createVerticalStrut(7));
        textos.add(subtitulo);


        JButton botonActualizar = crearBoton(
            "⟳  Actualizar información",
            AZUL,
            BLANCO
        );

        botonActualizar.addActionListener(
            e -> actualizarBusquedas()
        );


        panel.add(textos, BorderLayout.WEST);
        panel.add(botonActualizar, BorderLayout.EAST);

        return panel;
    }


    // ==================================================
    // 9. INDICADORES SUPERIORES
    // ==================================================

    private JPanel crearIndicadores() {

        JPanel panel = new JPanel(
            new GridLayout(1, 4, 15, 0)
        );

        panel.setOpaque(false);

        panel.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 105)
        );


        panel.add(
            crearTarjetaIndicador(
                "Productos registrados",
                "0",
                "Inventario actual",
                AZUL,
                "▣",
                1
            )
        );


        panel.add(
            crearTarjetaIndicador(
                "Stock bajo",
                "0",
                "Productos por reponer",
                NARANJA,
                "!",
                2
            )
        );


        panel.add(
            crearTarjetaIndicador(
                "Agotados",
                "0",
                "Sin existencias",
                ROJO,
                "×",
                3
            )
        );


        panel.add(
            crearTarjetaIndicador(
                "Facturas registradas",
                "0",
                "Historial de ventas",
                VERDE,
                "▤",
                4
            )
        );


        return panel;
    }


    // ==================================================
    // 10. CREAR TARJETA DE INDICADOR
    // ==================================================

    private JPanel crearTarjetaIndicador(
            String titulo,
            String valor,
            String descripcion,
            Color color,
            String simbolo,
            int tipo) {

        JPanel tarjeta = new JPanel(
            new BorderLayout(10, 5)
        );

        tarjeta.setBackground(BLANCO);

        tarjeta.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE),
                new EmptyBorder(13, 15, 13, 15)
            )
        );


        JPanel superior = new JPanel(new BorderLayout());

        superior.setOpaque(false);


        JLabel etiquetaTitulo = new JLabel(titulo);

        etiquetaTitulo.setFont(
            new Font("Arial", Font.PLAIN, 12)
        );

        etiquetaTitulo.setForeground(GRIS);


        JLabel icono = new JLabel(simbolo);

        icono.setHorizontalAlignment(
            SwingConstants.CENTER
        );

        icono.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        icono.setForeground(color);

        icono.setOpaque(true);

        icono.setBackground(
            new Color(
                color.getRed(),
                color.getGreen(),
                color.getBlue(),
                20
            )
        );

        icono.setPreferredSize(
            new Dimension(32, 32)
        );


        superior.add(etiquetaTitulo, BorderLayout.WEST);
        superior.add(icono, BorderLayout.EAST);


        JLabel etiquetaValor = new JLabel(valor);

        etiquetaValor.setFont(
            new Font("Arial", Font.BOLD, 23)
        );

        etiquetaValor.setForeground(AZUL_OSCURO);


        JLabel etiquetaDescripcion = new JLabel(descripcion);

        etiquetaDescripcion.setFont(
            new Font("Arial", Font.PLAIN, 11)
        );

        etiquetaDescripcion.setForeground(GRIS);
        etiquetaDescripcion.setAlignmentX(Component.LEFT_ALIGNMENT); 



        tarjeta.add(superior, BorderLayout.NORTH);
        tarjeta.add(etiquetaValor, BorderLayout.CENTER);
        tarjeta.add(etiquetaDescripcion, BorderLayout.SOUTH);


        switch (tipo) {

            case 1:
                etiquetaProductos = etiquetaValor;
                break;

            case 2:
                etiquetaStockBajo = etiquetaValor;
                break;

            case 3:
                etiquetaAgotados = etiquetaValor;
                break;

            case 4:
                etiquetaFacturas = etiquetaValor;
                break;
        }


        return tarjeta;
    }


    // ==================================================
    // 11. PANEL PRINCIPAL CON PESTAÑAS
    // ==================================================

    private JPanel crearPanelPrincipal() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(BLANCO);

        panel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE),
                new EmptyBorder(12, 15, 15, 15)
            )
        );


        JTabbedPane pestanas = new JTabbedPane();

        pestanas.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        pestanas.setForeground(AZUL_OSCURO);


        pestanas.addTab(
            "  Inventario  ",
            crearPestanaProductos()
        );


        pestanas.addTab(
            "  Facturas y clientes  ",
            crearPestanaFacturas()
        );


        panel.add(pestanas, BorderLayout.CENTER);

        return panel;
    }

        // ==================================================
    // 12. PESTAÑA DE PRODUCTOS
    // ==================================================

    private JPanel crearPestanaProductos() {

        JPanel panel = new JPanel(
            new BorderLayout(15, 15)
        );

        panel.setBackground(BLANCO);

        panel.setBorder(
            new EmptyBorder(18, 8, 8, 8)
        );


        JPanel superior = new JPanel();

        superior.setLayout(
            new BoxLayout(superior, BoxLayout.Y_AXIS)
        );

        superior.setOpaque(false);


        JLabel titulo = new JLabel(
            "Consulta de inventario"
        );

        titulo.setFont(
            new Font("Arial", Font.BOLD, 19)
        );

        titulo.setForeground(AZUL_OSCURO);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel descripcion = new JLabel(
            "Localiza productos y consulta sus características, existencias y valores."
        );

        descripcion.setFont(
            new Font("Arial", Font.PLAIN, 12)
        );

        descripcion.setForeground(GRIS);


        superior.add(titulo);
        superior.add(Box.createVerticalStrut(5));
        superior.add(descripcion);
        superior.add(Box.createVerticalStrut(18));


        JPanel filtros = new JPanel(
            new GridBagLayout()
        );

        filtros.setOpaque(false);
        filtros.setAlignmentX(Component.LEFT_ALIGNMENT);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(0, 0, 0, 10);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridy = 0;


        campoBuscarProducto = new JTextField();

        campoBuscarProducto.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );

        campoBuscarProducto.setPreferredSize(
            new Dimension(250, 39)
        );

        campoBuscarProducto.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE),
                new EmptyBorder(8, 12, 8, 12)
            )
        );


        gbc.gridx = 0;
        gbc.weightx = 1;

        filtros.add(campoBuscarProducto, gbc);


        filtroCategoria = new JComboBox<>(
            new String[]{
                "Todas las categorías",
                "Consola",
                "Sonido",
                "Varios"
            }
        );

        configurarCombo(filtroCategoria);

        gbc.gridx = 1;
        gbc.weightx = 0;

        filtros.add(filtroCategoria, gbc);


        filtroStock = new JComboBox<>(
            new String[]{
                "Todos los estados",
                "Disponible",
                "Stock bajo",
                "Agotado"
            }
        );

        configurarCombo(filtroStock);

        gbc.gridx = 2;

        filtros.add(filtroStock, gbc);


        superior.add(filtros);

        panel.add(superior, BorderLayout.NORTH);


        panel.add(
            crearContenidoProductos(),
            BorderLayout.CENTER
        );


        return panel;
    }


    // ==================================================
    // 13. CONFIGURACIÓN DE COMPONENTES
    // ==================================================

    private void configurarCombo(JComboBox<String> combo) {

        combo.setFont(
            new Font("Arial", Font.PLAIN, 12)
        );

        combo.setBackground(BLANCO);

        combo.setForeground(TEXTO);

        combo.setPreferredSize(
            new Dimension(155, 39)
        );

        combo.setBorder(
            BorderFactory.createLineBorder(BORDE)
        );
    }


    private JButton crearBoton(
            String texto,
            Color fondo,
            Color colorTexto) {

        JButton boton = new JButton(texto);

        boton.setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        boton.setForeground(colorTexto);

        boton.setBackground(fondo);

        boton.setFocusPainted(false);

        boton.setBorder(
            new EmptyBorder(11, 17, 11, 17)
        );

        boton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return boton;
    }


    // ==================================================
    // 14. CONTENIDO DE LA PESTAÑA DE PRODUCTOS
    // ==================================================

    private JPanel crearContenidoProductos() {

        JPanel panel = new JPanel(
            new BorderLayout(15, 0)
        );

        panel.setBackground(BLANCO);


        String[] columnas = {
            "ID",
            "Producto",
            "Categoría",
            "Ubicación",
            "Precio mínimo",
            "Stock",
            "Estado"
        };


        modeloProductos = new DefaultTableModel(
            columnas,
            0
        ) {

            @Override
            public boolean isCellEditable(
                    int fila,
                    int columna) {

                return false;
            }
        };


        tablaProductos = new JTable(modeloProductos);

        configurarTabla(tablaProductos);


        tablaProductos.getColumnModel()
            .getColumn(0).setPreferredWidth(45);

        tablaProductos.getColumnModel()
            .getColumn(1).setPreferredWidth(145);

        tablaProductos.getColumnModel()
            .getColumn(2).setPreferredWidth(85);

        tablaProductos.getColumnModel()
            .getColumn(3).setPreferredWidth(100);

        tablaProductos.getColumnModel()
            .getColumn(4).setPreferredWidth(110);

        tablaProductos.getColumnModel()
            .getColumn(5).setPreferredWidth(55);

        tablaProductos.getColumnModel()
            .getColumn(6).setPreferredWidth(95);


        tablaProductos.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );


        tablaProductos.getColumnModel()
            .getColumn(6)
            .setCellRenderer(new RenderizadorEstado());


        JScrollPane scrollTabla = new JScrollPane(
            tablaProductos
        );

        scrollTabla.setBorder(
            BorderFactory.createLineBorder(BORDE)
        );

        scrollTabla.getViewport().setBackground(BLANCO);


        // PANEL LATERAL DE DETALLES

        JPanel detalle = new JPanel(
            new BorderLayout(0, 12)
        );

        detalle.setPreferredSize(
            new Dimension(245, 0)
        );

        detalle.setBackground(FONDO);

        detalle.setBorder(
            new EmptyBorder(12, 12, 12, 12)
        );


        JLabel tituloDetalle = new JLabel(
            "Información del producto"
        );

        tituloDetalle.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        tituloDetalle.setForeground(AZUL_OSCURO);


        areaDetalles = new JTextArea(
            "Selecciona un producto de la tabla para consultar su información."
        );

        areaDetalles.setFont(
            new Font("Arial", Font.PLAIN, 12)
        );

        areaDetalles.setForeground(TEXTO);

        areaDetalles.setBackground(FONDO);

        areaDetalles.setLineWrap(true);

        areaDetalles.setWrapStyleWord(true);

        areaDetalles.setEditable(false);

        areaDetalles.setBorder(
            new EmptyBorder(8, 2, 8, 2)
        );


        JScrollPane scrollDetalle = new JScrollPane(
            areaDetalles
        );

        scrollDetalle.setBorder(null);

        scrollDetalle.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scrollDetalle.getViewport().setBackground(FONDO);


        detalle.add(tituloDetalle, BorderLayout.NORTH);

        detalle.add(scrollDetalle, BorderLayout.CENTER);


        panel.add(scrollTabla, BorderLayout.CENTER);

        panel.add(detalle, BorderLayout.EAST);


        tablaProductos.getSelectionModel()
            .addListSelectionListener(e -> {

                if (!e.getValueIsAdjusting()) {

                    actualizarDetalleProducto();
                }
            });


        return panel;
    }


    // ==================================================
    // 15. PESTAÑA DE FACTURAS
    // ==================================================

    private JPanel crearPestanaFacturas() {

        JPanel panel = new JPanel(
            new BorderLayout(15, 15)
        );

        panel.setBackground(BLANCO);

        panel.setBorder(
            new EmptyBorder(18, 8, 8, 8)
        );


        // ENCABEZADO

        JPanel superior = new JPanel();

        superior.setLayout(
            new BoxLayout(superior, BoxLayout.Y_AXIS)
        );

        superior.setOpaque(false);


        JLabel titulo = new JLabel(
            "Historial de facturación"
        );

        titulo.setFont(
            new Font("Arial", Font.BOLD, 19)
        );

        titulo.setForeground(AZUL_OSCURO);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);


        JLabel descripcion = new JLabel(
            "Consulta las ventas realizadas y la información de cada cliente."
        );

        descripcion.setFont(
            new Font("Arial", Font.PLAIN, 12)
        );

        descripcion.setForeground(GRIS);
        descripcion.setAlignmentX(Component.LEFT_ALIGNMENT);


        superior.add(titulo);

        superior.add(Box.createVerticalStrut(5));

        superior.add(descripcion);

        superior.add(Box.createVerticalStrut(18));


        // FILTROS

        JPanel filtros = new JPanel(
            new GridBagLayout()
        );

        filtros.setOpaque(false);
        filtros.setAlignmentX(Component.LEFT_ALIGNMENT);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(0, 0, 0, 10);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridy = 0;


        campoBuscarFactura = new JTextField();

        campoBuscarFactura.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );

        campoBuscarFactura.setPreferredSize(
            new Dimension(250, 39)
        );

        campoBuscarFactura.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE),
                new EmptyBorder(8, 12, 8, 12)
            )
        );


        gbc.gridx = 0;

        gbc.weightx = 1;

        filtros.add(campoBuscarFactura, gbc);


        filtroMedioPago = new JComboBox<>(
            new String[]{
                "Todos los medios",
                "Efectivo",
                "Transferencia",
                "Otros"
            }
        );

        configurarCombo(filtroMedioPago);


        gbc.gridx = 1;

        gbc.weightx = 0;

        filtros.add(filtroMedioPago, gbc);


        superior.add(filtros);

        panel.add(superior, BorderLayout.NORTH);

                // TABLA DE FACTURAS

        String[] columnas = {
            "N.º",
            "Cliente",
            "Teléfono",
            "Productos",
            "Total",
            "Ganancia",
            "Medio de pago"
        };


        modeloFacturas = new DefaultTableModel(
            columnas,
            0
        ) {

            @Override
            public boolean isCellEditable(
                    int fila,
                    int columna) {

                return false;
            }
        };


        tablaFacturas = new JTable(modeloFacturas);

        configurarTabla(tablaFacturas);


        tablaFacturas.getColumnModel()
            .getColumn(0).setPreferredWidth(45);

        tablaFacturas.getColumnModel()
            .getColumn(1).setPreferredWidth(145);

        tablaFacturas.getColumnModel()
            .getColumn(2).setPreferredWidth(100);

        tablaFacturas.getColumnModel()
            .getColumn(3).setPreferredWidth(75);

        tablaFacturas.getColumnModel()
            .getColumn(4).setPreferredWidth(110);

        tablaFacturas.getColumnModel()
            .getColumn(5).setPreferredWidth(110);

        tablaFacturas.getColumnModel()
            .getColumn(6).setPreferredWidth(115);


        tablaFacturas.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );


        JScrollPane scrollTabla = new JScrollPane(
            tablaFacturas
        );

        scrollTabla.setBorder(
            BorderFactory.createLineBorder(BORDE)
        );


        // PANEL DE DETALLE DE FACTURA

        JPanel detalle = new JPanel(
            new BorderLayout(0, 12)
        );

        detalle.setPreferredSize(
            new Dimension(245, 0)
        );

        detalle.setBackground(FONDO);

        detalle.setBorder(
            new EmptyBorder(12, 12, 12, 12)
        );


        JLabel tituloDetalle = new JLabel(
            "Detalle de la factura"
        );

        tituloDetalle.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        tituloDetalle.setForeground(AZUL_OSCURO);


        areaDetalleFactura = new JTextArea(
            "Selecciona una factura para consultar sus detalles."
        );

        areaDetalleFactura.setFont(
            new Font("Arial", Font.PLAIN, 12)
        );

        areaDetalleFactura.setForeground(TEXTO);

        areaDetalleFactura.setBackground(FONDO);

        areaDetalleFactura.setLineWrap(true);

        areaDetalleFactura.setWrapStyleWord(true);

        areaDetalleFactura.setEditable(false);

        areaDetalleFactura.setBorder(
            new EmptyBorder(8, 2, 8, 2)
        );


        JScrollPane scrollDetalle = new JScrollPane(
            areaDetalleFactura
        );

        scrollDetalle.setBorder(null);

        scrollDetalle.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );


        detalle.add(
            tituloDetalle,
            BorderLayout.NORTH
        );

        detalle.add(
            scrollDetalle,
            BorderLayout.CENTER
        );


        // DISTRIBUCIÓN

        JPanel centro = new JPanel(
            new BorderLayout(15, 0)
        );

        centro.setOpaque(false);

        centro.add(
            scrollTabla,
            BorderLayout.CENTER
        );

        centro.add(
            detalle,
            BorderLayout.EAST
        );


        panel.add(
            centro,
            BorderLayout.CENTER
        );


        // SELECCIÓN DE FACTURA

        tablaFacturas.getSelectionModel()
            .addListSelectionListener(e -> {

                if (!e.getValueIsAdjusting()) {

                    actualizarDetalleFactura();
                }
            });


        return panel;
    }


    // ==================================================
    // 16. CONFIGURACIÓN PROFESIONAL DE TABLAS
    // ==================================================

    private void configurarTabla(JTable tabla) {

        tabla.setFont(
            new Font("Arial", Font.PLAIN, 12)
        );

        tabla.setForeground(TEXTO);

        tabla.setBackground(BLANCO);

        tabla.setRowHeight(35);

        tabla.setShowVerticalLines(false);

        tabla.setShowHorizontalLines(true);

        tabla.setGridColor(BORDE);

        tabla.setSelectionBackground(AZUL_CLARO);

        tabla.setSelectionForeground(AZUL_OSCURO);

        tabla.setIntercellSpacing(
            new Dimension(0, 1)
        );


        tabla.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        tabla.getTableHeader().setForeground(AZUL_OSCURO);

        tabla.getTableHeader().setBackground(
            new Color(240, 244, 250)
        );

        tabla.getTableHeader().setPreferredSize(
            new Dimension(0, 39)
        );

        tabla.getTableHeader().setReorderingAllowed(false);
    }


    // ==================================================
    // 17. RENDERIZADOR DE ESTADOS
    // ==================================================

    private class RenderizadorEstado extends JLabel
            implements javax.swing.table.TableCellRenderer {

        public RenderizadorEstado() {

            setOpaque(true);

            setHorizontalAlignment(
                SwingConstants.CENTER
            );

            setFont(
                new Font("Arial", Font.BOLD, 11)
            );

            setBorder(
                new EmptyBorder(5, 5, 5, 5)
            );
        }


        @Override
        public Component getTableCellRendererComponent(
                JTable tabla,
                Object valor,
                boolean seleccionado,
                boolean tieneFoco,
                int fila,
                int columna) {

            String estado = String.valueOf(valor);

            setText(estado);


            if (seleccionado) {

                setBackground(AZUL_CLARO);

                setForeground(AZUL_OSCURO);

            } else {

                switch (estado) {

                    case "Disponible":

                        setBackground(VERDE_CLARO);

                        setForeground(VERDE);

                        break;


                    case "Stock bajo":

                        setBackground(NARANJA_CLARO);

                        setForeground(NARANJA);

                        break;


                    case "Agotado":

                        setBackground(ROJO_CLARO);

                        setForeground(ROJO);

                        break;


                    default:

                        setBackground(BLANCO);

                        setForeground(TEXTO);
                }
            }

            return this;
        }
    }


    // ==================================================
    // 18. DETALLES DEL PRODUCTO SELECCIONADO
    // ==================================================

    private void actualizarDetalleProducto() {

        if (tablaProductos == null || areaDetalles == null) {
            return;
        }


        int fila = tablaProductos.getSelectedRow();

        if (fila < 0) {

            areaDetalles.setText(
                "Selecciona un producto de la tabla para consultar su información."
            );

            return;
        }


        int filaModelo = tablaProductos.convertRowIndexToModel(fila);


        int id = Integer.parseInt(
            modeloProductos.getValueAt(filaModelo, 0).toString()
        );


        try {

            Producto producto = inventario.buscarPorId(id);

            StringBuilder texto = new StringBuilder();


            texto.append("INFORMACIÓN GENERAL\n\n");

            texto.append("Código: ")
                .append(producto.getID())
                .append("\n\n");

            texto.append("Nombre: ")
                .append(producto.getNombre())
                .append("\n\n");

            texto.append("Categoría: ")
                .append(producto.getCategoria())
                .append("\n\n");

            texto.append("Ubicación: ")
                .append(producto.getUbicacion())
                .append("\n\n");


            texto.append("-------------------------\n\n");

            texto.append("INVENTARIO\n\n");

            texto.append("Stock actual: ")
                .append(producto.getStock())
                .append("\n\n");

            texto.append("Stock mínimo: ")
                .append(producto.getStockMinimo())
                .append("\n\n");

            texto.append("Unidades vendidas: ")
                .append(producto.getStockVendido())
                .append("\n\n");

            texto.append("Garantía: ")
                .append(producto.getGarantia())
                .append("\n\n");


            texto.append("-------------------------\n\n");

            texto.append("INFORMACIÓN FINANCIERA\n\n");

            texto.append("Costo de compra: $")
                .append(producto.getCostoCompra())
                .append("\n\n");

            texto.append("Ganancia mínima: $")
                .append(producto.getGananciaMinima())
                .append("\n\n");

            texto.append("Precio mínimo: $")
                .append(producto.getPrecioMinimo())
                .append("\n\n");

            texto.append("Ganancia acumulada: $")
                .append(producto.getGananciaAcumulada())
                .append("\n\n");


            texto.append("-------------------------\n\n");

            texto.append("CARACTERÍSTICAS\n\n");

            texto.append(producto.detalle());


            areaDetalles.setText(
                texto.toString()
            );

            areaDetalles.setCaretPosition(0);


        } catch (Exception ex) {

            areaDetalles.setText(
                "No fue posible consultar la información del producto."
            );
        }
    }


    // ==================================================
    // 19. DETALLES DE LA FACTURA SELECCIONADA
    // ==================================================

    private void actualizarDetalleFactura() {

        if (tablaFacturas == null || areaDetalleFactura == null) {
            return;
        }


        int fila = tablaFacturas.getSelectedRow();

        if (fila < 0) {

            areaDetalleFactura.setText(
                "Selecciona una factura para consultar sus detalles."
            );

            return;
        }


        int filaModelo = tablaFacturas.convertRowIndexToModel(fila);


        int posicion = Integer.parseInt(
            modeloFacturas.getValueAt(filaModelo, 0).toString()
        );


        try {

            ArrayList<Factura> facturas = Factura.getRegistro();


            if (posicion < 1 || posicion > facturas.size()) {

                areaDetalleFactura.setText(
                    "La factura seleccionada ya no está disponible."
                );

                return;
            }


            Factura factura = facturas.get(posicion - 1);

            StringBuilder texto = new StringBuilder();


            texto.append("INFORMACIÓN DEL CLIENTE\n\n");

            texto.append("Cliente: ")
                .append(factura.getNombreCliente())
                .append("\n\n");

            texto.append("Teléfono: ")
                .append(factura.getTelefono())
                .append("\n\n");


            texto.append("-------------------------\n\n");

            texto.append("RESUMEN DE VENTA\n\n");

            texto.append("Número de productos: ")
                .append(factura.getNumero())
                .append("\n\n");

            texto.append("Total: $")
                .append(factura.getTotal())
                .append("\n\n");

            texto.append("Ganancia: $")
                .append(factura.getGanancia())
                .append("\n\n");

            texto.append("Medio de pago: ")
                .append(factura.getMedioDePago())
                .append("\n\n");


            texto.append("-------------------------\n\n");

            texto.append("PRODUCTOS FACTURADOS\n\n");

            texto.append(factura.getDetalle());


            areaDetalleFactura.setText(
                texto.toString()
            );

            areaDetalleFactura.setCaretPosition(0);


        } catch (Exception ex) {

            areaDetalleFactura.setText(
                "No fue posible consultar el detalle de esta factura."
            );
        }
    }

        // =========================================================
    // ACTUALIZAR TODAS LAS BUSQUEDAS
    // =========================================================

    private void actualizarBusquedas() {

        actualizarResumen();

        actualizarProductos();

        actualizarFacturas();
    }


    // =========================================================
    // ACTUALIZAR TARJETAS DE RESUMEN
    // =========================================================

    private void actualizarResumen() {

        int totalProductos =
            tienda.getInventario().getCantidadProductos();

        int productosBajos = 0;

        int productosAgotados = 0;


        for (int i = 0; i < totalProductos; i++) {

            Producto producto =
                tienda.getInventario().getProducto(i);

            if (producto == null) {
                continue;
            }

            if (producto.getStock() <= 0) {

                productosAgotados++;

            } else if (
                producto.getStock() <= producto.getStockMinimo()
            ) {

                productosBajos++;
            }
        }


        etiquetaProductos.setText(
            String.valueOf(totalProductos)
        );

        etiquetaStockBajo.setText(
            String.valueOf(productosBajos)
        );

        etiquetaAgotados.setText(
            String.valueOf(productosAgotados)
        );

        etiquetaFacturas.setText(
            String.valueOf(Factura.cantidadRegistros())
        );
    }


    // =========================================================
    // ACTUALIZAR TABLA DE PRODUCTOS
    // =========================================================

    private void actualizarProductos() {

        modeloProductos.setRowCount(0);


        String busqueda = campoBuscarProducto.getText()
            .trim()
            .toLowerCase();


        String categoriaSeleccionada =
            String.valueOf(filtroCategoria.getSelectedItem());


        String stockSeleccionado =
            String.valueOf(filtroStock.getSelectedItem());


        int total =
            tienda.getInventario().getCantidadProductos();


        for (int i = 0; i < total; i++) {

            Producto producto =
                tienda.getInventario().getProducto(i);

            if (producto == null) {
                continue;
            }


            // FILTRO POR NOMBRE O ID

            String nombre = producto.getNombre() == null
                ? ""
                : producto.getNombre().toLowerCase();


            String id = String.valueOf(producto.getID());


            if (!busqueda.isEmpty()
                    && !nombre.contains(busqueda)
                    && !id.contains(busqueda)) {

                continue;
            }


            // FILTRO POR CATEGORÍA

            String categoria =
                String.valueOf(producto.getCategoria());


            if (!categoriaSeleccionada.equalsIgnoreCase(
                    "Todas las categorías")
                    && !categoria.equalsIgnoreCase(
                    categoriaSeleccionada)) {

                continue;
            }


            // FILTRO POR DISPONIBILIDAD

            int stock = producto.getStock();


            if (stockSeleccionado.equalsIgnoreCase("Agotado")
                    && stock > 0) {

                continue;
            }


            if (stockSeleccionado.equalsIgnoreCase("Stock bajo")
                    && (stock <= 0
                    || stock > producto.getStockMinimo())) {

                continue;
            }


            if (stockSeleccionado.equalsIgnoreCase("Disponible")
                    && stock <= producto.getStockMinimo()) {

                continue;
            }


            // DETERMINAR ESTADO

            String estado;


            if (stock <= 0) {

                estado = "Agotado";

            } else if (stock <= producto.getStockMinimo()) {

                estado = "Stock bajo";

            } else {

                estado = "Disponible";
            }


            // AGREGAR PRODUCTO A LA TABLA

            modeloProductos.addRow(new Object[]{

                producto.getID(),

                producto.getNombre(),

                categoria,

                producto.getUbicacion(),

                "$" + producto.getPrecioMinimo(),

                producto.getStock(),

                estado
            });
        }


        if (etiquetaResultados != null) {

            etiquetaResultados.setText(
                modeloProductos.getRowCount()
                + " productos encontrados"
            );
        }


        if (modeloProductos.getRowCount() == 0) {

            actualizarDetalleProducto();
        }
    }


    // =========================================================
    // ACTUALIZAR TABLA DE FACTURAS
    // =========================================================

    private void actualizarFacturas() {

        modeloFacturas.setRowCount(0);


        String busqueda = campoBuscarFactura.getText()
            .trim()
            .toLowerCase();


        String medioSeleccionado =
            String.valueOf(filtroMedioPago.getSelectedItem());


        ArrayList<Factura> facturas =
            Factura.getRegistro();


        if (facturas == null) {
            return;
        }


        for (int i = 0; i < facturas.size(); i++) {

            Factura factura = facturas.get(i);

            if (factura == null) {
                continue;
            }


            // BÚSQUEDA POR CLIENTE O TELÉFONO

            String cliente = factura.getNombreCliente() == null
                ? ""
                : factura.getNombreCliente().toLowerCase();


            String telefono = factura.getTelefono() == null
                ? ""
                : factura.getTelefono().toLowerCase();


            if (!busqueda.isEmpty()
                    && !cliente.contains(busqueda)
                    && !telefono.contains(busqueda)) {

                continue;
            }


            // FILTRO POR MEDIO DE PAGO

            String medio = factura.getMedioDePago() == null
                ? ""
                : factura.getMedioDePago();


            if (medioSeleccionado.equalsIgnoreCase("Efectivo")
                    && !medio.equalsIgnoreCase("Efectivo")) {

                continue;
            }


            if (medioSeleccionado.equalsIgnoreCase("Transferencia")
                    && !medio.equalsIgnoreCase("Transferencia")) {

                continue;
            }


            if (medioSeleccionado.equalsIgnoreCase("Otros")
                    && (medio.equalsIgnoreCase("Efectivo")
                    || medio.equalsIgnoreCase("Transferencia"))) {

                continue;
            }


            // AGREGAR FACTURA A LA TABLA

            modeloFacturas.addRow(new Object[]{

                i + 1,

                factura.getNombreCliente(),

                factura.getTelefono(),

                factura.getNumero(),

                "$" + factura.getTotal(),

                "$" + factura.getGanancia(),

                medio
            });
        }


        if (etiquetaResultadosFacturas != null) {

            etiquetaResultadosFacturas.setText(
                modeloFacturas.getRowCount()
                + " facturas encontradas"
            );
        }


        if (modeloFacturas.getRowCount() == 0) {

            actualizarDetalleFactura();
        }
    }


    // =========================================================
    // EVENTOS Y FILTROS
    // =========================================================

    private void activarEventos() {


        // BÚSQUEDA DE PRODUCTOS EN TIEMPO REAL

        campoBuscarProducto.getDocument().addDocumentListener(
            new javax.swing.event.DocumentListener() {

                @Override
                public void insertUpdate(
                        javax.swing.event.DocumentEvent e) {

                    actualizarProductos();
                }


                @Override
                public void removeUpdate(
                        javax.swing.event.DocumentEvent e) {

                    actualizarProductos();
                }


                @Override
                public void changedUpdate(
                        javax.swing.event.DocumentEvent e) {

                    actualizarProductos();
                }
            }
        );


        // BÚSQUEDA DE FACTURAS EN TIEMPO REAL

        campoBuscarFactura.getDocument().addDocumentListener(
            new javax.swing.event.DocumentListener() {

                @Override
                public void insertUpdate(
                        javax.swing.event.DocumentEvent e) {

                    actualizarFacturas();
                }


                @Override
                public void removeUpdate(
                        javax.swing.event.DocumentEvent e) {

                    actualizarFacturas();
                }


                @Override
                public void changedUpdate(
                        javax.swing.event.DocumentEvent e) {

                    actualizarFacturas();
                }
            }
        );


        // FILTROS DE PRODUCTOS

        filtroCategoria.addActionListener(
            e -> actualizarProductos()
        );

        filtroStock.addActionListener(
            e -> actualizarProductos()
        );


        // FILTRO DE FACTURAS

        filtroMedioPago.addActionListener(
            e -> actualizarFacturas()
        );
    }

}





    



