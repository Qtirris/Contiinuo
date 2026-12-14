package interfaz;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import java.awt.*;
import java.util.regex.Pattern;

import modelo.*;
import servicio.Inventario;
import servicio.Tienda;
import excepciones.ProductoNoEncontradoException;

public class PanelInventario extends JPanel {

    private final Inventario inventario;
    private final Tienda tienda;

    // COLORES
    private final Color AZUL = new Color(30, 105, 210);
    private final Color AZUL_OSCURO = new Color(25, 48, 85);
    private final Color FONDO = new Color(245, 247, 251);
    private final Color TEXTO = new Color(35, 45, 65);
    private final Color VERDE = new Color(35, 150, 95);
    private final Color ROJO = new Color(190, 55, 55);
    private final Color NARANJA = new Color(225, 145, 35);

    // COMPONENTES
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private TableRowSorter<DefaultTableModel> ordenadorTabla;

    private JTextField campoBuscar;

    private JComboBox<String> filtroCategoria;
    private JComboBox<String> filtroEstado;

    private JLabel cantidadProductos;
    private JLabel productosDisponibles;
    private JLabel productosStockBajo;
    private JLabel productosAgotados;

    // CONSTRUCTOR

    public PanelInventario(Inventario inventario) {
        this(inventario, null);
    }

    public PanelInventario(Tienda tienda) {
        this(tienda.getInventario(), tienda);
    }

    private PanelInventario(Inventario inventario, Tienda tienda) {

        this.inventario = inventario;
        this.tienda = tienda;

        setLayout(new BorderLayout(0, 20));
        setBackground(FONDO);

        setBorder(
            new EmptyBorder(30, 35, 30, 35)
        );

        construirPanel();

        actualizarTabla();
    }

    // CONSTRUIR PANEL PRINCIPAL

    private void construirPanel() {

        JPanel parteSuperior = new JPanel();

        parteSuperior.setLayout(
            new BoxLayout(parteSuperior, BoxLayout.Y_AXIS)
        );

        parteSuperior.setBackground(FONDO);

        parteSuperior.add(crearEncabezado());

        parteSuperior.add(
            Box.createVerticalStrut(25)
        );

        parteSuperior.add(crearEstadisticas());

        add(parteSuperior, BorderLayout.NORTH);

        add(crearPanelTabla(), BorderLayout.CENTER);
    }

    // ==========================================
    // ENCABEZADO
    // ==========================================

    private JPanel crearEncabezado() {

        JPanel encabezado = new JPanel(new BorderLayout());

        encabezado.setBackground(FONDO);

        JPanel textos = new JPanel();

        textos.setLayout(
            new BoxLayout(textos, BoxLayout.Y_AXIS)
        );

        textos.setBackground(FONDO);

        JLabel titulo = new JLabel("Inventario");

        titulo.setFont(
            new Font("Arial", Font.BOLD, 30)
        );

        titulo.setForeground(TEXTO);

        JLabel subtitulo = new JLabel(
            "Administra los productos y las existencias de tu negocio."
        );

        subtitulo.setFont(
            new Font("Arial", Font.PLAIN, 14)
        );

        subtitulo.setForeground(Color.GRAY);

        textos.add(titulo);

        textos.add(
            Box.createVerticalStrut(7)
        );

        textos.add(subtitulo);

        JButton registrar = new JButton(
            "+ Registrar producto"
        );

        registrar.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        registrar.setBackground(AZUL);

        registrar.setForeground(Color.WHITE);

        registrar.setFocusPainted(false);

        registrar.setBorder(
            new EmptyBorder(8, 16, 8, 16)
        );

        registrar.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        registrar.addActionListener(
            e -> registrarProducto()
        );

        encabezado.add(textos, BorderLayout.WEST);

        JPanel contenedorBoton = new JPanel(new GridBagLayout());   // nueva linea para centrar el boton
        contenedorBoton.setBackground(FONDO);                       // nuevo linea
        contenedorBoton.add(registrar);

        encabezado.add(contenedorBoton, BorderLayout.EAST);

        return encabezado;
    }

