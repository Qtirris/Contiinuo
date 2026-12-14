package interfaz;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.util.ArrayList;

import modelo.Producto;
import modelo.Factura;
import servicio.Tienda;

public class PanelVentas extends JPanel {

    private final Tienda tienda;

    // COLORES
    private final Color AZUL_OSCURO = new Color(25, 48, 85);
    private final Color AZUL = new Color(30, 105, 210);
    private final Color FONDO = new Color(245, 247, 251);
    private final Color TEXTO = new Color(45, 55, 72);

    // TABLA DE PRODUCTOS
    private JTable tablaProductos;
    private DefaultTableModel modeloProductos;
    private JTextField campoBuscar;

    // TABLA DEL CARRITO
    private JTable tablaCarrito;
    private DefaultTableModel modeloCarrito;

    // DATOS DEL CLIENTE
    private JTextField campoCliente;
    private JTextField campoTelefono;

    // FORMA DE PAGO
    private JComboBox<String> comboPago;

    // TOTAL
    private JLabel etiquetaTotal;

    // CARRITO TEMPORAL
    private ArrayList<ItemCarrito> carrito = new ArrayList<>();


    // CONSTRUCTOR

    public PanelVentas(Tienda tienda) {

        this.tienda = tienda;

        setLayout(new BorderLayout(15, 15));
        setBackground(FONDO);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        agregarEncabezado();
        agregarContenido();

        actualizarProductos();
        actualizarCarrito();
    }


    // ENCABEZADO

    private void agregarEncabezado() {

        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setOpaque(false);

        JLabel titulo = new JLabel("Punto de venta");
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setForeground(AZUL_OSCURO);

        JLabel subtitulo = new JLabel(
            "Registra ventas y genera facturas"
        );

        subtitulo.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitulo.setForeground(TEXTO);

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setOpaque(false);

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(5));
        textos.add(subtitulo);

        encabezado.add(textos, BorderLayout.WEST);

