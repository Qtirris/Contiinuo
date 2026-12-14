package interfaz;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import servicio.Tienda;
import servicio.Caja;

public class PanelCierreDia extends JPanel {

    // ==========================================
    // COLORES
    // ==========================================

    private final Color AZUL_OSCURO = new Color(25, 48, 85);
    private final Color AZUL = new Color(30, 105, 210);
    private final Color FONDO = new Color(245, 247, 251);
    private final Color TEXTO = new Color(35, 45, 65);
    private final Color GRIS = new Color(115, 125, 145);
    private final Color BORDE = new Color(230, 234, 241);
    private final Color VERDE = new Color(35, 160, 105);

    // ==========================================
    // CONEXIÓN CON TIENDA Y CAJA
    // ==========================================

    private final Tienda tienda;
    private final Caja caja;

    // ==========================================
    // INDICADORES PRINCIPALES
    // ==========================================

    private JLabel etiquetaTotalVendido;
    private JLabel etiquetaGanancia;
    private JLabel etiquetaFacturas;
    private JLabel etiquetaTicketPromedio;

    // ==========================================
    // MEDIOS DE PAGO
    // ==========================================

    private JLabel etiquetaEfectivo;
    private JLabel etiquetaNequi;
    private JLabel etiquetaTransferencias;
    private JLabel etiquetaOtros;

    // ==========================================
    // INFORMACIÓN GENERAL
    // ==========================================

    private JLabel etiquetaFecha;
    private JTextArea areaResumen;

    // ==========================================
    // GRÁFICO
    // ==========================================

    private PanelGrafico panelGrafico;

    // ==========================================
    // FORMATO MONETARIO
    // ==========================================

    private final NumberFormat formatoMoneda =
        NumberFormat.getCurrencyInstance(
            Locale.forLanguageTag("es-CO")
        );

    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public PanelCierreDia(Tienda tienda) {

        this.tienda = tienda;
        this.caja = tienda.getCaja();

        setLayout(new BorderLayout());
        setBackground(FONDO);

        construirInterfaz();

        actualizarDatos();
    }

    // ==========================================
    // CONSTRUIR INTERFAZ
    // ==========================================

    private void construirInterfaz() {

        JPanel contenido = new JPanel();

        contenido.setLayout(
            new BoxLayout(contenido, BoxLayout.Y_AXIS)
        );

        contenido.setBackground(FONDO);
        contenido.setBorder(
            new EmptyBorder(30, 35, 30, 35)
        );

        // ENCABEZADO

        JPanel encabezado = crearEncabezado();
        encabezado.setAlignmentX(Component.LEFT_ALIGNMENT);
        contenido.add(encabezado);

        contenido.add(Box.createVerticalStrut(28));

        // RESUMEN DE LA JORNADA

        contenido.add(crearTituloSeccion(
            "Resumen de la jornada",
            "Indicadores generales de las ventas registradas."
        ));

        contenido.add(Box.createVerticalStrut(16));

        JPanel indicadores = crearPanelIndicadores();
        indicadores.setAlignmentX(Component.LEFT_ALIGNMENT);
        contenido.add(indicadores);

        contenido.add(Box.createVerticalStrut(30));

        // MEDIOS DE PAGO

        contenido.add(crearTituloSeccion(
            "Medios de pago",
            "Distribución de los ingresos según su forma de pago."
        ));

        contenido.add(Box.createVerticalStrut(16));

        JPanel mediosPago = crearPanelMediosPago();
        mediosPago.setAlignmentX(Component.LEFT_ALIGNMENT);
        contenido.add(mediosPago);

        contenido.add(Box.createVerticalStrut(30));

        // ANÁLISIS

        contenido.add(crearTituloSeccion(
            "Análisis de la jornada",
            "Visualización y detalle de los resultados del día."
        ));

        contenido.add(Box.createVerticalStrut(16));

        JPanel analisis = crearPanelAnalisis();
        analisis.setAlignmentX(Component.LEFT_ALIGNMENT);
        contenido.add(analisis);

        // SCROLL GENERAL

        JScrollPane scroll = new JScrollPane(contenido);

        scroll.setBorder(null);
        scroll.setBackground(FONDO);

        scroll.getViewport().setBackground(FONDO);

        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(scroll, BorderLayout.CENTER);
    }