    // ==========================================
    // ESTADÍSTICAS
    // ==========================================

    private JPanel crearEstadisticas() {

        JPanel estadisticas = new JPanel(
            new GridLayout(1, 4, 15, 0)
        );

        estadisticas.setBackground(FONDO);

        cantidadProductos = new JLabel("0");

        productosDisponibles = new JLabel("0");

        productosStockBajo = new JLabel("0");

        productosAgotados = new JLabel("0");

        estadisticas.add(
            crearTarjeta(
                "Productos registrados",
                cantidadProductos,
                AZUL
            )
        );

        estadisticas.add(
            crearTarjeta(
                "Disponibles",
                productosDisponibles,
                VERDE
            )
        );

        estadisticas.add(
            crearTarjeta(
                "Stock bajo",
                productosStockBajo,
                NARANJA
            )
        );

        estadisticas.add(
            crearTarjeta(
                "Agotados",
                productosAgotados,
                ROJO
            )
        );

        estadisticas.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 110)
        );

        estadisticas.setPreferredSize(
            new Dimension(800, 110)
        );

        return estadisticas;
    }

    // CREAR TARJETAS

    private JPanel crearTarjeta(
        String titulo,
        JLabel valor,
        Color color
    ) {

        JPanel tarjeta = new JPanel();

        tarjeta.setLayout(
            new BoxLayout(tarjeta, BoxLayout.Y_AXIS)
        );

        tarjeta.setBackground(Color.WHITE);

        tarjeta.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(225, 230, 238)
                ),
                new EmptyBorder(15, 18, 15, 18)
            )
        );

        JLabel nombre = new JLabel(titulo);

        nombre.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );

        nombre.setForeground(Color.GRAY);

        valor.setFont(
            new Font("Arial", Font.BOLD, 27)
        );

        valor.setForeground(color);

        tarjeta.add(nombre);

        tarjeta.add(
            Box.createVerticalStrut(12)
        );

        tarjeta.add(valor);

        return tarjeta;
    }

        // ==========================================
    // PANEL DE LA TABLA
    // ==========================================

    private JPanel crearPanelTabla() {

        JPanel panel = new JPanel(new BorderLayout(0, 15));

        panel.setBackground(Color.WHITE);

        panel.setBorder(
            new EmptyBorder(20, 20, 20, 20)
        );

        panel.add(
            crearControlesTabla(),
            BorderLayout.NORTH
        );

        panel.add(
            crearTabla(),
            BorderLayout.CENTER
        );

        panel.add(
            crearBotonesAccion(),
            BorderLayout.SOUTH
        );

        return panel;
    }

    // ==========================================
    // BÚSQUEDA Y FILTROS
    // ==========================================

    private JPanel crearControlesTabla() {

        JPanel panel = new JPanel(
            new BorderLayout(10, 12)
        );

        panel.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("Lista de productos");

        titulo.setFont(
            new Font("Arial", Font.BOLD, 19)
        );

        titulo.setForeground(TEXTO);

        panel.add(titulo, BorderLayout.NORTH);

        JPanel controles = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 10, 5)
        );

        controles.setBackground(Color.WHITE);
        controles.setBorder(new EmptyBorder(0, -10, 0, 0)); //nueva linea para alinear a la izquierda el buscador

        campoBuscar = new JTextField(15);

        campoBuscar.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );

        campoBuscar.setToolTipText(
            "Buscar por nombre o ID"
        );

        filtroCategoria = new JComboBox<>(
            new String[]{
                "Todas las categorías",
                "Consola",
                "Sonido",
                "Varios"
            }
        );

        filtroEstado = new JComboBox<>(
            new String[]{
                "Todos los estados",
                "Disponible",
                "Stock bajo",
                "Agotado"
            }
        );

        JButton actualizar = new JButton("Actualizar");

        actualizar.setFocusPainted(false);

        actualizar.addActionListener(
            e -> actualizarTabla()
        );

        controles.add(
            new JLabel("Buscar:")
        );

        controles.add(campoBuscar);

        controles.add(
            new JLabel("Categoría:")
        );

        controles.add(filtroCategoria);

        controles.add(
            new JLabel("Estado:")
        );

        controles.add(filtroEstado);

        controles.add(actualizar);

        panel.add(controles, BorderLayout.CENTER);

        // BÚSQUEDA AUTOMÁTICA

        campoBuscar.getDocument().addDocumentListener(
            new DocumentListener() {

                @Override
                public void insertUpdate(DocumentEvent e) {
                    filtrarTabla();
                }

                @Override
                public void removeUpdate(DocumentEvent e) {
                    filtrarTabla();
                }

                @Override
                public void changedUpdate(DocumentEvent e) {
                    filtrarTabla();
                }
            }
        );

        // FILTROS AUTOMÁTICOS

        filtroCategoria.addActionListener(
            e -> filtrarTabla()
        );

        filtroEstado.addActionListener(
            e -> filtrarTabla()
        );

        return panel;
    }

    // ==========================================
    // CREAR TABLA
    // ==========================================

    private JScrollPane crearTabla() {

        String[] columnas = {
            "ID",
            "Producto",
            "Categoría",
            "Ubicación",
            "Costo",
            "Precio mínimo",
            "Stock",
            "Estado"
        };

        modeloTabla = new DefaultTableModel(
            columnas, 0
        ) {

            @Override
            public boolean isCellEditable(
                int fila,
                int columna
            ) {
                return false;
            }
        };

        tabla = new JTable(modeloTabla);

        tabla.setRowHeight(35);

        tabla.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );

        tabla.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        tabla.setShowVerticalLines(false);

        tabla.setGridColor(
            new Color(235, 238, 243)
        );

        tabla.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        tabla.getTableHeader().setBackground(
            new Color(235, 240, 248)
        );

        tabla.getTableHeader().setForeground(
            AZUL_OSCURO
        );

        tabla.getTableHeader().setReorderingAllowed(false);

        // ORDENAR COLUMNAS

        ordenadorTabla = new TableRowSorter<>(
            modeloTabla
        );

        tabla.setRowSorter(ordenadorTabla);

        // COLORES DE LOS ESTADOS

        tabla.getColumnModel()
            .getColumn(7)
            .setCellRenderer(new DefaultTableCellRenderer() {

                @Override
                public Component getTableCellRendererComponent(
                    JTable table,
                    Object value,
                    boolean seleccionado,
                    boolean tieneFoco,
                    int fila,
                    int columna
                ) {

                    Component componente =
                        super.getTableCellRendererComponent(
                            table,
                            value,
                            seleccionado,
                            tieneFoco,
                            fila,
                            columna
                        );

                    setHorizontalAlignment(
                        SwingConstants.CENTER
                    );

                    if (!seleccionado) {

                        if ("Disponible".equals(value)) {

                            setForeground(VERDE);

                        } else if ("Stock bajo".equals(value)) {

                            setForeground(NARANJA);

                        } else if ("Agotado".equals(value)) {

                            setForeground(ROJO);

                        } else {

                            setForeground(TEXTO);
                        }

                    } else {

                        setForeground(Color.WHITE);
                    }

                    setFont(
                        new Font("Arial", Font.BOLD, 12)
                    );

                    return componente;
                }
            });

        // DOBLE CLIC PARA VER DETALLES

        tabla.addMouseListener(
            new java.awt.event.MouseAdapter() {

                @Override
                public void mouseClicked(
                    java.awt.event.MouseEvent e
                ) {

                    if (e.getClickCount() == 2) {
                        verDetalles();
                    }
                }
            }
        );

        return new JScrollPane(tabla);
    }

    // ==========================================
    // BOTONES DE ACCIÓN
    // ==========================================

    private JPanel crearBotonesAccion() {

        JPanel panel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 10, 5)
        );

        panel.setBackground(Color.WHITE);

        JButton detalles = new JButton("Ver detalles");

        JButton eliminar = new JButton("Eliminar producto");

        detalles.setFocusPainted(false);

        eliminar.setFocusPainted(false);

        eliminar.setBackground(ROJO);

        eliminar.setForeground(Color.WHITE);

        detalles.addActionListener(
            e -> verDetalles()
        );

        eliminar.addActionListener(
            e -> eliminarProducto()
        );

        panel.add(detalles);

        panel.add(eliminar);

        return panel;
    }

    // ==========================================
    // ACTUALIZAR TABLA Y ESTADÍSTICAS
    // ==========================================

    public void actualizarTabla() {

        if (modeloTabla == null) {
            return;
        }

        int disponibles = 0;
        int stockBajo = 0;
        int agotados = 0;

        for (
            int i = 0;
            i < inventario.getCantidadProductos();
            i++
        ) {

            Producto producto = inventario.getProducto(i);

            if (producto == null) {
                continue;
            }

            if (producto.getStock() <= 0) {

                agotados++;

            } else if (
                producto.getStock() <= producto.getStockMinimo()
            ) {

                stockBajo++;

            } else {

                disponibles++;
            }
        }

        cantidadProductos.setText(
            String.valueOf(inventario.getCantidadProductos())
        );

        productosDisponibles.setText(
            String.valueOf(disponibles)
        );

        productosStockBajo.setText(
            String.valueOf(stockBajo)
        );

        productosAgotados.setText(
            String.valueOf(agotados)
        );

        filtrarTabla();
    }

    // ==========================================
    // CARGAR PRODUCTOS EN LA TABLA
    // ==========================================

    private void filtrarTabla() {

        if (modeloTabla == null) {
            return;
        }

        modeloTabla.setRowCount(0);

        String busqueda = campoBuscar.getText()
            .trim()
            .toLowerCase();

        String categoriaSeleccionada =
            filtroCategoria.getSelectedItem().toString();

        String estadoSeleccionado =
            filtroEstado.getSelectedItem().toString();

        for (
            int i = 0;
            i < inventario.getCantidadProductos();
            i++
        ) {

            Producto producto = inventario.getProducto(i);

            if (producto == null) {
                continue;
            }

            String nombre = producto.getNombre().toLowerCase();

            String id = String.valueOf(producto.getID());

            String categoria = producto.getCategoria();

            String estado = obtenerEstado(producto);

            // FILTRO POR NOMBRE O ID

            if (
                !nombre.contains(busqueda)
                && !id.contains(busqueda)
            ) {
                continue;
            }

            // FILTRO POR CATEGORÍA

            if (
                !categoriaSeleccionada.equals("Todas las categorías")
                && !categoria.equalsIgnoreCase(categoriaSeleccionada)
            ) {
                continue;
            }

            // FILTRO POR ESTADO

            if (
                !estadoSeleccionado.equals("Todos los estados")
                && !estado.equals(estadoSeleccionado)
            ) {
                continue;
            }

            Object[] fila = {

                producto.getID(),

                producto.getNombre(),

                producto.getCategoria(),

                producto.getUbicacion(),

                producto.getCostoCompra(),

                producto.getPrecioMinimo(),

                producto.getStock(),

                estado
            };

            modeloTabla.addRow(fila);
        }
    }

    // ==========================================
    // OBTENER ESTADO DEL PRODUCTO
    // ==========================================

    private String obtenerEstado(Producto producto) {

        if (producto.getStock() <= 0) {

            return "Agotado";

        } else if (
            producto.getStock() <= producto.getStockMinimo()
        ) {

            return "Stock bajo";

        } else {

            return "Disponible";
        }
    }

        // ==========================================
    // VER DETALLES DEL PRODUCTO
    // ==========================================

    private void verDetalles() {

        int filaSeleccionada = tabla.getSelectedRow();

        if (filaSeleccionada == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Selecciona un producto de la tabla.",
                "Producto no seleccionado",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int filaModelo = tabla.convertRowIndexToModel(
            filaSeleccionada
        );

        int id = Integer.parseInt(
            modeloTabla.getValueAt(filaModelo, 0).toString()
        );

        try {

            Producto producto = inventario.buscarPorId(id);

            mostrarDetallesProducto(producto);

        } catch (ProductoNoEncontradoException e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Producto no encontrado",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // MOSTRAR INFORMACIÓN

    private void mostrarDetallesProducto(Producto producto) {

        String informacion =
            "INFORMACIÓN GENERAL\n\n"
            + "ID: " + producto.getID() + "\n"
            + "Nombre: " + producto.getNombre() + "\n"
            + "Categoría: " + producto.getCategoria() + "\n"
            + "Ubicación: " + producto.getUbicacion() + "\n"
            + "Costo de compra: $ " + producto.getCostoCompra() + "\n"
            + "Ganancia mínima: $ " + producto.getGananciaMinima() + "\n"
            + "Precio mínimo: $ " + producto.getPrecioMinimo() + "\n"
            + "Stock actual: " + producto.getStock() + "\n"
            + "Stock mínimo: " + producto.getStockMinimo() + "\n"
            + "Garantía: " + producto.getGarantia() + " meses\n"
            + "Estado: " + obtenerEstado(producto)
            + "\n\n"
            + "CARACTERÍSTICAS ESPECÍFICAS\n\n"
            + producto.detalle();

        JTextArea areaTexto = new JTextArea(informacion);

        areaTexto.setFont(
            new Font("Arial", Font.PLAIN, 14)
        );

        areaTexto.setEditable(false);

        areaTexto.setBackground(Color.WHITE);

        areaTexto.setBorder(
            new EmptyBorder(15, 15, 15, 15)
        );

        areaTexto.setCaretPosition(0);

        JScrollPane scroll = new JScrollPane(areaTexto);

        scroll.setPreferredSize(
            new Dimension(430, 430)
        );

        JOptionPane.showMessageDialog(
            this,
            scroll,
            "Detalles del producto",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ==========================================
    // ELIMINAR PRODUCTO
    // ==========================================

    private void eliminarProducto() {

        int filaSeleccionada = tabla.getSelectedRow();

        if (filaSeleccionada == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Selecciona un producto de la tabla.",
                "Producto no seleccionado",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int filaModelo = tabla.convertRowIndexToModel(
            filaSeleccionada
        );

        int id = Integer.parseInt(
            modeloTabla.getValueAt(filaModelo, 0).toString()
        );

        String nombre = modeloTabla.getValueAt(
            filaModelo, 1
        ).toString();

        int confirmacion = JOptionPane.showConfirmDialog(
            this,
            "¿Estás seguro de eliminar el producto:\n"
            + nombre + "?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            boolean eliminado = inventario.retirarProducto(id);

            if (eliminado) {

                if (tienda != null) {
                    tienda.guardarProductos();
                }

                JOptionPane.showMessageDialog(
                    this,
                    "Producto eliminado correctamente.",
                    "Eliminación exitosa",
                    JOptionPane.INFORMATION_MESSAGE
                );

                actualizarTabla();
            }

        } catch (ProductoNoEncontradoException e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "No se pudo eliminar",
                JOptionPane.ERROR_MESSAGE
            );

            actualizarTabla();
        }
    }

    // ==========================================
    // REGISTRAR PRODUCTO
    // ==========================================

    public void registrarProducto() {

        // COMPROBAR SI EL INVENTARIO ESTÁ LLENO

        if (inventario.estaLleno()) {

            JOptionPane.showMessageDialog(
                this,
                "El inventario alcanzó su límite de 10 productos.",
                "Inventario lleno",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        JFrame ventanaPadre = (JFrame)
            SwingUtilities.getWindowAncestor(this);

        VentanaRegistroProducto ventana =
            new VentanaRegistroProducto(
                ventanaPadre,
                inventario
            );

        ventana.setVisible(true);

        // ACTUALIZAR CUANDO SE CIERRE EL FORMULARIO

        if (tienda != null) {
            tienda.guardarProductos();
        }

        actualizarTabla();
    }

}