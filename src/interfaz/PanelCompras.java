package interfaz;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

import java.awt.*;

import modelo.Producto;
import servicio.Tienda;
import servicio.Inventario;

public class PanelCompras extends JPanel {

    private final Tienda tienda;
    private final Inventario inventario;

    // Colores de Contiinuo
    private final Color AZUL_OSCURO = new Color(25, 48, 85);
    private final Color AZUL = new Color(30, 105, 210);
    private final Color FONDO = new Color(245, 247, 251);
    private final Color TEXTO = new Color(35, 45, 65);
    private final Color BLANCO = Color.WHITE;

    // Componentes
    private JTable tablaProductos;
    private DefaultTableModel modeloTabla;

    private JTextField campoProveedor;
    private JTextField campoCantidad;
    private JTextField campoCosto;

    private JLabel etiquetaTotal;
    private JLabel etiquetaProductoSeleccionado;

    private JButton botonRegistrar;
    private JButton botonLimpiar;

    public PanelCompras(Tienda tienda) {

        this.tienda = tienda;
        this.inventario = tienda.getInventario();

        setLayout(new BorderLayout(15, 15));
        setBackground(FONDO);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        construirInterfaz();
        actualizarTabla();
    }

    // Construcción principal
    private void construirInterfaz() {

        JPanel panelSuperior = crearEncabezado();

        JPanel panelCentral = new JPanel(new GridLayout(1, 2, 20, 0));
        panelCentral.setOpaque(false);

        panelCentral.add(crearPanelProductos());
        panelCentral.add(crearPanelRegistro());

        add(panelSuperior, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);
    }

