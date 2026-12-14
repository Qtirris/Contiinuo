package interfaz;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Locale;

import servicio.Tienda;
import servicio.Caja;

public class PanelContabilidad extends JPanel {

    // ==========================================
    // CONEXIÓN CON EL SISTEMA
    // ==========================================

    private final Tienda tienda;
    private final Caja caja;


    // ==========================================
    // PALETA DE COLORES
    // ==========================================

    private final Color AZUL_OSCURO = new Color(25, 48, 85);
    private final Color AZUL = new Color(30, 105, 210);
    private final Color AZUL_CLARO = new Color(232, 241, 255);

    private final Color FONDO = new Color(245, 247, 251);
    private final Color BLANCO = Color.WHITE;

    private final Color TEXTO = new Color(45, 55, 75);
    private final Color GRIS = new Color(120, 130, 150);

    private final Color VERDE = new Color(35, 160, 110);
    private final Color VERDE_CLARO = new Color(231, 247, 239);

    private final Color BORDE = new Color(230, 234, 241);


    // ==========================================
    // COMPONENTES
    // ==========================================

    private JLabel valorVendido;
    private JLabel valorGanancia;
    private JLabel valorFacturas;
    private JLabel valorTicket;

    private JTextArea areaReporte;

    private PanelGraficoPagos graficoPagos;


    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public PanelContabilidad(Tienda tienda) {

        this.tienda = tienda;
        this.caja = tienda.getCaja();

        setLayout(new BorderLayout());
        setBackground(FONDO);

        construirInterfaz();

        actualizarInformacion();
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
            new EmptyBorder(25, 30, 30, 30)
        );

        contenido.add(crearEncabezado());

        contenido.add(Box.createVerticalStrut(25));

        contenido.add(crearPanelEstadisticas());

        contenido.add(Box.createVerticalStrut(25));

        contenido.add(crearPanelAnalisis());

        contenido.add(Box.createVerticalStrut(25));

        contenido.add(crearPanelReportes());

        JScrollPane scroll = new JScrollPane(contenido);

        scroll.setBorder(null);
        scroll.setBackground(FONDO);

        scroll.getVerticalScrollBar().setUnitIncrement(16);

        scroll.getViewport().setBackground(FONDO);

