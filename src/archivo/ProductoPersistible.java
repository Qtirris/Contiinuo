package archivo;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import modelo.Consola;
import modelo.Persistible;
import modelo.Producto;
import modelo.Sonido;
import modelo.Varios;
import modelo.Sonido.tipoSonido;
import modelo.Varios.tipoVarios;

public class ProductoPersistible implements Persistible {

    public static final String RUTA_POR_DEFECTO = "datos/productos.txt";

    private static final String SEPARADOR = ";";
    private static final int COLUMNAS_FINALES = 4;   // ID;stockVendido;garantia;gananciaAcumulada
    private static final int COLUMNAS_CONSOLA = 15;
    private static final int COLUMNAS_SONIDO = 17;
    private static final int COLUMNAS_VARIOS = 15;

    private final Path archivo;
    private Producto producto;                                 // para guardar() y cargar()
    private int idBuscado;                                     // para cargar()
    private ArrayList<Producto> productos = new ArrayList<>(); // para exportar() e importar()
    private ArrayList<String> errores = new ArrayList<>();     // lineas que no se pudieron cargar
    private String ultimoError = "";

    public ProductoPersistible() {
        this(RUTA_POR_DEFECTO);
    }

    public ProductoPersistible(String ruta) {
        this(Path.of(ruta));
    }

    public ProductoPersistible(Path archivo) {
        this.archivo = archivo;
    }

    // ===================== DATOS DE ENTRADA Y SALIDA =====================

    public void setProducto(Producto producto) { this.producto = producto; }

    public Producto getProducto() { return producto; }

    public void setIdBuscado(int id) { this.idBuscado = id; }

    public void setProductos(ArrayList<Producto> productos) {
        this.productos = (productos == null) ? new ArrayList<>() : productos;
    }

    public ArrayList<Producto> getProductos() { return productos; }

    // Una descripcion por cada linea que importar() no pudo cargar (con su numero de linea)
    public ArrayList<String> getErrores() { return new ArrayList<>(errores); }

    // Motivo del ultimo false (vacio si la ultima operacion salio bien)
    public String getUltimoError() { return ultimoError; }

    // ===================== METODOS DE Persistible =====================

    @Override
    public boolean guardar() {
        ultimoError = "";
        if (producto == null) {
            ultimoError = "No hay un producto para guardar (use setProducto).";
            return false;
        }
        try {
            List<String> lineas = leerLineas();
            if (lineas.isEmpty()) {
                lineas.addAll(encabezado());
            }

            String nueva = armarLinea(producto);
            boolean reemplazada = false;
            for (int i = 0; i < lineas.size() && !reemplazada; i++) {
                if (esLineaDeDatos(lineas.get(i)) && idDeLinea(lineas.get(i)) == producto.getID()) {
                    lineas.set(i, nueva);
                    reemplazada = true;
                }
            }
            if (!reemplazada) {
                lineas.add(nueva);
            }

            escribir(lineas);
            return true;
        } catch (IOException e) {
            ultimoError = "No se pudo guardar el producto: " + e.getMessage();
            return false;
        }
    }

    @Override
    public boolean cargar() {
        ultimoError = "";
        int contadorAntes = Producto.getContador();
        Producto cargado = null;
        try {
            for (String linea : leerLineas()) {
                if (esLineaDeDatos(linea) && idDeLinea(linea) == idBuscado) {
                    cargado = crearDesdeLinea(linea);
                    producto = cargado;
                    return true;
                }
            }
            ultimoError = "No hay un producto con ID " + idBuscado + " en el archivo.";
            return false;
        } catch (IOException e) {
            ultimoError = "No se pudo leer el archivo: " + e.getMessage();
            return false;
        } catch (RuntimeException e) {
            ultimoError = "La linea del producto " + idBuscado + " esta dañada: " + mensaje(e);
            return false;
        } finally {
            // El contador nunca baja: si cargamos un ID viejo no se pueden repetir los nuevos
            int minimo = (cargado == null) ? 0 : cargado.getID() + 1;
            Producto.fijarContador(Math.max(contadorAntes, minimo));
        }
    }

    // Guarda TODO el conjunto: reescribe el archivo con los productos de la lista
    @Override
    public boolean exportar() {
        ultimoError = "";
        try {
            List<String> lineas = new ArrayList<>(encabezado());
            for (Producto p : productos) {
                if (p != null) {
                    lineas.add(armarLinea(p));
                }
            }
            escribir(lineas);
            return true;
        } catch (IOException e) {
            ultimoError = "No se pudo guardar el inventario: " + e.getMessage();
            return false;
        }
    }