    // Encabezado
    private JPanel crearEncabezado() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(0, 0, 15, 0));

        JLabel titulo = new JLabel("Compras");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(AZUL_OSCURO);

        JLabel subtitulo = new JLabel(
            "Registra reposiciones y administra las compras de inventario."
        );

        subtitulo.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitulo.setForeground(TEXTO);

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setOpaque(false);

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(5));
        textos.add(subtitulo);

        panel.add(textos, BorderLayout.WEST);

        return panel;
    }

    // Panel izquierdo: productos
    private JPanel crearPanelProductos() {

        JPanel panel = crearTarjeta();
        panel.setLayout(new BorderLayout(10, 15));

        JLabel titulo = new JLabel("Productos disponibles");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(AZUL_OSCURO);

        String[] columnas = {
            "ID", "Producto", "Categoría", "Costo", "Stock"
        };

        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaProductos = new JTable(modeloTabla);
        tablaProductos.setRowHeight(30);
        tablaProductos.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        tablaProductos.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        tablaProductos.getTableHeader().setBackground(AZUL_OSCURO);
        tablaProductos.getTableHeader().setForeground(BLANCO);

        tablaProductos.setFont(new Font("Arial", Font.PLAIN, 12));

        tablaProductos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                mostrarProductoSeleccionado();
            }
        });

        JScrollPane scroll = new JScrollPane(tablaProductos);
        scroll.setBorder(BorderFactory.createLineBorder(
            new Color(225, 230, 238)
        ));

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

        // Panel derecho: formulario de compra
    private JPanel crearPanelRegistro() {

        JPanel panel = crearTarjeta();
        panel.setLayout(new BorderLayout(15, 15));

        JLabel titulo = new JLabel("Registrar compra");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(AZUL_OSCURO);

        JPanel formulario = new JPanel();
        formulario.setLayout(new BoxLayout(formulario, BoxLayout.Y_AXIS));
        formulario.setOpaque(false);

        // Proveedor
        formulario.add(crearEtiqueta("Nombre del proveedor"));
        campoProveedor = new JTextField();
        configurarCampo(campoProveedor);
        formulario.add(campoProveedor);

        formulario.add(Box.createVerticalStrut(18));

        // Producto seleccionado
        formulario.add(crearEtiqueta("Producto seleccionado"));

        etiquetaProductoSeleccionado = new JLabel(
            "Selecciona un producto de la tabla"
        );
        etiquetaProductoSeleccionado.setFont(
            new Font("Arial", Font.BOLD, 13)
        );
        etiquetaProductoSeleccionado.setForeground(AZUL);
        etiquetaProductoSeleccionado.setBorder(
            new EmptyBorder(8, 0, 8, 0)
        );
        etiquetaProductoSeleccionado.setAlignmentX(Component.LEFT_ALIGNMENT);//nueva linea

        formulario.add(etiquetaProductoSeleccionado);

        formulario.add(Box.createVerticalStrut(10));

        // Cantidad
        formulario.add(crearEtiqueta("Cantidad que se va a comprar"));

        campoCantidad = new JTextField();
        configurarCampo(campoCantidad);
        formulario.add(campoCantidad);

        formulario.add(Box.createVerticalStrut(15));

        // Costo unitario
        formulario.add(crearEtiqueta("Costo unitario de compra"));

        campoCosto = new JTextField();
        configurarCampo(campoCosto);
        formulario.add(campoCosto);

        DocumentListener listenerTotal = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { calcularTotal(); }
            @Override
            public void removeUpdate(DocumentEvent e) { calcularTotal(); }
            @Override
            public void changedUpdate(DocumentEvent e) { calcularTotal(); }
        };
        campoCantidad.getDocument().addDocumentListener(listenerTotal);
        campoCosto.getDocument().addDocumentListener(listenerTotal);

        formulario.add(Box.createVerticalStrut(20));

        // Total
        JPanel panelTotal = new JPanel(new BorderLayout());
        panelTotal.setBackground(new Color(235, 242, 252));
        panelTotal.setBorder(new EmptyBorder(15, 15, 15, 15));
        panelTotal.setAlignmentX(Component.LEFT_ALIGNMENT);//nueva linea

        JLabel textoTotal = new JLabel("TOTAL DE LA COMPRA");
        textoTotal.setFont(new Font("Arial", Font.BOLD, 13));
        textoTotal.setForeground(TEXTO);

        etiquetaTotal = new JLabel("$ 0");
        etiquetaTotal.setFont(new Font("Arial", Font.BOLD, 24));
        etiquetaTotal.setForeground(AZUL);

        panelTotal.add(textoTotal, BorderLayout.NORTH);
        panelTotal.add(etiquetaTotal, BorderLayout.CENTER);

        formulario.add(panelTotal);

        formulario.add(Box.createVerticalStrut(25));

        // Botones
        botonRegistrar = new JButton("Registrar compra");
        botonRegistrar.setFont(new Font("Arial", Font.BOLD, 14));
        botonRegistrar.setBackground(AZUL);
        botonRegistrar.setForeground(BLANCO);
        botonRegistrar.setFocusPainted(false);
        botonRegistrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botonRegistrar.setBorder(new EmptyBorder(12, 15, 12, 15));
        botonRegistrar.setAlignmentX(Component.LEFT_ALIGNMENT);
        botonRegistrar.addActionListener(e -> registrarCompra());

        botonLimpiar = new JButton("Limpiar formulario");
        botonLimpiar.setFont(new Font("Arial", Font.BOLD, 13));
        botonLimpiar.setBackground(new Color(230, 234, 241));
        botonLimpiar.setForeground(TEXTO);
        botonLimpiar.setFocusPainted(false);
        botonLimpiar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botonLimpiar.setBorder(new EmptyBorder(12, 15, 12, 15));
        botonLimpiar.setAlignmentX(Component.LEFT_ALIGNMENT);
        botonLimpiar.addActionListener(e -> limpiarFormulario());

        formulario.add(botonRegistrar);
        formulario.add(Box.createVerticalStrut(10));
        formulario.add(botonLimpiar);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(formulario, BorderLayout.CENTER);

        return panel;
    }

    // Crear tarjeta blanca
    private JPanel crearTarjeta() {

        JPanel panel = new JPanel();
        panel.setBackground(BLANCO);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(230, 234, 240)
            ),
            new EmptyBorder(20, 20, 20, 20)
        ));

        return panel;
    }

    // Crear etiquetas
    private JLabel crearEtiqueta(String texto) {

        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("Arial", Font.BOLD, 13));
        etiqueta.setForeground(TEXTO);
        etiqueta.setAlignmentX(Component.LEFT_ALIGNMENT);

        return etiqueta;
    }

    // Configurar campos
    private void configurarCampo(JTextField campo) {

        campo.setFont(new Font("Arial", Font.PLAIN, 14));
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        campo.setPreferredSize(new Dimension(200, 38));
        campo.setAlignmentX(Component.LEFT_ALIGNMENT);

        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(210, 218, 230)
            ),
            new EmptyBorder(8, 10, 8, 10)
        ));

    }

    // Actualizar tabla de productos
    public void actualizarTabla() {

        modeloTabla.setRowCount(0);

        for (int i = 0; i < inventario.getCantidadProductos(); i++) {

            Producto producto = inventario.getProducto(i);

            modeloTabla.addRow(new Object[] {
                producto.getID(),
                producto.getNombre(),
                producto.getCategoria(),
                producto.getCostoCompra(),
                producto.getStock()
            });
        }
    }

    // Mostrar producto seleccionado
    private void mostrarProductoSeleccionado() {

        int fila = tablaProductos.getSelectedRow();

        if (fila == -1) {
            etiquetaProductoSeleccionado.setText(
                "Selecciona un producto de la tabla"
            );
            return;
        }

        String nombre = modeloTabla.getValueAt(fila, 1).toString();

        etiquetaProductoSeleccionado.setText(nombre);
    }

    // Calcular total automáticamente
    private void calcularTotal() {

        try {

            int cantidad = Integer.parseInt(campoCantidad.getText().trim());
            int costo = Integer.parseInt(campoCosto.getText().trim());

            if (cantidad > 0 && costo > 0) {

                long total = (long) cantidad * costo;

                etiquetaTotal.setText(
                    "$ " + String.format("%,d", total)
                );

            } else {

                etiquetaTotal.setText("$ 0");
            }

        } catch (NumberFormatException e) {

            etiquetaTotal.setText("$ 0");
        }
    }

        // Registrar compra
    private void registrarCompra() {

        // Validar selección
        int fila = tablaProductos.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(
                this,
                "Selecciona un producto de la tabla.",
                "Producto no seleccionado",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Validar proveedor
        String proveedor = campoProveedor.getText().trim();

        if (proveedor.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Ingresa el nombre del proveedor.",
                "Dato faltante",
                JOptionPane.WARNING_MESSAGE
            );
            campoProveedor.requestFocus();
            return;
        }

        try {

            int id = Integer.parseInt(
                modeloTabla.getValueAt(fila, 0).toString()
            );

            int cantidad = Integer.parseInt(
                campoCantidad.getText().trim()
            );

            int costoUnitario = Integer.parseInt(
                campoCosto.getText().trim()
            );

            if (cantidad <= 0 || costoUnitario <= 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "La cantidad y el costo deben ser mayores que cero.",
                    "Datos inválidos",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            long total = (long) cantidad * costoUnitario;

            int confirmar = JOptionPane.showConfirmDialog(
                this,
                "Proveedor: " + proveedor +
                "\nProducto: " +
                modeloTabla.getValueAt(fila, 1) +
                "\nCantidad: " + cantidad +
                "\nCosto unitario: $" +
                String.format("%,d", costoUnitario) +
                "\nTotal: $" + String.format("%,d", total) +
                "\n\n¿Deseas registrar esta compra?",
                "Confirmar compra",
                JOptionPane.YES_NO_OPTION
            );

            if (confirmar != JOptionPane.YES_OPTION) {
                return;
            }

            // Registrar reposición utilizando Tienda
            String error = tienda.reponerProducto(
                id,
                cantidad,
                costoUnitario,
                proveedor
            );

            if (error != null) {

                JOptionPane.showMessageDialog(
                    this,
                    error,
                    "No se pudo registrar",
                    JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            // Obtener comprobante
            String comprobante = tienda.ultimoComprobante();

            JOptionPane.showMessageDialog(
                this,
                comprobante,
                "Compra registrada correctamente",
                JOptionPane.INFORMATION_MESSAGE
            );

            // Actualizar tabla y limpiar formulario
            actualizarTabla();
            limpiarFormulario();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "La cantidad y el costo deben ser números enteros válidos.",
                "Error en los datos",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Limpiar formulario
    private void limpiarFormulario() {

        campoProveedor.setText("");
        campoCantidad.setText("");
        campoCosto.setText("");

        etiquetaTotal.setText("$ 0");

        etiquetaProductoSeleccionado.setText(
            "Selecciona un producto de la tabla"
        );

        tablaProductos.clearSelection();
    }

}



