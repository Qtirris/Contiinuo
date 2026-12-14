package interfaz;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import modelo.*;
import servicio.Inventario;
import excepciones.DatoInvalidoException;
import excepciones.ProductoDuplicadoException;

public class VentanaRegistroProducto extends JDialog {

    private final Inventario inventario;

    private JComboBox<String> selectorCategoria;

    private JTextField campoNombre;
    private JTextField campoUbicacion;
    private JTextField campoCosto;
    private JTextField campoGanancia;
    private JTextField campoStock;
    private JTextField campoStockMinimo;

    private CardLayout cardLayout;
    private JPanel panelEspecifico;

    // CAMPOS DE CONSOLA

    private JTextField campoPlataforma;
    private JCheckBox consolaOriginal;
    private JCheckBox consolaChipeada;
    private JCheckBox consolaPortatil;

    // CAMPOS DE SONIDO

    private JTextField campoMarcaSonido;
    private JTextField campoPotencia;
    private JComboBox<Sonido.tipoSonido> selectorTipoSonido;

    private JCheckBox sonidoOriginal;
    private JCheckBox sonidoMicrofono;
    private JCheckBox sonidoBateria;

    // CAMPOS DE VARIOS

    private JTextField campoMarcaVarios;
    private JTextField campoEspecificacion;

    private JComboBox<Varios.tipoVarios> selectorTipoVarios;

    private JCheckBox variosOriginal;

    // COLORES

    private final Color AZUL = new Color(30, 105, 210);
    private final Color FONDO = new Color(245, 247, 251);
    private final Color TEXTO = new Color(35, 45, 65);


    // CONSTRUCTOR

    public VentanaRegistroProducto(
        JFrame ventanaPadre,
        Inventario inventario
    ) {

        super(ventanaPadre, "Registrar producto", true);

        this.inventario = inventario;

        setSize(650, 750);
        setLocationRelativeTo(ventanaPadre);
        setResizable(false);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        construirFormulario();
    }


    // CONSTRUIR FORMULARIO

    private void construirFormulario() {

        JPanel principal = new JPanel(new BorderLayout(15, 15));

        principal.setBackground(FONDO);

        principal.setBorder(
            new EmptyBorder(25, 30, 25, 30)
        );

        // ENCABEZADO

        JLabel titulo = new JLabel("Registrar producto");

        titulo.setFont(
            new Font("Arial", Font.BOLD, 25)
        );

        titulo.setForeground(TEXTO);

        JLabel subtitulo = new JLabel(
            "Completa la información del producto."
        );

        subtitulo.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );

        subtitulo.setForeground(Color.GRAY);

        JPanel encabezado = new JPanel();

        encabezado.setLayout(
            new BoxLayout(encabezado, BoxLayout.Y_AXIS)
        );

        encabezado.setBackground(FONDO);

        encabezado.add(titulo);
        encabezado.add(Box.createVerticalStrut(5));
        encabezado.add(subtitulo);

        principal.add(encabezado, BorderLayout.NORTH);


        // CONTENIDO

        JPanel contenido = new JPanel();

        contenido.setLayout(
            new BoxLayout(contenido, BoxLayout.Y_AXIS)
        );

        contenido.setBackground(Color.WHITE);

        contenido.setBorder(
            new EmptyBorder(20, 20, 20, 20)
        );


        // SELECTOR DE CATEGORÍA

        selectorCategoria = new JComboBox<>(
            new String[]{"Consola", "Sonido", "Varios"}
        );

        agregarCampo(
            contenido,
            "Categoría del producto",
            selectorCategoria
        );


        // DATOS GENERALES

        campoNombre = new JTextField();
        campoUbicacion = new JTextField();
        campoCosto = new JTextField();
        campoGanancia = new JTextField();
        campoStock = new JTextField();
        campoStockMinimo = new JTextField();

        agregarCampo(contenido, "Nombre", campoNombre);
        agregarCampo(contenido, "Ubicación", campoUbicacion);
        agregarCampo(contenido, "Costo de compra", campoCosto);
        agregarCampo(contenido, "Ganancia mínima", campoGanancia);
        agregarCampo(contenido, "Stock", campoStock);
        agregarCampo(contenido, "Stock mínimo", campoStockMinimo);


        // PANELES ESPECÍFICOS

        cardLayout = new CardLayout();

        panelEspecifico = new JPanel(cardLayout);

        panelEspecifico.setBackground(Color.WHITE);

        panelEspecifico.add(
            crearPanelConsola(),
            "Consola"
        );

        panelEspecifico.add(
            crearPanelSonido(),
            "Sonido"
        );

        panelEspecifico.add(
            crearPanelVarios(),
            "Varios"
        );


        contenido.add(Box.createVerticalStrut(15));

        JLabel tituloEspecifico = new JLabel(
            "Características del producto"
        );

        tituloEspecifico.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        tituloEspecifico.setAlignmentX(Component.LEFT_ALIGNMENT); // alinear a la izquierda las etiqueat de características

