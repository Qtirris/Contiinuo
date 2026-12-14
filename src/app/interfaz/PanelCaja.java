package interfaz;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Locale;

import servicio.Tienda;
import servicio.Caja;
import archivo.FacturaPersistible;

public class PanelCaja extends JPanel {

    private final Tienda tienda;
    private final Caja caja;

    // Colores de Contiinuo
    private final Color AZUL_OSCURO = new Color(25, 48, 85);
    private final Color AZUL = new Color(30, 105, 210);
    private final Color FONDO = new Color(245, 247, 251);
    private final Color TEXTO = new Color(35, 45, 65);
    private final Color BLANCO = Color.WHITE;

    // Etiquetas de estadísticas
    private JLabel valorVendido;
    private JLabel valorGanancia;
    private JLabel valorFacturas;
    private JLabel valorTicket;

    // Etiquetas de medios de pago
    private JLabel valorEfectivo;
    private JLabel valorNequi;
    private JLabel valorTransferencia;
    private JLabel valorOtros;

    // Área de reportes
    private JTextArea areaReporte;

    public PanelCaja(Tienda tienda) {

        this.tienda = tienda;
        this.caja = tienda.getCaja();

        setLayout(new BorderLayout(15, 15));
        setBackground(FONDO);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        construirInterfaz();
        actualizarInformacion();
    }

    // ==========================================
    // CONSTRUIR INTERFAZ
    // ==========================================

    private void construirInterfaz() {

        add(crearEncabezado(), BorderLayout.NORTH);

        JPanel contenido = new JPanel();
        contenido.setOpaque(false);
        contenido.setLayout(new BoxLayout(
            contenido, BoxLayout.Y_AXIS
        ));

        contenido.add(crearPanelEstadisticas());
        contenido.add(Box.createVerticalStrut(20));

        contenido.add(crearPanelMediosPago());
        contenido.add(Box.createVerticalStrut(20));

        contenido.add(crearPanelReportes());

        JScrollPane scroll = new JScrollPane(contenido);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(15);

        add(scroll, BorderLayout.CENTER);
    }

    // ==========================================
    // ENCABEZADO
    // ==========================================