    // Carga TODO el conjunto: llena la lista con los productos validos del archivo.
    // Si el archivo no existe (primer arranque) no es un error: la lista queda vacia.
    @Override
    public boolean importar() {
        ultimoError = "";
        productos = new ArrayList<>();
        errores = new ArrayList<>();

        int contadorAntes = Producto.getContador();
        int mayorId = 0;
        HashSet<Integer> idsVistos = new HashSet<>();

        try {
            List<String> lineas = leerLineas();
            for (int i = 0; i < lineas.size(); i++) {
                if (!esLineaDeDatos(lineas.get(i))) {
                    continue;
                }
                try {
                    Producto p = crearDesdeLinea(lineas.get(i));
                    if (!idsVistos.add(p.getID())) {
                        throw new IllegalArgumentException("el ID " + p.getID() + " esta repetido");
                    }
                    productos.add(p);
                    mayorId = Math.max(mayorId, p.getID());
                } catch (RuntimeException e) {
                    errores.add("Linea " + (i + 1) + ": " + mensaje(e));
                }
            }
            return true;
        } catch (IOException e) {
            ultimoError = "No se pudo leer el archivo: " + e.getMessage();
            return false;
        } finally {
            // Los productos nuevos siguen despues del mayor ID cargado (y nunca antes del contador actual)
            Producto.fijarContador(Math.max(contadorAntes, mayorId + 1));
        }
    }

    // ===================== ARMAR LA LINEA (escribir) =====================

    private String armarLinea(Producto p) {
        ArrayList<String> campos = new ArrayList<>();
        campos.add(p.getCategoria());                       // Consola, Sonido o Varios
        for (String dato : p.datosParaArchivo()) {          // cada subclase da SUS datos (polimorfismo)
            campos.add(limpiar(dato));
        }
        campos.add(String.valueOf(p.getID()));
        campos.add(String.valueOf(p.getStockVendido()));
        campos.add(String.valueOf(p.getGarantia()));
        campos.add(String.valueOf(p.getGananciaAcumulada()));
        return String.join(SEPARADOR, campos);
    }

    // El separador y los saltos de linea romperian el formato: se cambian por caracteres inofensivos
    private String limpiar(String dato) {
        if (dato == null) {
            return "";
        }
        return dato.replace(";", ",").replace("\r", " ").replace("\n", " ");
    }

    private List<String> encabezado() {
        ArrayList<String> lineas = new ArrayList<>();
        lineas.add("#v1");
        lineas.add("#Las ultimas 4 columnas de todo producto son: ID;stockVendido;garantia;gananciaAcumulada");
        lineas.add("#Consola;nombre;ubicacion;plataforma;costoCompra;gananciaMinima;stock;stockMinimo;original;chipeada;portatil;...");
        lineas.add("#Sonido;nombre;ubicacion;marca;costoCompra;gananciaMinima;stock;stockMinimo;potencia;original;microfono;bateria;tipoSonido;...");
        lineas.add("#Varios;nombre;ubicacion;marca;especificacion;costoCompra;gananciaMinima;stock;stockMinimo;original;tipoVarios;...");
        return lineas;
    }

    // ===================== ARMAR EL PRODUCTO (leer) =====================

    private Producto crearDesdeLinea(String linea) {
        String[] c = linea.split(SEPARADOR, -1);           // -1 conserva los campos vacios del final
        String tipo = c[0].trim();

        int esperadas;
        switch (tipo) {
            case "Consola": esperadas = COLUMNAS_CONSOLA; break;
            case "Sonido":  esperadas = COLUMNAS_SONIDO;  break;
            case "Varios":  esperadas = COLUMNAS_VARIOS;  break;
            default:
                throw new IllegalArgumentException("tipo de producto desconocido: '" + tipo + "'");
        }
        if (c.length != esperadas) {
            throw new IllegalArgumentException(tipo + " debe tener " + esperadas + " columnas y tiene " + c.length);
        }

        // Las ultimas 4 columnas son iguales para todos los tipos
        int id = entero(c[c.length - 4]);
        int stockVendido = entero(c[c.length - 3]);
        int garantia = entero(c[c.length - 2]);
        int gananciaAcumulada = entero(c[c.length - 1]);
        if (id < 1) {
            throw new IllegalArgumentException("el ID debe ser 1 o mayor");
        }
        if (stockVendido < 0 || garantia < 0) {
            throw new IllegalArgumentException("stock vendido y garantia no pueden ser negativos");
        }

        Producto.fijarContador(id);                        // el producto conserva el ID que tenia

        Producto p;
        switch (tipo) {
            case "Consola": p = crearConsola(c); break;
            case "Sonido":  p = crearSonido(c);  break;
            default:        p = crearVarios(c);  break;
        }

        // Estos datos no entran por el constructor: se aplican despues
        p.setStockVendido(stockVendido);
        p.setGarantia(garantia);
        p.registrarGanancia(gananciaAcumulada);
        return p;
    }