        contenido.add(tituloEspecifico);

        contenido.add(Box.createVerticalStrut(10));

        panelEspecifico.setAlignmentX(Component.LEFT_ALIGNMENT); // alinear a la izquierda el panel de características
        contenido.add(panelEspecifico);


        // CAMBIAR CATEGORÍA

        selectorCategoria.addActionListener(e -> {

            String categoria = selectorCategoria
                .getSelectedItem().toString();

            cardLayout.show(panelEspecifico, categoria);

        });


        // SCROLL

        JScrollPane scroll = new JScrollPane(contenido);

        scroll.setBorder(null);

        principal.add(scroll, BorderLayout.CENTER);


        // BOTONES

        JButton guardar = new JButton("Guardar producto");

        guardar.setBackground(AZUL);
        guardar.setForeground(Color.WHITE);
        guardar.setFocusPainted(false);

        guardar.addActionListener(e -> guardarProducto());


        JButton cancelar = new JButton("Cancelar");

        cancelar.addActionListener(e -> dispose());


        JPanel botones = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
        );

        botones.setBackground(FONDO);

        botones.add(cancelar);
        botones.add(guardar);

        principal.add(botones, BorderLayout.SOUTH);

        setContentPane(principal);
    }


    // AGREGAR CAMPOS

    private void agregarCampo(
        JPanel panel,
        String texto,
        JComponent componente
    ) {

        JLabel etiqueta = new JLabel(texto);

        etiqueta.setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        etiqueta.setAlignmentX(Component.LEFT_ALIGNMENT); // alinear a la izquierda etiquetas 
        componente.setAlignmentX(Component.LEFT_ALIGNMENT);

        componente.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 32)
        );

        componente.setPreferredSize(
            new Dimension(300, 32)
        );

        panel.add(etiqueta);

        panel.add(Box.createVerticalStrut(4));

        panel.add(componente);

        panel.add(Box.createVerticalStrut(10));
    }

        // PANEL DE CONSOLAS

    private JPanel crearPanelConsola() {

        JPanel panel = new JPanel();

        panel.setLayout(
            new BoxLayout(panel, BoxLayout.Y_AXIS)
        );

        panel.setBackground(Color.WHITE);

        campoPlataforma = new JTextField();

        consolaOriginal = new JCheckBox("Producto original");

        consolaChipeada = new JCheckBox("Consola chipeada");

        consolaPortatil = new JCheckBox("Consola portátil");

        consolaOriginal.setBackground(Color.WHITE);
        consolaChipeada.setBackground(Color.WHITE);
        consolaPortatil.setBackground(Color.WHITE);

        agregarCampo(
            panel,
            "Plataforma (PlayStation, Xbox, Nintendo...)",
            campoPlataforma
        );

        panel.add(consolaOriginal);
        panel.add(consolaChipeada);
        panel.add(consolaPortatil);

        return panel;
    }


    // PANEL DE SONIDO

    private JPanel crearPanelSonido() {

        JPanel panel = new JPanel();

        panel.setLayout(
            new BoxLayout(panel, BoxLayout.Y_AXIS)
        );

        panel.setBackground(Color.WHITE);

        campoMarcaSonido = new JTextField();

        campoPotencia = new JTextField();

        selectorTipoSonido = new JComboBox<>(
            Sonido.tipoSonido.values()
        );

        sonidoOriginal = new JCheckBox("Producto original");

        sonidoMicrofono = new JCheckBox("Tiene micrófono");

        sonidoBateria = new JCheckBox(
            "Tiene batería recargable"
        );

        sonidoOriginal.setBackground(Color.WHITE);
        sonidoMicrofono.setBackground(Color.WHITE);
        sonidoBateria.setBackground(Color.WHITE);

        agregarCampo(panel, "Marca", campoMarcaSonido);

        agregarCampo(
            panel,
            "Tipo de sonido",
            selectorTipoSonido
        );

        agregarCampo(panel, "Potencia", campoPotencia);

        panel.add(sonidoOriginal);
        panel.add(sonidoMicrofono);
        panel.add(sonidoBateria);

        return panel;
    }


    // PANEL DE VARIOS

    private JPanel crearPanelVarios() {

        JPanel panel = new JPanel();

        panel.setLayout(
            new BoxLayout(panel, BoxLayout.Y_AXIS)
        );

        panel.setBackground(Color.WHITE);

        campoMarcaVarios = new JTextField();

        campoEspecificacion = new JTextField();

        selectorTipoVarios = new JComboBox<>(
            Varios.tipoVarios.values()
        );

        variosOriginal = new JCheckBox("Producto original");

        variosOriginal.setBackground(Color.WHITE);

        agregarCampo(panel, "Marca (opcional)", campoMarcaVarios);

        agregarCampo(
            panel,
            "Tipo de producto",
            selectorTipoVarios
        );

        agregarCampo(
            panel,
            "Especificación (opcional)",
            campoEspecificacion
        );

        panel.add(variosOriginal);

        return panel;
    }


    // VALIDAR CAMPOS NUMÉRICOS

    private int obtenerNumero(
        JTextField campo,
        String nombreCampo
    ) {

        String texto = campo.getText().trim();

        if (texto.isEmpty()) {

            throw new IllegalArgumentException(
                "El campo " + nombreCampo + " es obligatorio."
            );
        }

        int numero = Integer.parseInt(texto);

        if (numero < 0) {

            throw new IllegalArgumentException(
                "El campo " + nombreCampo + " no puede ser negativo."
            );
        }

        return numero;
    }


    // VALIDAR TEXTO OBLIGATORIO

    private String obtenerTexto(
        JTextField campo,
        String nombreCampo
    ) {

        String texto = campo.getText().trim();

        if (texto.isEmpty()) {

            throw new IllegalArgumentException(
                "El campo " + nombreCampo + " es obligatorio."
            );
        }

        return texto;
    }

        // GUARDAR PRODUCTO

    private void guardarProducto() {

        try {

            // COMPROBAR INVENTARIO LLENO

            if (inventario.estaLleno()) {

                JOptionPane.showMessageDialog(
                    this,
                    "El inventario alcanzó su límite de 10 productos.",
                    "Inventario lleno",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }


            // DATOS GENERALES

            String nombre = obtenerTexto(
                campoNombre,
                "Nombre"
            );

            String ubicacion = obtenerTexto(
                campoUbicacion,
                "Ubicación"
            );


            // EVITAR NOMBRES DUPLICADOS

            if (inventario.buscarProductoPorNombre(nombre) != null) {

                JOptionPane.showMessageDialog(
                    this,
                    "Ya existe un producto con ese nombre.",
                    "Producto duplicado",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }


            int costo = obtenerNumero(
                campoCosto,
                "Costo de compra"
            );

            int ganancia = obtenerNumero(
                campoGanancia,
                "Ganancia mínima"
            );

            int stock = obtenerNumero(
                campoStock,
                "Stock"
            );

            int stockMinimo = obtenerNumero(
                campoStockMinimo,
                "Stock mínimo"
            );


            int[] datosNumericos = {
                costo,
                ganancia,
                stock,
                stockMinimo
            };


            Producto producto = null;

            String categoria = selectorCategoria
                .getSelectedItem().toString();


            // CREAR CONSOLA

            if (categoria.equals("Consola")) {

                String plataforma = obtenerTexto(
                    campoPlataforma,
                    "Plataforma"
                );

                String[] datosTexto = {
                    nombre,
                    ubicacion,
                    plataforma
                };

                boolean[] caracteristicas = {
                    consolaOriginal.isSelected(),
                    consolaChipeada.isSelected(),
                    consolaPortatil.isSelected()
                };

                producto = new Consola(
                    datosTexto,
                    datosNumericos,
                    caracteristicas
                );
            }


            // CREAR SONIDO

            else if (categoria.equals("Sonido")) {

                String marca = obtenerTexto(
                    campoMarcaSonido,
                    "Marca"
                );

                int potencia = obtenerNumero(
                    campoPotencia,
                    "Potencia"
                );

                int[] datosSonido = {
                    costo,
                    ganancia,
                    stock,
                    stockMinimo,
                    potencia
                };

                String[] datosTexto = {
                    nombre,
                    ubicacion,
                    marca
                };

                boolean[] caracteristicas = {
                    sonidoOriginal.isSelected(),
                    sonidoMicrofono.isSelected(),
                    sonidoBateria.isSelected()
                };

                Sonido.tipoSonido tipo =
                    (Sonido.tipoSonido)
                    selectorTipoSonido.getSelectedItem();

                producto = new Sonido(
                    datosTexto,
                    datosSonido,
                    caracteristicas,
                    tipo
                );
            }


            // CREAR VARIOS

            else if (categoria.equals("Varios")) {

                String marca = campoMarcaVarios.getText().trim();

                String especificacion =
                    campoEspecificacion.getText().trim();

                String[] datosTexto = {
                    nombre,
                    ubicacion,
                    marca,
                    especificacion
                };

                Varios.tipoVarios tipo =
                    (Varios.tipoVarios)
                    selectorTipoVarios.getSelectedItem();

                producto = new Varios(
                    datosTexto,
                    datosNumericos,
                    variosOriginal.isSelected(),
                    tipo
                );
            }


            // REGISTRAR EN INVENTARIO

            boolean registrado = inventario.registrarProducto(producto);

            if (registrado) {

                JOptionPane.showMessageDialog(
                    this,
                    "El producto se registró correctamente.",
                    "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE
                );

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "No se pudo registrar el producto.",
                    "Error",
                    JOptionPane.WARNING_MESSAGE
                );
            }


        } catch (DatoInvalidoException e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Dato inválido",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (ProductoDuplicadoException e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Producto duplicado",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Debes ingresar números enteros válidos en los campos numéricos.",
                "Datos incorrectos",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Datos incorrectos",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

}