    private JPanel crearEncabezado() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(0, 0, 15, 0));

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(
            textos, BoxLayout.Y_AXIS
        ));

        JLabel titulo = new JLabel("Caja");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(AZUL_OSCURO);

        JLabel subtitulo = new JLabel(
            "Consulta los ingresos y movimientos de tu negocio."
        );
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitulo.setForeground(TEXTO);

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(5));
        textos.add(subtitulo);

        JButton actualizar = new JButton("⟳ Actualizar");
        actualizar.setFont(new Font("Arial", Font.BOLD, 13));
        actualizar.setForeground(BLANCO);
        actualizar.setBackground(AZUL);
        actualizar.setFocusPainted(false);
        actualizar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        actualizar.setBorder(new EmptyBorder(10, 18, 10, 18));

        actualizar.addActionListener(e -> actualizarInformacion());

        panel.add(textos, BorderLayout.WEST);
        panel.add(actualizar, BorderLayout.EAST);

        return panel;
    }

    // ==========================================
    // PANEL DE ESTADÍSTICAS
    // ==========================================

    private JPanel crearPanelEstadisticas() {

        JPanel panel = new JPanel(new GridLayout(1, 4, 15, 0));
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(2000, 125));

        valorVendido = new JLabel("$ 0");
        valorGanancia = new JLabel("$ 0");
        valorFacturas = new JLabel("0");
        valorTicket = new JLabel("$ 0");

        panel.add(crearTarjeta(
            "Total vendido",
            valorVendido,
            "Ingresos registrados"
        ));

        panel.add(crearTarjeta(
            "Ganancia total",
            valorGanancia,
            "Ganancias acumuladas"
        ));

        panel.add(crearTarjeta(
            "Facturas emitidas",
            valorFacturas,
            "Ventas realizadas"
        ));

        panel.add(crearTarjeta(
            "Ticket promedio",
            valorTicket,
            "Promedio por factura"
        ));

        return panel;
    }

    // ==========================================
    // TARJETAS
    // ==========================================

    private JPanel crearTarjeta(
        String titulo,
        JLabel valor,
        String descripcion
    ) {

        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(new BoxLayout(
            tarjeta, BoxLayout.Y_AXIS
        ));

        tarjeta.setBackground(BLANCO);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(230, 234, 241)
            ),
            new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel nombre = new JLabel(titulo);
        nombre.setFont(new Font("Arial", Font.PLAIN, 13));
        nombre.setForeground(new Color(110, 120, 140));

        valor.setFont(new Font("Arial", Font.BOLD, 23));
        valor.setForeground(AZUL_OSCURO);

        JLabel detalle = new JLabel(descripcion);
        detalle.setFont(new Font("Arial", Font.PLAIN, 11));
        detalle.setForeground(Color.GRAY);

        tarjeta.add(nombre);
        tarjeta.add(Box.createVerticalStrut(10));
        tarjeta.add(valor);
        tarjeta.add(Box.createVerticalStrut(5));
        tarjeta.add(detalle);

        return tarjeta;
    }

        // ==========================================
    // PANEL DE MEDIOS DE PAGO
    // ==========================================

    private JPanel crearPanelMediosPago() {

        JPanel panel = new JPanel(new GridLayout(1, 4, 15, 0));
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(2000, 110));

        valorEfectivo = new JLabel("$ 0");
        valorNequi = new JLabel("$ 0");
        valorTransferencia = new JLabel("$ 0");
        valorOtros = new JLabel("$ 0");

        panel.add(crearTarjetaMedio("Efectivo", valorEfectivo));
        panel.add(crearTarjetaMedio("Nequi", valorNequi));
        panel.add(crearTarjetaMedio("Transferencias", valorTransferencia));
        panel.add(crearTarjetaMedio("Otros", valorOtros));

        return panel;
    }

    private JPanel crearTarjetaMedio(String titulo, JLabel valor) {

        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));
        tarjeta.setBackground(BLANCO);

        tarjeta.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 234, 241)),
            new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel nombre = new JLabel(titulo);
        nombre.setFont(new Font("Arial", Font.PLAIN, 13));
        nombre.setForeground(new Color(110, 120, 140));

        valor.setFont(new Font("Arial", Font.BOLD, 20));
        valor.setForeground(AZUL_OSCURO);

        tarjeta.add(nombre);
        tarjeta.add(Box.createVerticalStrut(10));
        tarjeta.add(valor);

        return tarjeta;
    }


    // ==========================================
    // PANEL DE REPORTES
    // ==========================================

    private JPanel crearPanelReportes() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BLANCO);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 234, 241)),
            new EmptyBorder(18, 18, 18, 18)
        ));

        panel.setMaximumSize(new Dimension(2000, 350));

        JLabel titulo = new JLabel("Reportes de caja");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(AZUL_OSCURO);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        botones.setOpaque(false);
        botones.setAlignmentX(Component.LEFT_ALIGNMENT);        
        botones.setBorder(new EmptyBorder(0, -10, 0, 0));

        JButton botonVentas = new JButton("Ventas por medio de pago");
        JButton botonResumen = new JButton("Resumen del día");
        JButton botonExportar = new JButton("Exportar facturas");

        JButton[] listaBotones = {
            botonVentas, botonResumen, botonExportar
        };

        for (JButton boton : listaBotones) {
            boton.setFont(new Font("Arial", Font.BOLD, 12));
            boton.setFocusPainted(false);
            boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            boton.setBorder(new EmptyBorder(9, 14, 9, 14));
        }

        botonVentas.setBackground(AZUL);
        botonVentas.setForeground(BLANCO);

        botonResumen.setBackground(AZUL_OSCURO);
        botonResumen.setForeground(BLANCO);

        botonExportar.setBackground(new Color(235, 240, 248));
        botonExportar.setForeground(AZUL_OSCURO);

        botonVentas.addActionListener(e ->
            mostrarReporte(caja.generarReporteVentasPorMedioPago())
        );

        botonResumen.addActionListener(e ->
            mostrarReporte(caja.resumenDelDia())
        );

        botonExportar.addActionListener(e -> exportarFacturas());

        botones.add(botonVentas);
        botones.add(botonResumen);
        botones.add(botonExportar);

        areaReporte = new JTextArea(8, 40);
        areaReporte.setEditable(false);
        areaReporte.setFont(new Font("Consolas", Font.PLAIN, 13));
        areaReporte.setForeground(TEXTO);
        areaReporte.setBackground(new Color(248, 249, 252));
        areaReporte.setBorder(new EmptyBorder(12, 12, 12, 12));
        areaReporte.setText("Selecciona un reporte para visualizarlo.");

        JScrollPane scroll = new JScrollPane(areaReporte);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(230, 234, 241)));

        JPanel parteSuperior = new JPanel();
        parteSuperior.setOpaque(false);
        parteSuperior.setLayout(new BoxLayout(parteSuperior, BoxLayout.Y_AXIS));

        parteSuperior.add(titulo);
        parteSuperior.add(Box.createVerticalStrut(10));
        parteSuperior.add(botones);

        panel.add(parteSuperior, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

        // ==========================================
    // ACTUALIZAR INFORMACIÓN DE CAJA
    // ==========================================

    private void actualizarInformacion() {

        valorVendido.setText(formatearPesos(caja.getTotalVendido()));
        valorGanancia.setText(formatearPesos(caja.getGananciaTotal()));
        valorFacturas.setText(String.valueOf(caja.getFacturasEmitidas()));
        valorTicket.setText(formatearPesos(caja.calcularTicketPromedio()));

        valorEfectivo.setText(formatearPesos(caja.getTotalEfectivo()));
        valorNequi.setText(formatearPesos(caja.getTotalNequi()));
        valorTransferencia.setText(formatearPesos(caja.getTotalTransferencia()));
        valorOtros.setText(formatearPesos(caja.getTotalOtros()));

        revalidate();
        repaint();
    }


    // ==========================================
    // FORMATO DE DINERO
    // ==========================================

    private String formatearPesos(int valor) {

        return "$ " + String.format(
            Locale.forLanguageTag("es-CO"),
            "%,d",
            valor
        );
    }


    // ==========================================
    // MOSTRAR REPORTES
    // ==========================================

    private void mostrarReporte(String reporte) {

        areaReporte.setText(reporte);
        areaReporte.setCaretPosition(0);
    }


    // ==========================================
    // EXPORTAR FACTURAS
    // ==========================================

    private void exportarFacturas() {

        int opcion = JOptionPane.showConfirmDialog(
            this,
            "Se exportarán las facturas registradas al archivo:\n"
            + "datos/facturas.txt\n\n"
            + "IMPORTANTE: si exportas varias veces, las facturas "
            + "pueden quedar duplicadas.\n\n"
            + "¿Deseas continuar?",
            "Exportar facturas",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (opcion != JOptionPane.YES_OPTION) {
            return;
        }

        FacturaPersistible persistible =
            new FacturaPersistible("datos/facturas.txt");

        boolean exito = persistible.exportar();

        if (exito) {

            JOptionPane.showMessageDialog(
                this,
                "Las facturas se exportaron correctamente.\n"
                + "Ubicación: datos/facturas.txt",
                "Exportación exitosa",
                JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                this,
                "No fue posible exportar las facturas.\n\n"
                + "Detalle: " + persistible.getUltimoError(),
                "Error de exportación",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

}