        add(encabezado, BorderLayout.NORTH);
    }


    // CONTENIDO PRINCIPAL

    private void agregarContenido() {

        JPanel contenido = new JPanel(
            new GridLayout(1, 2, 15, 0)
        );

        contenido.setOpaque(false);

        contenido.add(crearPanelProductos());
        contenido.add(crearPanelVenta());

        add(contenido, BorderLayout.CENTER);
    }


    // PANEL DE PRODUCTOS

    private JPanel crearPanelProductos() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel titulo = new JLabel("Productos disponibles");

        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(AZUL_OSCURO);

        campoBuscar = new JTextField();
        campoBuscar.setPreferredSize(new Dimension(200, 35));

        JButton botonBuscar = new JButton("Buscar");

        botonBuscar.addActionListener(e -> filtrarProductos());

        JPanel busqueda = new JPanel(new BorderLayout(8, 0));
        busqueda.setOpaque(false);

        busqueda.add(campoBuscar, BorderLayout.CENTER);
        busqueda.add(botonBuscar, BorderLayout.EAST);

        JPanel superior = new JPanel(new BorderLayout(0, 10));
        superior.setOpaque(false);

        superior.add(titulo, BorderLayout.NORTH);
        superior.add(busqueda, BorderLayout.CENTER);

        panel.add(superior, BorderLayout.NORTH);


        modeloProductos = new DefaultTableModel(
            new Object[]{
                "ID", "Producto", "Precio mínimo", "Stock"
            }, 0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaProductos = new JTable(modeloProductos);
        tablaProductos.setRowHeight(28);
        tablaProductos.getTableHeader().setReorderingAllowed(false);

        JScrollPane scroll = new JScrollPane(tablaProductos);

        panel.add(scroll, BorderLayout.CENTER);


        JButton botonAgregar = new JButton("Agregar al carrito");

        botonAgregar.setBackground(AZUL);
        botonAgregar.setForeground(Color.WHITE);
        botonAgregar.setFocusPainted(false);

        botonAgregar.addActionListener(e -> agregarAlCarrito());

        panel.add(botonAgregar, BorderLayout.SOUTH);

        return panel;
    }


    // PANEL DE VENTA

    private JPanel crearPanelVenta() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel titulo = new JLabel("Detalle de la venta");

        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(AZUL_OSCURO);


        modeloCarrito = new DefaultTableModel(
            new Object[]{
                "Producto", "Cantidad", "Precio", "Subtotal"
            }, 0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaCarrito = new JTable(modeloCarrito);
        tablaCarrito.setRowHeight(28);

        JScrollPane scroll = new JScrollPane(tablaCarrito);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        panel.add(crearDatosVenta(), BorderLayout.SOUTH);

        return panel;
    }


    // DATOS DEL CLIENTE Y PAGO

    private JPanel crearDatosVenta() {

        JPanel panel = new JPanel();

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        campoCliente = new JTextField();
        campoTelefono = new JTextField();

        // Tienda actualmente acepta solamente estos dos medios.
        comboPago = new JComboBox<>(
            new String[]{"Efectivo", "Transferencia"}
        );

        etiquetaTotal = new JLabel("Total: $0");

        etiquetaTotal.setFont(new Font("Arial", Font.BOLD, 22));
        etiquetaTotal.setForeground(AZUL_OSCURO);

        //nuevo para alinear a la izquierda los campos de cliente, teléfono y forma de pago
        JLabel lblCliente = new JLabel("Nombre del cliente");
    JLabel lblTelefono = new JLabel("Teléfono");
    JLabel lblPago = new JLabel("Forma de pago");

    lblCliente.setAlignmentX(Component.LEFT_ALIGNMENT);
    lblTelefono.setAlignmentX(Component.LEFT_ALIGNMENT);
    lblPago.setAlignmentX(Component.LEFT_ALIGNMENT);


    // CAMPOS, TOTAL (alineados a la izquierda)

    campoCliente.setAlignmentX(Component.LEFT_ALIGNMENT);
    campoTelefono.setAlignmentX(Component.LEFT_ALIGNMENT);
    comboPago.setAlignmentX(Component.LEFT_ALIGNMENT);
    etiquetaTotal.setAlignmentX(Component.LEFT_ALIGNMENT);

    // Que los campos ocupen todo el ancho pero no se estiren de alto
    campoCliente.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
    campoTelefono.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
    comboPago.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));


    // ARMADO DEL PANEL

    panel.add(lblCliente);
    panel.add(campoCliente);

    panel.add(Box.createVerticalStrut(8));

    panel.add(lblTelefono);
    panel.add(campoTelefono);

    panel.add(Box.createVerticalStrut(8));

    panel.add(lblPago);
    panel.add(comboPago);

    panel.add(Box.createVerticalStrut(12));

    panel.add(etiquetaTotal);

        //botones 
        JButton botonEliminar = new JButton("Quitar producto");

        botonEliminar.setAlignmentX(Component.LEFT_ALIGNMENT);
        botonEliminar.addActionListener(e -> quitarDelCarrito());


        JButton botonFinalizar = new JButton("FINALIZAR VENTA");

        botonFinalizar.setBackground(AZUL_OSCURO);
        botonFinalizar.setForeground(Color.WHITE);
        botonFinalizar.setFont(new Font("Arial", Font.BOLD, 14));
        botonFinalizar.setFocusPainted(false);

        botonFinalizar.addActionListener(e -> finalizarVenta());


        panel.add(Box.createVerticalStrut(10));
        panel.add(botonEliminar);

        panel.add(Box.createVerticalStrut(8));
        panel.add(botonFinalizar);

        return panel;
    }

        // BUSCAR PRODUCTO POR ID
    // Se utiliza getProducto para evitar la excepción de buscarPorId.

    private Producto buscarProductoPorId(int id) {

        for (int i = 0;
             i < tienda.getInventario().getCantidadProductos();
             i++) {

            Producto producto = tienda.getInventario().getProducto(i);

            if (producto != null && producto.getID() == id) {
                return producto;
            }
        }

        return null;
    }


    // CARGAR PRODUCTOS DEL INVENTARIO

    public void actualizarProductos() {

        modeloProductos.setRowCount(0);

        for (int i = 0;
             i < tienda.getInventario().getCantidadProductos();
             i++) {

            Producto p = tienda.getInventario().getProducto(i);

            if (p != null && p.getStock() > 0) {

                modeloProductos.addRow(new Object[]{
                    p.getID(),
                    p.getNombre(),
                    "$" + p.getPrecioMinimo(),
                    p.getStock()
                });
            }
        }
    }


    // BUSCAR PRODUCTOS

    private void filtrarProductos() {

        String texto = campoBuscar.getText().trim().toLowerCase();

        modeloProductos.setRowCount(0);

        for (int i = 0;
             i < tienda.getInventario().getCantidadProductos();
             i++) {

            Producto p = tienda.getInventario().getProducto(i);

            if (p != null && p.getStock() > 0) {

                boolean coincideNombre =
                    p.getNombre().toLowerCase().contains(texto);

                boolean coincideID =
                    String.valueOf(p.getID()).contains(texto);

                if (coincideNombre || coincideID) {

                    modeloProductos.addRow(new Object[]{
                        p.getID(),
                        p.getNombre(),
                        "$" + p.getPrecioMinimo(),
                        p.getStock()
                    });
                }
            }
        }
    }


    // AGREGAR PRODUCTO AL CARRITO

    private void agregarAlCarrito() {

        int fila = tablaProductos.getSelectedRow();

        if (fila == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Selecciona un producto.",
                "Aviso",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int id = Integer.parseInt(
            modeloProductos.getValueAt(fila, 0).toString()
        );

        Producto producto = buscarProductoPorId(id);

        if (producto == null) {

            JOptionPane.showMessageDialog(
                this,
                "Producto no encontrado."
            );

            actualizarProductos();

            return;
        }


        JTextField campoCantidad = new JTextField("1");
        JTextField campoPrecio = new JTextField();

        JPanel panelEntrada = new JPanel();
        panelEntrada.setLayout(new BoxLayout(panelEntrada, BoxLayout.Y_AXIS));
        panelEntrada.add(new JLabel("Producto: " + producto.getNombre() + " (Mínimo: $" + producto.getPrecioMinimo() + ")"));
        panelEntrada.add(Box.createVerticalStrut(8));
        panelEntrada.add(new JLabel("Cantidad que deseas vender:"));
        panelEntrada.add(campoCantidad);
        panelEntrada.add(Box.createVerticalStrut(8));
        panelEntrada.add(new JLabel("Precio de venta por unidad (opcional, vacío = mínimo):"));
        panelEntrada.add(campoPrecio);

        int opcion = JOptionPane.showConfirmDialog(
            this,
            panelEntrada,
            "Agregar al carrito",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (opcion != JOptionPane.OK_OPTION) {
            return;
        }

        String cantidadTexto = campoCantidad.getText();
        String precioTexto = campoPrecio.getText().trim();

        try {

            int cantidad = Integer.parseInt(cantidadTexto.trim());

            if (cantidad <= 0) {

                JOptionPane.showMessageDialog(
                    this,
                    "La cantidad debe ser mayor que cero."
                );

                return;
            }

            int precioUnitario = precioTexto.isEmpty()
                ? producto.getPrecioMinimo()
                : Integer.parseInt(precioTexto);

            if (precioUnitario < producto.getPrecioMinimo()) {

                JOptionPane.showMessageDialog(
                    this,
                    "El precio de venta no puede ser menor al mínimo ($"
                    + producto.getPrecioMinimo() + ").",
                    "Precio inválido",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }


            int cantidadExistente = 0;

            for (ItemCarrito item : carrito) {

                if (item.producto.getID() == id) {
                    cantidadExistente += item.cantidad;
                }
            }


            if (cantidadExistente + cantidad > producto.getStock()) {

                JOptionPane.showMessageDialog(
                    this,
                    "No hay suficiente stock disponible.\n"
                    + "Stock disponible: " + producto.getStock()
                );

                return;
            }


            boolean encontrado = false;

            for (ItemCarrito item : carrito) {

                if (item.producto.getID() == id && item.precioUnitario == precioUnitario) {

                    item.cantidad += cantidad;

                    encontrado = true;

                    break;
                }
            }


            if (!encontrado) {

                carrito.add(
                    new ItemCarrito(producto, cantidad, precioUnitario)
                );
            }

            actualizarCarrito();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Ingresa valores numéricos enteros válidos para cantidad y precio."
            );
        }
    }


    // ACTUALIZAR CARRITO

    private void actualizarCarrito() {

        modeloCarrito.setRowCount(0);

        int total = 0;

        for (ItemCarrito item : carrito) {

            int precio = item.precioUnitario;

            int subtotal = precio * item.cantidad;

            total += subtotal;

            modeloCarrito.addRow(new Object[]{
                item.producto.getNombre(),
                item.cantidad,
                "$" + precio,
                "$" + subtotal
            });
        }

        etiquetaTotal.setText("Total: $" + total);
    }


    // QUITAR PRODUCTO DEL CARRITO

    private void quitarDelCarrito() {

        int fila = tablaCarrito.getSelectedRow();

        if (fila == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Selecciona un producto del carrito."
            );

            return;
        }

        carrito.remove(fila);

        actualizarCarrito();
    }

        // FINALIZAR VENTA

    private void finalizarVenta() {

        if (carrito.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "El carrito está vacío."
            );

            return;
        }


        // VALIDAR DATOS DEL CLIENTE

        String cliente = campoCliente.getText().trim();

        String telefono = campoTelefono.getText().trim();

        if (cliente.isEmpty() || telefono.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Ingresa el nombre y teléfono del cliente."
            );

            return;
        }


        if (!telefono.matches("\\d{10}")) {

            JOptionPane.showMessageDialog(
                this,
                "El teléfono debe contener exactamente 10 números.",
                "Teléfono inválido",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        // VALIDAR STOCK ANTES DE INICIAR LA VENTA

        for (ItemCarrito item : carrito) {

            Producto producto = buscarProductoPorId(
                item.producto.getID()
            );

            if (producto == null || producto.getStock() < item.cantidad) {

                JOptionPane.showMessageDialog(
                    this,
                    "El producto " + item.producto.getNombre()
                    + " ya no tiene suficiente stock."
                );

                actualizarProductos();

                return;
            }
        }


        // OBTENER MEDIO DE PAGO

        int medio = comboPago.getSelectedIndex() + 1;


        // INICIAR VENTA

        Factura factura = tienda.iniciarVenta(
            cliente,
            telefono,
            medio
        );


        if (factura == null) {

            JOptionPane.showMessageDialog(
                this,
                "No se pudo iniciar la venta.\n"
                + "Verifica el medio de pago."
            );

            return;
        }


        // AGREGAR PRODUCTOS A LA FACTURA

        try {

            for (ItemCarrito item : carrito) {

                String error = tienda.agregarItem(
                    factura,
                    item.producto.getID(),
                    item.cantidad,
                    item.precioUnitario
                );

                if (error != null) {

                    JOptionPane.showMessageDialog(
                        this,
                        error,
                        "Error en la venta",
                        JOptionPane.ERROR_MESSAGE
                    );

                    actualizarProductos();

                    return;
                }
            }

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Error en la venta",
                JOptionPane.ERROR_MESSAGE
            );

            actualizarProductos();

            return;
        }


        // GUARDAR CONSECUTIVO ACTUAL

        int numeroFactura = tienda.getConsecutivoFactura();


        // CERRAR VENTA Y REGISTRAR EN CAJA

        String error = tienda.cerrarVenta(factura);

        if (error != null) {

            JOptionPane.showMessageDialog(
                this,
                error,
                "Error",
                JOptionPane.ERROR_MESSAGE
            );

            actualizarProductos();

            return;
        }


        // GUARDAR FACTURA EN EL REGISTRO ESTÁTICO

        Factura.guardar(factura);


        // MOSTRAR CONFIRMACIÓN

        JOptionPane.showMessageDialog(
            this,
            "¡Venta realizada correctamente!\n\n"
            + "Factura: " + numeroFactura + "\n"
            + "Cliente: " + cliente + "\n"
            + "Teléfono: " + telefono + "\n"
            + "Forma de pago: " + factura.getMedioDePago() + "\n"
            + "Productos: " + factura.getNumero() + "\n"
            + "Total: $" + factura.getTotal(),
            "Venta exitosa",
            JOptionPane.INFORMATION_MESSAGE
        );


        // LIMPIAR FORMULARIO

        carrito.clear();

        campoCliente.setText("");
        campoTelefono.setText("");
        campoBuscar.setText("");

        comboPago.setSelectedIndex(0);

        actualizarCarrito();
        actualizarProductos();
    }


    // CLASE INTERNA PARA LOS PRODUCTOS DEL CARRITO

    private class ItemCarrito {

        private Producto producto;
        private int cantidad;
        private int precioUnitario;

        public ItemCarrito(Producto producto, int cantidad, int precioUnitario) {

            this.producto = producto;
            this.cantidad = cantidad;
            this.precioUnitario = precioUnitario;
        }
    }

}