    // ==========================================
    // ENCABEZADO
    // ==========================================

    private JPanel crearEncabezado() {

        JPanel encabezado = new JPanel(new BorderLayout());

        encabezado.setBackground(FONDO);

        encabezado.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 85)
        );

        JPanel izquierda = new JPanel();

        izquierda.setLayout(
            new BoxLayout(izquierda, BoxLayout.Y_AXIS)
        );

        izquierda.setBackground(FONDO);

        JLabel titulo = new JLabel("Cierre del día");

        titulo.setFont(
            new Font("Arial", Font.BOLD, 30)
        );

        titulo.setForeground(TEXTO);

        etiquetaFecha = new JLabel();

        etiquetaFecha.setFont(
            new Font("Arial", Font.PLAIN, 14)
        );

        etiquetaFecha.setForeground(GRIS);

        izquierda.add(titulo);
        izquierda.add(Box.createVerticalStrut(8));
        izquierda.add(etiquetaFecha);

        // BOTÓN ACTUALIZAR

        JButton botonActualizar = new JButton(
            "↻  Actualizar información"
        );

        botonActualizar.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        botonActualizar.setForeground(Color.WHITE);
        botonActualizar.setBackground(AZUL);
        botonActualizar.setFocusPainted(false);

        botonActualizar.setBorder(
            new EmptyBorder(12, 18, 12, 18)
        );

        botonActualizar.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        botonActualizar.addActionListener(
            e -> actualizarDatos()
        );

        JPanel derecha = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 0, 8)
        );

        derecha.setBackground(FONDO);
        derecha.add(botonActualizar);

        encabezado.add(izquierda, BorderLayout.WEST);
        encabezado.add(derecha, BorderLayout.EAST);

        return encabezado;
    }

    // ==========================================
    // TÍTULOS DE SECCIÓN
    // ==========================================

    private JPanel crearTituloSeccion(
        String titulo,
        String descripcion
    ) {

        JPanel panel = new JPanel();

        panel.setLayout(
            new BoxLayout(panel, BoxLayout.Y_AXIS)
        );

        panel.setBackground(FONDO);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel nombre = new JLabel(titulo);

        nombre.setFont(
            new Font("Arial", Font.BOLD, 20)
        );

        nombre.setForeground(TEXTO);
        nombre.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel detalle = new JLabel(descripcion);

        detalle.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );

        detalle.setForeground(GRIS);
        detalle.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(nombre);
        panel.add(Box.createVerticalStrut(5));
        panel.add(detalle);

        return panel;
    }

        // ==========================================
    // PANEL DE INDICADORES
    // ==========================================

    private JPanel crearPanelIndicadores() {

        JPanel panel = new JPanel(
            new GridLayout(1, 4, 16, 0)
        );

        panel.setBackground(FONDO);

        panel.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 135)
        );

        // ETIQUETAS QUE SE ACTUALIZARÁN CON CAJA

        etiquetaTotalVendido = new JLabel("$ 0");
        etiquetaGanancia = new JLabel("$ 0");
        etiquetaFacturas = new JLabel("0");
        etiquetaTicketPromedio = new JLabel("$ 0");

        // TARJETA TOTAL VENDIDO

        panel.add(crearTarjetaIndicador(
            "TOTAL VENDIDO",
            etiquetaTotalVendido,
            "Ingresos de la jornada",
            "↗",
            AZUL
        ));

        // TARJETA GANANCIA

        panel.add(crearTarjetaIndicador(
            "GANANCIA TOTAL",
            etiquetaGanancia,
            "Ganancias registradas",
            "$",
            VERDE
        ));

        // TARJETA FACTURAS

        panel.add(crearTarjetaIndicador(
            "FACTURAS EMITIDAS",
            etiquetaFacturas,
            "Ventas realizadas",
            "▤",
            new Color(125, 90, 190)
        ));

        // TARJETA TICKET PROMEDIO

        panel.add(crearTarjetaIndicador(
            "TICKET PROMEDIO",
            etiquetaTicketPromedio,
            "Promedio por factura",
            "◷",
            new Color(220, 145, 45)
        ));

        return panel;
    }

    // ==========================================
    // TARJETA DE INDICADOR
    // ==========================================

    private JPanel crearTarjetaIndicador(
        String titulo,
        JLabel numero,
        String descripcion,
        String icono,
        Color color
    ) {

        JPanel tarjeta = new JPanel(
            new BorderLayout(10, 8)
        );

        tarjeta.setBackground(Color.WHITE);

        tarjeta.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE),
                new EmptyBorder(16, 17, 16, 17)
            )
        );

        JPanel superior = new JPanel(
            new BorderLayout()
        );

        superior.setBackground(Color.WHITE);

        JLabel nombre = new JLabel(titulo);

        nombre.setFont(
            new Font("Arial", Font.BOLD, 11)
        );

        nombre.setForeground(GRIS);

        JLabel simbolo = new JLabel(icono);

        simbolo.setFont(
            new Font("Arial", Font.BOLD, 19)
        );

        simbolo.setForeground(color);

        superior.add(nombre, BorderLayout.WEST);
        superior.add(simbolo, BorderLayout.EAST);

        numero.setFont(
            new Font("Arial", Font.BOLD, 23)
        );

        numero.setForeground(AZUL_OSCURO);

        JLabel detalle = new JLabel(descripcion);

        detalle.setFont(
            new Font("Arial", Font.PLAIN, 12)
        );

        detalle.setForeground(GRIS);

        JPanel centro = new JPanel();

        centro.setLayout(
            new BoxLayout(centro, BoxLayout.Y_AXIS)
        );

        centro.setBackground(Color.WHITE);

        centro.add(numero);
        centro.add(Box.createVerticalStrut(5));
        centro.add(detalle);

        tarjeta.add(superior, BorderLayout.NORTH);
        tarjeta.add(centro, BorderLayout.CENTER);

        return tarjeta;
    }

    // ==========================================
    // PANEL DE MEDIOS DE PAGO
    // ==========================================

    private JPanel crearPanelMediosPago() {

        JPanel panel = new JPanel(
            new GridLayout(1, 4, 16, 0)
        );

        panel.setBackground(FONDO);

        panel.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 110)
        );

        // ETIQUETAS DINÁMICAS

        etiquetaEfectivo = new JLabel("$ 0");
        etiquetaNequi = new JLabel("$ 0");
        etiquetaTransferencias = new JLabel("$ 0");
        etiquetaOtros = new JLabel("$ 0");

        // TARJETA EFECTIVO

        panel.add(crearTarjetaPago(
            "Efectivo",
            etiquetaEfectivo,
            new Color(35, 160, 105),
            "●"
        ));

        // TARJETA NEQUI

        panel.add(crearTarjetaPago(
            "Nequi",
            etiquetaNequi,
            new Color(135, 75, 180),
            "●"
        ));

        // TARJETA TRANSFERENCIAS

        panel.add(crearTarjetaPago(
            "Transferencias",
            etiquetaTransferencias,
            new Color(30, 105, 210),
            "●"
        ));

        // TARJETA OTROS

        panel.add(crearTarjetaPago(
            "Otros",
            etiquetaOtros,
            new Color(220, 145, 45),
            "●"
        ));

        return panel;
    }

    // ==========================================
    // TARJETA DE MEDIO DE PAGO
    // ==========================================

    private JPanel crearTarjetaPago(
        String titulo,
        JLabel numero,
        Color color,
        String icono
    ) {

        JPanel tarjeta = new JPanel();

        tarjeta.setLayout(
            new BoxLayout(tarjeta, BoxLayout.Y_AXIS)
        );

        tarjeta.setBackground(Color.WHITE);

        tarjeta.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE),
                new EmptyBorder(15, 17, 15, 17)
            )
        );

        JPanel superior = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 7, 0)
        );

        superior.setBackground(Color.WHITE);

        JLabel circulo = new JLabel(icono);

        circulo.setForeground(color);

        circulo.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        JLabel nombre = new JLabel(titulo);

        nombre.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        nombre.setForeground(GRIS);

        superior.add(circulo);
        superior.add(nombre);

        numero.setFont(
            new Font("Arial", Font.BOLD, 21)
        );

        numero.setForeground(AZUL_OSCURO);

        tarjeta.add(superior);
        tarjeta.add(Box.createVerticalStrut(12));
        tarjeta.add(numero);

        return tarjeta;
    }

        // ==========================================
    // PANEL DE ANÁLISIS
    // ==========================================

    private JPanel crearPanelAnalisis() {

        JPanel panel = new JPanel(
            new GridLayout(1, 2, 18, 0)
        );

        panel.setBackground(FONDO);

        panel.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 340)
        );

        // ======================================
        // TARJETA DEL GRÁFICO
        // ======================================

        JPanel tarjetaGrafico = crearTarjetaContenedora();

        tarjetaGrafico.setLayout(
            new BorderLayout(0, 15)
        );

        JLabel tituloGrafico = new JLabel(
            "Distribución de ingresos"
        );

        tituloGrafico.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        tituloGrafico.setForeground(TEXTO);

        panelGrafico = new PanelGrafico();

        tarjetaGrafico.add(
            tituloGrafico,
            BorderLayout.NORTH
        );

        tarjetaGrafico.add(
            panelGrafico,
            BorderLayout.CENTER
        );

        // ======================================
        // TARJETA DEL RESUMEN
        // ======================================

        JPanel tarjetaResumen = crearTarjetaContenedora();

        tarjetaResumen.setLayout(
            new BorderLayout(0, 12)
        );

        JLabel tituloResumen = new JLabel(
            "Resumen de la jornada"
        );

        tituloResumen.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        tituloResumen.setForeground(TEXTO);

        areaResumen = new JTextArea();

        areaResumen.setFont(
            new Font("Monospaced", Font.PLAIN, 13)
        );

        areaResumen.setForeground(TEXTO);
        areaResumen.setBackground(Color.WHITE);
        areaResumen.setEditable(false);
        areaResumen.setLineWrap(true);
        areaResumen.setWrapStyleWord(true);

        areaResumen.setBorder(
            new EmptyBorder(10, 10, 10, 10)
        );

        JScrollPane scrollResumen = new JScrollPane(
            areaResumen
        );

        scrollResumen.setBorder(
            BorderFactory.createLineBorder(BORDE)
        );

        tarjetaResumen.add(
            tituloResumen,
            BorderLayout.NORTH
        );

        tarjetaResumen.add(
            scrollResumen,
            BorderLayout.CENTER
        );

        panel.add(tarjetaGrafico);
        panel.add(tarjetaResumen);

        return panel;
    }

    // ==========================================
    // TARJETA CONTENEDORA
    // ==========================================

    private JPanel crearTarjetaContenedora() {

        JPanel panel = new JPanel();

        panel.setBackground(Color.WHITE);

        panel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE),
                new EmptyBorder(20, 20, 20, 20)
            )
        );

        return panel;
    }

    // ==========================================
    // ACTUALIZAR INFORMACIÓN
    // ==========================================

    private void actualizarDatos() {

        // ======================================
        // FECHA
        // ======================================

        String fecha = LocalDate.now().format(
            DateTimeFormatter.ofPattern(
                "EEEE, dd 'de' MMMM 'de' yyyy",
                new Locale("es", "CO")
            )
        );

        if (!fecha.isEmpty()) {

            fecha = fecha.substring(0, 1).toUpperCase()
                + fecha.substring(1);
        }

        etiquetaFecha.setText(fecha);

        // ======================================
        // INDICADORES PRINCIPALES
        // ======================================

        etiquetaTotalVendido.setText(
            formatoMoneda.format(
                caja.getTotalVendido()
            )
        );

        etiquetaGanancia.setText(
            formatoMoneda.format(
                caja.getGananciaTotal()
            )
        );

        etiquetaFacturas.setText(
            String.valueOf(
                caja.getFacturasEmitidas()
            )
        );

        etiquetaTicketPromedio.setText(
            formatoMoneda.format(
                caja.calcularTicketPromedio()
            )
        );

        // ======================================
        // MEDIOS DE PAGO
        // ======================================

        etiquetaEfectivo.setText(
            formatoMoneda.format(
                caja.getTotalEfectivo()
            )
        );

        etiquetaNequi.setText(
            formatoMoneda.format(
                caja.getTotalNequi()
            )
        );

        etiquetaTransferencias.setText(
            formatoMoneda.format(
                caja.getTotalTransferencia()
            )
        );

        etiquetaOtros.setText(
            formatoMoneda.format(
                caja.getTotalOtros()
            )
        );

        // ======================================
        // RESUMEN GENERAL
        // ======================================

        areaResumen.setText(
            tienda.cierreDelDia()
            + "\n\n"
            + caja.generarReporteVentasPorMedioPago()
        );

        areaResumen.setCaretPosition(0);

        // ======================================
        // ACTUALIZAR GRÁFICO
        // ======================================

        panelGrafico.repaint();
    }

        // ==========================================
    // GRÁFICO DE DISTRIBUCIÓN
    // ==========================================

    private class PanelGrafico extends JPanel {

        public PanelGrafico() {

            setBackground(Color.WHITE);

            setPreferredSize(
                new Dimension(350, 230)
            );
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            // ==================================
            // DATOS DE CAJA
            // ==================================

            int efectivo = caja.getTotalEfectivo();
            int nequi = caja.getTotalNequi();
            int transferencia = caja.getTotalTransferencia();
            int otros = caja.getTotalOtros();

            int total = caja.getTotalVendido();

            Color[] colores = {
                new Color(35, 160, 105),
                new Color(135, 75, 180),
                new Color(30, 105, 210),
                new Color(220, 145, 45)
            };

            String[] nombres = {
                "Efectivo",
                "Nequi",
                "Transferencias",
                "Otros"
            };

            int[] valores = {
                efectivo,
                nequi,
                transferencia,
                otros
            };

            // ==================================
            // BARRA DE DISTRIBUCIÓN
            // ==================================

            int x = 15;
            int y = 15;
            int altura = 22;

            int anchoDisponible = Math.max(
                100,
                getWidth() - 40
            );

            g2.setColor(
                new Color(235, 238, 243)
            );

            g2.fillRoundRect(
                x,
                y,
                anchoDisponible,
                altura,
                12,
                12
            );

            if (total > 0) {

                int posicion = x;

                for (int i = 0; i < valores.length; i++) {

                    if (valores[i] <= 0) {
                        continue;
                    }

                    int ancho = (int) Math.round(
                        (double) valores[i]
                        / total
                        * anchoDisponible
                    );

                    if (ancho <= 0) {
                        continue;
                    }

                    g2.setColor(colores[i]);

                    g2.fillRect(
                        posicion,
                        y,
                        ancho,
                        altura
                    );

                    posicion += ancho;
                }
            }

            // ==================================
            // LEYENDA
            // ==================================

            int inicioY = 75;

            for (int i = 0; i < nombres.length; i++) {

                int filaY = inicioY + (i * 43);

                // INDICADOR DE COLOR

                g2.setColor(colores[i]);

                g2.fillRoundRect(
                    18,
                    filaY,
                    13,
                    13,
                    5,
                    5
                );

                // NOMBRE DEL MEDIO

                g2.setFont(
                    new Font("Arial", Font.PLAIN, 13)
                );

                g2.setColor(TEXTO);

                g2.drawString(
                    nombres[i],
                    42,
                    filaY + 12
                );

                // PORCENTAJE

                double porcentaje = total > 0
                    ? (double) valores[i] / total * 100
                    : 0;

                String textoPorcentaje = String.format(
                    Locale.US,
                    "%.1f%%",
                    porcentaje
                );

                g2.setFont(
                    new Font("Arial", Font.BOLD, 12)
                );

                g2.setColor(GRIS);

                FontMetrics fm = g2.getFontMetrics();

                int anchoTexto = fm.stringWidth(
                    textoPorcentaje
                );

                g2.drawString(
                    textoPorcentaje,
                    getWidth() - anchoTexto - 18,
                    filaY + 12
                );
            }

            // ==================================
            // MENSAJE SIN VENTAS
            // ==================================

            if (total == 0) {

                g2.setFont(
                    new Font("Arial", Font.PLAIN, 13)
                );

                g2.setColor(GRIS);

                String mensaje =
                    "No hay ingresos registrados.";

                FontMetrics fm = g2.getFontMetrics();

                int anchoTexto = fm.stringWidth(
                    mensaje
                );

                g2.drawString(
                    mensaje,
                    (getWidth() - anchoTexto) / 2,
                    getHeight() - 12
                );
            }

            g2.dispose();
        }
    }
}