    // param1={nombre,ubicacion,plataforma}  param2={costo,ganancia,stock,stockMinimo}  param3={original,chipeada,portatil}
    private Consola crearConsola(String[] c) {
        String[] param1 = {nombre(c[1]), c[2].trim(), c[3].trim()};
        int[] param2 = {entero(c[4]), entero(c[5]), entero(c[6]), entero(c[7])};
        boolean[] param3 = {booleano(c[8]), booleano(c[9]), booleano(c[10])};
        validarNoNegativos(param2);
        return new Consola(param1, param2, param3);
    }

    // param1={nombre,ubicacion,marca}  param2={costo,ganancia,stock,stockMinimo,potencia}  param3={original,microfono,bateria}  + tipoSonido
    private Sonido crearSonido(String[] c) {
        String[] param1 = {nombre(c[1]), c[2].trim(), c[3].trim()};
        int[] param2 = {entero(c[4]), entero(c[5]), entero(c[6]), entero(c[7]), entero(c[8])};
        boolean[] param3 = {booleano(c[9]), booleano(c[10]), booleano(c[11])};
        Sonido.tipoSonido tipo;
        try {
            tipo = Sonido.tipoSonido.valueOf(c[12].trim());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("tipo de sonido invalido: '" + c[12] + "'");
        }
        validarNoNegativos(param2);
        return new Sonido(param1, param2, param3, tipo);
    }

    // param1={nombre,ubicacion,marca,especificacion}  param2={costo,ganancia,stock,stockMinimo}  + original + tipoVarios
    private Varios crearVarios(String[] c) {
        String[] param1 = {nombre(c[1]), c[2].trim(), c[3].trim(), c[4].trim()};
        int[] param2 = {entero(c[5]), entero(c[6]), entero(c[7]), entero(c[8])};
        boolean original = booleano(c[9]);
        Varios.tipoVarios tipo;
        try {
            tipo = Varios.tipoVarios.valueOf(c[10].trim());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("tipo de varios invalido: '" + c[10] + "'");
        }
        validarNoNegativos(param2);
        return new Varios(param1, param2, original, tipo);
    }

    // ===================== CONVERSIONES (todas lanzan IllegalArgumentException si el dato esta mal) =====================

    private int entero(String texto) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("'" + texto + "' no es un numero entero");
        }
    }

    // Boolean.parseBoolean("si") devuelve false sin avisar: aqui solo se acepta true o false
    private boolean booleano(String texto) {
        String t = texto.trim();
        if (t.equals("true")) {
            return true;
        }
        if (t.equals("false")) {
            return false;
        }
        throw new IllegalArgumentException("'" + texto + "' debe ser true o false");
    }

    private String nombre(String texto) {
        if (texto.trim().isEmpty()) {
            throw new IllegalArgumentException("el nombre esta vacio");
        }
        return texto.trim();
    }

    private void validarNoNegativos(int[] valores) {
        for (int valor : valores) {
            if (valor < 0) {
                throw new IllegalArgumentException("hay valores numericos negativos");
            }
        }
    }

    // ===================== ARCHIVO =====================

    private boolean esLineaDeDatos(String linea) {
        return !linea.isBlank() && !linea.startsWith("#");
    }

    // El ID es siempre la 4.a columna contando desde el final. -1 si la linea no se entiende.
    private int idDeLinea(String linea) {
        try {
            String[] c = linea.split(SEPARADOR, -1);
            return Integer.parseInt(c[c.length - COLUMNAS_FINALES].trim());
        } catch (RuntimeException e) {
            return -1;
        }
    }

    // Si el archivo no existe devuelve una lista vacia (primer arranque)
    private List<String> leerLineas() throws IOException {
        if (!Files.exists(archivo)) {
            return new ArrayList<>();
        }
        return new ArrayList<>(Files.readAllLines(archivo, StandardCharsets.UTF_8));
    }

    /*
    Escritura segura: primero se escribe un archivo temporal, se guarda una copia .bak del archivo
    anterior y solo al final se reemplaza el real. Asi, si algo falla a la mitad, no se pierden datos.
    */
    private void escribir(List<String> lineas) throws IOException {
        Files.createDirectories(archivo.toAbsolutePath().getParent());   // crea datos/ si no existe

        Path temporal = archivo.resolveSibling(archivo.getFileName() + ".tmp");
        Path copia = archivo.resolveSibling(archivo.getFileName() + ".bak");

        Files.write(temporal, lineas, StandardCharsets.UTF_8);
        if (Files.exists(archivo)) {
            Files.copy(archivo, copia, StandardCopyOption.REPLACE_EXISTING);
        }
        Files.move(temporal, archivo, StandardCopyOption.REPLACE_EXISTING);
    }

    private String mensaje(RuntimeException e) {
        return e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName();
    }
}