        add(scroll, BorderLayout.CENTER);
    }


    // ==========================================
    // ENCABEZADO
    // ==========================================

    private JPanel crearEncabezado() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(FONDO);
        panel.setMaximumSize(new Dimension(2000, 75));

        JPanel textos = new JPanel();

        textos.setLayout(
            new BoxLayout(textos, BoxLayout.Y_AXIS)
        );

        textos.setOpaque(false);

        JLabel titulo = new JLabel("Panel contable");

        titulo.setFont(
            new Font("Arial", Font.BOLD, 27)
        );

        titulo.setForeground(AZUL_OSCURO);

        JLabel subtitulo = new JLabel(
            "Consulta el rendimiento financiero de tu negocio."
        );

        subtitulo.setFont(
            new Font("Arial", Font.PLAIN, 14)
        );

        subtitulo.setForeground(GRIS);

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(6));
        textos.add(subtitulo);

        JButton actualizar = new JButton("⟳  Actualizar");

        actualizar.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        actualizar.setForeground(BLANCO);
        actualizar.setBackground(AZUL);

        actualizar.setFocusPainted(false);
        actualizar.setBorder(
            new EmptyBorder(12, 20, 12, 20)
        );

        actualizar.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        actualizar.addActionListener(
            e -> actualizarInformacion()
        );

        panel.add(textos, BorderLayout.WEST);
        panel.add(actualizar, BorderLayout.EAST);

        return panel;
    }


    // ==========================================
    // TARJETAS DE ESTADÍSTICAS
    // ==========================================

    private JPanel crearPanelEstadisticas() {

        JPanel panel = new JPanel(
            new GridLayout(1, 4, 15, 0)
        );

        panel.setOpaque(false);

        valorVendido = crearValorEstadistica();
        valorGanancia = crearValorEstadistica();
        valorFacturas = crearValorEstadistica();
        valorTicket = crearValorEstadistica();

        panel.add(
            crearTarjeta(
                "INGRESOS TOTALES",
                "$",
                valorVendido,
                "Total acumulado en ventas",
                AZUL,
                AZUL_CLARO
            )
        );

        panel.add(
            crearTarjeta(
                "GANANCIA TOTAL",
                "↗",
                valorGanancia,
                "Ganancia registrada",
                VERDE,
                VERDE_CLARO
            )
        );

        panel.add(
            crearTarjeta(
                "VENTAS REALIZADAS",
                "#",
                valorFacturas,
                "Facturas emitidas",
                AZUL,
                AZUL_CLARO
            )
        );

        panel.add(
            crearTarjeta(
                "TICKET PROMEDIO",
                "$",
                valorTicket,
                "Promedio por factura",
                AZUL,
                AZUL_CLARO
            )
        );

        return panel;
    }


    // ==========================================
    // CREAR VALOR DE ESTADÍSTICA
    // ==========================================

    private JLabel crearValorEstadistica() {

        JLabel valor = new JLabel("$ 0");

        valor.setFont(
            new Font("Arial", Font.BOLD, 23)
        );

        valor.setForeground(AZUL_OSCURO);

        return valor;
    }


    // ==========================================
    // DISEÑO DE CADA TARJETA
    // ==========================================

    private JPanel crearTarjeta(
        String titulo,
        String icono,
        JLabel valor,
        String descripcion,
        Color color,
        Color fondoIcono
    ) {

        JPanel tarjeta = new JPanel(
            new BorderLayout(10, 12)
        );

        tarjeta.setBackground(BLANCO);

        tarjeta.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE),
                new EmptyBorder(18, 17, 18, 17)
            )
        );

        JPanel superior = new JPanel(
            new BorderLayout()
        );

        superior.setOpaque(false);

        JLabel nombre = new JLabel(titulo);

        nombre.setFont(
            new Font("Arial", Font.BOLD, 11)
        );

        nombre.setForeground(GRIS);

        JLabel simbolo = new JLabel(
            icono,
            SwingConstants.CENTER
        );

        simbolo.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        simbolo.setForeground(color);
        simbolo.setBackground(fondoIcono);
        simbolo.setOpaque(true);

        simbolo.setPreferredSize(
            new Dimension(38, 38)
        );

        superior.add(nombre, BorderLayout.CENTER);
        superior.add(simbolo, BorderLayout.EAST);

        JPanel inferior = new JPanel();

        inferior.setLayout(
            new BoxLayout(inferior, BoxLayout.Y_AXIS)
        );

        inferior.setOpaque(false);

        JLabel descripcionLabel = new JLabel(descripcion);

        descripcionLabel.setFont(
            new Font("Arial", Font.PLAIN, 11)
        );

        descripcionLabel.setForeground(GRIS);

        inferior.add(valor);
        inferior.add(Box.createVerticalStrut(8));
        inferior.add(descripcionLabel);

        tarjeta.add(superior, BorderLayout.NORTH);
        tarjeta.add(inferior, BorderLayout.CENTER);

        return tarjeta;
    }

        // ==========================================
    // PANEL DE ANÁLISIS FINANCIERO
    // ==========================================

    private JPanel crearPanelAnalisis() {

        JPanel panel = new JPanel(new GridLayout(1, 2, 18, 0));

        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(2000, 290));

        panel.add(crearPanelMediosPago());
        panel.add(crearPanelResumen());

        return panel;
    }


    // ==========================================
    // PANEL DE MEDIOS DE PAGO
    // ==========================================

    private JPanel crearPanelMediosPago() {

        JPanel panel = crearContenedor();

        panel.setLayout(new BorderLayout(10, 15));

        JLabel titulo = new JLabel("Distribución de medios de pago");

        titulo.setFont(new Font("Arial", Font.BOLD, 17));
        titulo.setForeground(AZUL_OSCURO);

        JLabel subtitulo = new JLabel(
            "Distribución de las ventas registradas"
        );

        subtitulo.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitulo.setForeground(GRIS);

        JPanel encabezado = new JPanel();

        encabezado.setLayout(
            new BoxLayout(encabezado, BoxLayout.Y_AXIS)
        );

        encabezado.setOpaque(false);

        encabezado.add(titulo);
        encabezado.add(Box.createVerticalStrut(5));
        encabezado.add(subtitulo);

        graficoPagos = new PanelGraficoPagos();

        panel.add(encabezado, BorderLayout.NORTH);
        panel.add(graficoPagos, BorderLayout.CENTER);

        return panel;
    }


    // ==========================================
    // PANEL DE RESUMEN
    // ==========================================

    private JPanel crearPanelResumen() {

        JPanel panel = crearContenedor();

        panel.setLayout(new BorderLayout(10, 15));

        JLabel titulo = new JLabel("Resumen financiero");

        titulo.setFont(new Font("Arial", Font.BOLD, 17));
        titulo.setForeground(AZUL_OSCURO);

        JLabel subtitulo = new JLabel(
            "Indicadores generales de la caja"
        );

        subtitulo.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitulo.setForeground(GRIS);

        JPanel encabezado = new JPanel();

        encabezado.setLayout(
            new BoxLayout(encabezado, BoxLayout.Y_AXIS)
        );

        encabezado.setOpaque(false);

        encabezado.add(titulo);
        encabezado.add(Box.createVerticalStrut(5));
        encabezado.add(subtitulo);

        JPanel datos = new JPanel();

        datos.setLayout(
            new BoxLayout(datos, BoxLayout.Y_AXIS)
        );

        datos.setOpaque(false);

        datos.add(
            crearFilaResumen(
                "Total en efectivo",
                () -> formatearPesos(caja.getTotalEfectivo())
            )
        );

        datos.add(Box.createVerticalStrut(12));

        datos.add(
            crearFilaResumen(
                "Total en Nequi",
                () -> formatearPesos(caja.getTotalNequi())
            )
        );

        datos.add(Box.createVerticalStrut(12));

        datos.add(
            crearFilaResumen(
                "Total en transferencias",
                () -> formatearPesos(caja.getTotalTransferencia())
            )
        );

        datos.add(Box.createVerticalStrut(12));

        datos.add(
            crearFilaResumen(
                "Otros medios de pago",
                () -> formatearPesos(caja.getTotalOtros())
            )
        );

        panel.add(encabezado, BorderLayout.NORTH);
        panel.add(datos, BorderLayout.CENTER);

        return panel;
    }


    // ==========================================
    // FILAS DEL RESUMEN
    // ==========================================

    private JPanel crearFilaResumen(
        String concepto,
        java.util.function.Supplier<String> obtenerValor
    ) {

        JPanel fila = new JPanel(new BorderLayout());

        fila.setOpaque(false);

        JLabel nombre = new JLabel(concepto);

        nombre.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );

        nombre.setForeground(TEXTO);

        JLabel valor = new JLabel(obtenerValor.get());

        valor.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        valor.setForeground(AZUL_OSCURO);

        fila.add(nombre, BorderLayout.WEST);
        fila.add(valor, BorderLayout.EAST);

        return fila;
    }


    // ==========================================
    // CONTENEDOR BLANCO REUTILIZABLE
    // ==========================================

    private JPanel crearContenedor() {

        JPanel panel = new JPanel();

        panel.setBackground(BLANCO);

        panel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE),
                new EmptyBorder(20, 20, 20, 20)
            )
        );

        return panel;
    }


    // ==========================================
    // GRÁFICO PERSONALIZADO DE MEDIOS DE PAGO
    // ==========================================

    private class PanelGraficoPagos extends JPanel {

        public PanelGraficoPagos() {

            setOpaque(false);

            setPreferredSize(new Dimension(300, 170));
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            int efectivo = caja.getTotalEfectivo();
            int nequi = caja.getTotalNequi();
            int transferencia = caja.getTotalTransferencia();
            int otros = caja.getTotalOtros();

            long total = (long) efectivo + nequi
                       + transferencia + otros;

            int x = 10;
            int y = 15;
            int ancho = getWidth() - 20;
            int alto = 19;

            Color[] colores = {
                new Color(35, 160, 110),
                new Color(125, 85, 210),
                AZUL,
                new Color(235, 165, 55)
            };

            int[] valores = {
                efectivo,
                nequi,
                transferencia,
                otros
            };

            String[] nombres = {
                "Efectivo",
                "Nequi",
                "Transferencia",
                "Otros"
            };

            // Barra de distribución

            g2.setColor(BORDE);

            g2.fillRoundRect(
                x, y, ancho, alto, 12, 12
            );

            if (total > 0) {

                int posicion = x;

                for (int i = 0; i < valores.length; i++) {

                    int parte = (int) Math.round(
                        (double) valores[i] / total * ancho
                    );

                    if (i == valores.length - 1) {
                        parte = x + ancho - posicion;
                    }

                    if (parte > 0) {

                        g2.setColor(colores[i]);

                        g2.fillRect(
                            posicion,
                            y,
                            parte,
                            alto
                        );

                        posicion += parte;
                    }
                }
            }

            // Leyenda

            int inicioY = 58;

            for (int i = 0; i < nombres.length; i++) {

                int filaY = inicioY + (i * 27);

                g2.setColor(colores[i]);

                g2.fillRoundRect(
                    x,
                    filaY,
                    11,
                    11,
                    4,
                    4
                );

                g2.setColor(TEXTO);

                g2.setFont(
                    new Font("Arial", Font.PLAIN, 12)
                );

                g2.drawString(
                    nombres[i],
                    x + 20,
                    filaY + 10
                );

                String porcentaje = total == 0
                    ? "0 %"
                    : String.format(
                        Locale.US,
                        "%.1f %%",
                        (double) valores[i] / total * 100
                    );

                FontMetrics fm = g2.getFontMetrics();

                g2.drawString(
                    porcentaje,
                    getWidth() - fm.stringWidth(porcentaje) - 12,
                    filaY + 10
                );
            }

            g2.dispose();
        }
    }

        // ==========================================
    // PANEL DE REPORTES CONTABLES
    // ==========================================

    private JPanel crearPanelReportes() {

        JPanel panel = crearContenedor();

        panel.setLayout(new BorderLayout(15, 15));

        panel.setMaximumSize(new Dimension(2000, 480));

        // Encabezado

        JPanel encabezado = new JPanel();

        encabezado.setLayout(
            new BoxLayout(encabezado, BoxLayout.Y_AXIS)
        );

        encabezado.setOpaque(false);

        JLabel titulo = new JLabel("Informes y análisis");

        titulo.setFont(
            new Font("Arial", Font.BOLD, 19)
        );

        titulo.setForeground(AZUL_OSCURO);

        JLabel subtitulo = new JLabel(
            "Consulta información detallada sobre el rendimiento del negocio."
        );

        subtitulo.setFont(
            new Font("Arial", Font.PLAIN, 12)
        );

        subtitulo.setForeground(GRIS);

        encabezado.add(titulo);
        encabezado.add(Box.createVerticalStrut(5));
        encabezado.add(subtitulo);

        // Botones de reportes

        JPanel botones = new JPanel(
            new GridLayout(2, 4, 10, 10)
        );

        botones.setOpaque(false);

        JButton resumen = crearBotonReporte("Resumen general");
        JButton masVendido = crearBotonReporte("Más vendido");
        JButton menosVendido = crearBotonReporte("Menos vendido");
        JButton masRentable = crearBotonReporte("Más rentable");
        JButton mediosPago = crearBotonReporte("Medios de pago");
        JButton totalVendido = crearBotonReporte("Total vendido");
        JButton ganancias = crearBotonReporte("Ganancias");

        resumen.addActionListener(
            e -> mostrarReporte(tienda.resumenContable())
        );

        masVendido.addActionListener(
            e -> mostrarReporte(tienda.reporteMasVendido())
        );

        menosVendido.addActionListener(
            e -> mostrarReporte(tienda.reporteMenosVendido())
        );

        masRentable.addActionListener(
            e -> mostrarReporte(tienda.reporteMasRentable())
        );

        mediosPago.addActionListener(
            e -> mostrarReporte(tienda.reporteMedioDePago())
        );

        totalVendido.addActionListener(
            e -> mostrarReporte(tienda.totalVendido())
        );

        ganancias.addActionListener(
            e -> mostrarReporte(tienda.gananciaTotal())
        );

        botones.add(resumen);
        botones.add(masVendido);
        botones.add(menosVendido);
        botones.add(masRentable);
        botones.add(mediosPago);
        botones.add(totalVendido);
        botones.add(ganancias);

        // Área de resultados

        areaReporte = new JTextArea(10, 40);

        areaReporte.setEditable(false);

        areaReporte.setFont(
            new Font("Consolas", Font.PLAIN, 13)
        );

        areaReporte.setForeground(TEXTO);
        areaReporte.setBackground(new Color(248, 249, 252));

        areaReporte.setBorder(
            new EmptyBorder(18, 18, 18, 18)
        );

        areaReporte.setLineWrap(true);
        areaReporte.setWrapStyleWord(true);

        areaReporte.setText(
            "Bienvenido al centro de informes contables.\n\n"
            + "Selecciona uno de los reportes para consultar "
            + "la información de tu negocio."
        );

        JScrollPane scroll = new JScrollPane(areaReporte);

        scroll.setBorder(
            BorderFactory.createLineBorder(BORDE)
        );

        scroll.setPreferredSize(
            new Dimension(500, 190)
        );

        // Organización

        JPanel superior = new JPanel();

        superior.setLayout(
            new BoxLayout(superior, BoxLayout.Y_AXIS)
        );

        superior.setOpaque(false);

        superior.add(encabezado);
        superior.add(Box.createVerticalStrut(18));
        superior.add(botones);

        panel.add(superior, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }


    // ==========================================
    // BOTONES DE REPORTES
    // ==========================================

    private JButton crearBotonReporte(String texto) {

        JButton boton = new JButton(texto);

        boton.setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        boton.setForeground(AZUL_OSCURO);
        boton.setBackground(AZUL_CLARO);

        boton.setFocusPainted(false);

        boton.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(210, 225, 250)
                ),
                new EmptyBorder(13, 8, 13, 8)
            )
        );

        boton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        boton.addMouseListener(
            new java.awt.event.MouseAdapter() {

                @Override
                public void mouseEntered(
                    java.awt.event.MouseEvent e
                ) {
                    boton.setBackground(
                        new Color(215, 230, 255)
                    );
                }

                @Override
                public void mouseExited(
                    java.awt.event.MouseEvent e
                ) {
                    boton.setBackground(AZUL_CLARO);
                }
            }
        );

        return boton;
    }


    // ==========================================
    // ACTUALIZAR INFORMACIÓN
    // ==========================================

    private void actualizarInformacion() {

        valorVendido.setText(
            formatearPesos(caja.getTotalVendido())
        );

        valorGanancia.setText(
            formatearPesos(caja.getGananciaTotal())
        );

        valorFacturas.setText(
            String.valueOf(caja.getFacturasEmitidas())
        );

        valorTicket.setText(
            formatearPesos(caja.calcularTicketPromedio())
        );

        if (graficoPagos != null) {
            graficoPagos.repaint();
        }

        revalidate();
        repaint();
    }


    // ==========================================
    // FORMATO DE MONEDA
    // ==========================================

    private String formatearPesos(int valor) {

        return "$ " + String.format(
            Locale.forLanguageTag("es-CO"),
            "%,d",
            valor
        );
    }


    // ==========================================
    // MOSTRAR REPORTE
    // ==========================================

    private void mostrarReporte(String reporte) {

        areaReporte.setText(reporte);

        areaReporte.setCaretPosition(0);
    }

}








