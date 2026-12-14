package servicio;

import java.util.ArrayList;

import modelo.Consola;
import modelo.Factura;
import modelo.Producto;
import modelo.Sonido;
import modelo.Varios;
import excepciones.DatoInvalidoException;
import excepciones.ProductoDuplicadoException;
import excepciones.ProductoNoEncontradoException;
import modelo.Cliente;
import archivo.ClientesPersistible;
import archivo.FacturaPersistible;
import archivo.ProductoPersistible;
import archivo.UsuariosPersistible;
import excepciones.FacturaVaciaException;
import excepciones.PersistenciaException;

// Tienda: las REGLAS del negocio y la coordinación.
// REGLA DE ORO: Tienda NUNCA lee (no hay Scanner) y NUNCA imprime (no hay println).
//   - Recibe los datos de cada operación como parámetros.
//   - Devuelve un texto, un boolean o un objeto.
//   - Lo que puede fallar devuelve un String con el motivo, o null si todo salió bien.
// Los productos se identifican por su ID (único), porque puede haber varios con nombres parecidos.
public class Tienda {

    // La cuadrícula del inventario tiene 5 columnas (debe coincidir con Inventario.COLUMNAS).
    private static final int COLUMNAS = 5;

    private Inventario inventario;
    private Caja caja;
    private Contabilidad contabilidad;
    private UsuariosPersistible usuarios;
    private int consecutivoFactura;
    private String ultimoComprobante;   // texto de la última compra de mercancía
    private String ultimaFactura;       // texto de la última factura cerrada

    public Tienda() {
        this.inventario = new Inventario();
        this.caja = new Caja();
        // Contabilidad todavía pide un Scanner en su constructor, pero solo lo usa en su viejo
        // mostrarMenu(), que ya no se llama (el menú está en Main). Por eso se le pasa null.
        this.contabilidad = new Contabilidad(this.caja, this.inventario, null);
        this.usuarios = new UsuariosPersistible();
        this.consecutivoFactura = 1;
        this.ultimoComprobante = "";
        this.ultimaFactura = "";
    }

    public Inventario getInventario() { return inventario; }
    public Caja getCaja() { return caja; }
    public int getConsecutivoFactura() { return consecutivoFactura; }
    public String ultimoComprobante() { return ultimoComprobante; }
    public String ultimaFactura() { return ultimaFactura; }

    // ======================================================================
    //  ÚNICO LUGAR que habla de lo que devuelve Inventario.buscarPorNombre.
    //  Esa búsqueda es PARCIAL (contiene el texto) e ignora mayúsculas.
    //  Devuelve null si el texto está vacío; aquí lo convertimos en lista vacía.
    // ======================================================================

    //Se implementa este nuevo metodo para no repetir codigo debido a los cambios de la clase inventario

    private Producto buscarProducto(int id){
        try {
            return inventario.buscarPorId(id);
        } catch (ProductoNoEncontradoException e) {
            return null;
        }
    }


    private ArrayList<Producto> coincidencias(String nombre) {
        ArrayList<Producto> lista = inventario.buscarPorNombre(nombre);
        if (lista == null) {
            return new ArrayList<>();
        }
        return lista;
    }

    // Devuelve el ID del producto: 0 si no hay ninguno, -1 si hay varios
    // (entonces Main muestra la lista y pide el ID).
    public int idPorNombre(String nombre) {
        ArrayList<Producto> lista = coincidencias(nombre);
        if (lista.size() == 0) {
            return 0;
        }
        if (lista.size() > 1) {
            return -1;
        }
        return lista.get(0).getID();
    }

    // Texto con todos los productos que coinciden (cada uno con su ID). null si no hay.
    public String listarPorNombre(String nombre) {
        ArrayList<Producto> lista = coincidencias(nombre);
        if (lista.size() == 0) {
            return null;
        }
        String texto = "";
        for (int i = 0; i < lista.size(); i++) {
            texto += lista.get(i) + "\n";
        }
        return texto;
    }

    // ---------- REGISTRAR PRODUCTO ----------
    // tipo: 1 Consola, 2 Sonido, 3 Varios.
    // Cada subclase pide sus datos en tres arreglos (Main los arma):
    //   textos   = Consola {nombre, ubicación, plataforma}
    //              Sonido  {nombre, ubicación, marca}
    //              Varios  {nombre, ubicación, marca, especificación}
    //   numeros  = {costo, ganancia mínima, stock, stock mínimo, (potencia solo en Sonido)}
    //   banderas = Consola {original, chipeada, portátil}
    //              Sonido  {original, micrófono, batería}
    //              Varios  {original}
    // subtipo: la clase de sonido (1 a 5) o de varios (1 a 6). En Consola no se usa.
    // Este es el ÚNICO lugar donde se decide qué subclase crear (la garantía la pone cada subclase).
    public String registrarProducto(int tipo, String[] textos, int[] numeros, boolean[] banderas, int subtipo) {
        if (textos[0] == null || textos[0].trim().isEmpty()) {
            return "El nombre no puede estar vacío.";
        }
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] < 0) {
                return "Datos inválidos: ningún número puede ser negativo.";
            }
        }
        if (inventario.estaLleno()) {
            return "El inventario está lleno.";
        }

        Producto p;
        switch (tipo) {
            case 1:
                p = new Consola(textos, numeros, banderas);
                break;
            case 2:
                if (subtipo < 1 || subtipo > Sonido.tipoSonido.values().length) {
                    return "Clase de sonido no válida.";
                }
                p = new Sonido(textos, numeros, banderas, Sonido.tipoSonido.values()[subtipo - 1]);
                break;
            case 3:
                if (subtipo < 1 || subtipo > Varios.tipoVarios.values().length) {
                    return "Clase de producto no válida.";
                }
                p = new Varios(textos, numeros, banderas[0], Varios.tipoVarios.values()[subtipo - 1]);
                break;
            default:
                return "Tipo de producto no válido.";
        }
        try {
            if (!inventario.registrarProducto(p)) {
                return "No se pudo registrar el producto.";
            }
            guardarProductos();
            return null;

        } catch (DatoInvalidoException | ProductoDuplicadoException e) {
            return e.getMessage();
        }
    }

    // ---------- REPONER STOCK (por ID) ----------
    public String reponerProducto(int id, int cantidad, int costoUnitario, String proveedor) {
        Producto p = buscarProducto(id);
        if (p == null) {
            return "Ese producto no existe.";
        }
        if (cantidad <= 0 || costoUnitario <= 0) {
            return "La cantidad y el costo deben ser mayores que 0.";
        }

        int costoAnterior = p.getCostoCompra();   // se guarda ANTES de cambiarlo, para comparar
        p.reponer(cantidad);
        p.setCostoCompra(costoUnitario);

        String texto = "=== COMPROBANTE DE COMPRA ===\n"
                + "Proveedor: " + proveedor + "\n"
                + "Producto: " + p.getNombre() + "\n"
                + "Cantidad: " + cantidad + "\n"
                + "Costo por unidad: $" + costoUnitario + "\n"
                + "Total: $" + (cantidad * costoUnitario) + "\n"
                + "Stock actual: " + p.getStock();
        if (costoUnitario > costoAnterior) {
            texto += "\nOJO: el costo subió. Conviene revisar la ganancia mínima.";
        }
        this.ultimoComprobante = texto;
        guardarProductos();
        return null;
    }

    // ---------- RETIRAR PRODUCTO (por ID) ----------
    public boolean retirarProducto(int id){
        try {
            boolean eliminado = inventario.retirarProducto(id);
            if (eliminado) {
                guardarProductos();
            }
            return eliminado;
        } catch (ProductoNoEncontradoException e) {
            return false;
        }
    }

    // ---------- VENTA ----------
    // Devuelve la Factura, o null si el medio de pago no es válido (no se fía).
    public Factura iniciarVenta(String cliente, String telefono, int medio) {

    String pago;

    switch (medio) {

        case 1:
            pago = "Efectivo";
            break;

        case 2:
            pago = "Nequi";
            break;

        case 3:
            pago = "Transferencia";
            break;

        case 4:
            pago = "Otros";
            break;

        default:
            return null;
    }
    return new Factura(cliente, telefono, pago);
}

    public String agregarItem(Factura factura, int id, int cantidad, int precioFinal) {
        Producto p = buscarProducto(id);
        if (p == null) {
            return "Ese producto no existe.";
        }
        if (cantidad <= 0) {
            return "La cantidad debe ser mayor que 0.";
        }
        if (p.getStock() < cantidad) {
            return "Stock insuficiente. Disponibles: " + p.getStock();
        }
        if (precioFinal < p.getPrecioMinimo()) {
            return "Precio muy bajo. El mínimo es " + p.getPrecioMinimo();
        }
        // OJO: Factura.agregarItem YA descuenta el stock (llama a p.registrarVenta).
        // Por eso aquí NO se llama a p.descontar: se restaría dos veces.
        factura.agregarItem(p, cantidad, precioFinal);
        return null;
    }

    // true si el producto llegó al stock mínimo o quedó por debajo.
    public boolean alertaReposicion(int id) {
        Producto p = buscarProducto(id);
        return p != null && !p.hayStockSobra();
    }


    // Cierra la venta: la registra en Caja y avanza el consecutivo. Devuelve error o null.
    public String cerrarVenta(Factura factura) {
        if (factura.getNumero() == 0) {
            return "No se agregaron productos. Venta cancelada.";
        }
        // El texto de la factura se arma con los getters de Factura.
        this.ultimaFactura = "======= FACTURA #" + consecutivoFactura + " =======\n"
                + "Cliente: " + factura.getNombreCliente() + "\n"
                + "Telefono: " + factura.getTelefono() + "\n"
                + "Forma de pago: " + factura.getMedioDePago() + "\n"
                + factura.getDetalle() + "\n"
                + "Total a pagar: $" + factura.getTotal();
        caja.registrarVenta(factura);
        consecutivoFactura++;
        guardarCliente(factura);
        guardarProductos();
        guardarFactura(factura);
        return null;
    }

    // ---------- BUSCAR ----------
    // Búsqueda por parte del nombre, sin importar mayúsculas (la hace Inventario con contains).
    public String buscarPorTexto(String texto) {
        String lista = listarPorNombre(texto);
        if (lista == null) {
            return "Sin coincidencias.";
        }
        return lista;
    }

    // Detalle completo de un producto. Aquí está el POLIMORFISMO: p.detalle() lo responde
    // cada subclase a su manera y nadie pregunta de qué tipo es.  null si no existe.
    public String detalleProducto(int id) {
        Producto p = buscarProducto(id);
        if (p == null) {
            return null;
        }
        return p + "\n" + p.detalle() + "\nGarantía: " + p.getGarantia() + " meses";
    }

    public boolean cambiarUbicacion(int id, String nueva) {
        Producto p = buscarProducto(id);
        if (p == null) {
            return false;
        }
        boolean cambiado = p.setUbicacion(nueva);
        if (cambiado) {
            guardarProductos();
        }
        return cambiado;
    }

    // ---------- CUADRÍCULA ----------
    // El usuario escribe fila y columna desde 1. La casilla (fila, columna) es la posición
    // (fila - 1) * COLUMNAS + (columna - 1) dentro de la lista del inventario.
    public String cuadricula() {
        return inventario.revisarStock();
    }

    private Producto productoEn(int fila, int columna) {
        if (fila < 1 || columna < 1 || columna > COLUMNAS) {
            return null;
        }
        return inventario.getProducto((fila - 1) * COLUMNAS + (columna - 1));
    }

    public String consultarCasilla(int fila, int columna) {
        Producto p = productoEn(fila, columna);
        if (p == null) {
            return null;   // casilla libre o posición que no existe
        }
        return p + "\n" + p.detalle() + "\nGarantía: " + p.getGarantia() + " meses";
    }

    public String reponerEnCasilla(int fila, int columna, int cantidad, int costoUnitario, String proveedor) {
        Producto p = productoEn(fila, columna);
        if (p == null) {
            return "Esa casilla está libre.";
        }
        return reponerProducto(p.getID(), cantidad, costoUnitario, proveedor);
    }
    public boolean retirarDeCasilla(int fila, int columna){
        Producto p = productoEn(fila, columna);

        return p != null && retirarProducto(p.getID());
    }

    // ---------- LISTAS Y REPORTES ----------
    public String listaDeCompras() {
        // Se recorre el inventario y se anotan los que llegaron al stock mínimo o están por debajo.
        String lista = "";
        for (int i = 0; i < inventario.getCantidadProductos(); i++) {
            Producto p = inventario.getProducto(i);
            if (p != null && !p.hayStockSobra()) {
                lista += "\t--" + p.getNombre() + "\n";
            }
        }
        if (lista.isEmpty()) {
            return "No hay productos por agotarse.";
        }
        return "=== LISTA DE COMPRAS ===\nEstá por agotarse:\n" + lista;
    }

    public String cierreDelDia() {
        return caja.resumenDelDia();
    }


    //Permite actualizar y guardar el cliente de forma automática en "clientes.txt" aprovechando los datos del comprador que estan en factura.
    private void guardarCliente(Factura factura){

        try {
            Cliente cliente = new Cliente(
                    factura.getNombreCliente(),
                    factura.getTelefono());

            ClientesPersistible cp = new ClientesPersistible();

            cp.setCliente(cliente);

            if(!cp.guardar()){
                ultimaFactura += "\nAviso: " + cp.getUltimoError();
            }

        } catch (IllegalArgumentException e){
            ultimaFactura += "\nAviso: " + e.getMessage();
        }
    }

    // ---------- CONTABILIDAD ----------
    // Cada reporte devuelve un texto. Tienda se lo pide a Contabilidad (o a Caja) y Main lo imprime.
    public String resumenContable() {
        return contabilidad.generarResumenGeneral();
    }

    public String reporteMasVendido() {
        return contabilidad.generarReporteProductos();
    }

    public String reporteMenosVendido() {
        return contabilidad.generarReporteProductosMenosVendidos();
    }

    public String reporteMasRentable() {
        return contabilidad.generarReporteProductosMasRentables();
    }

    public String reporteMedioDePago() {
        return contabilidad.generarReporteVentasPorMedioPago();
    }

    public String totalVendido() {
        return "Total vendido: $" + caja.getTotalVendido();
    }

    public String gananciaTotal() {
        return "Ganancias: $" + caja.getGananciaTotal();
    }

    // ---------- PERSISTENCIA GENERAL ----------
    public String cargarDatos() {
        StringBuilder avisos = new StringBuilder();

        ProductoPersistible pp = new ProductoPersistible(ProductoPersistible.RUTA_POR_DEFECTO);
        if (pp.importar()) {
            for (Producto p : pp.getProductos()) {
                try {
                    inventario.registrarProducto(p);
                } catch (DatoInvalidoException | ProductoDuplicadoException e) {
                    avisos.append("- Producto omitido: ").append(e.getMessage()).append("\n");
                }
            }
            if (!pp.getErrores().isEmpty()) {
                avisos.append("Se omitieron ")
                      .append(pp.getErrores().size())
                      .append(" líneas dañadas en productos.\n");
            }
        } else if (!pp.getUltimoError().isEmpty()) {
            avisos.append("Productos: ").append(pp.getUltimoError()).append("\n");
        }

        FacturaPersistible fp = new FacturaPersistible("datos/facturas.txt");
        try {
            fp.importarConExcepcion();
            for (Factura f : Factura.getRegistro()) {
                caja.registrarVenta(f);
            }
            consecutivoFactura = Factura.cantidadRegistros() + 1;
        } catch (PersistenciaException e) {
            avisos.append("Facturas: ").append(e.getMessage()).append("\n");
        }

        return avisos.length() == 0 ? null : avisos.toString().trim();
    }

    public boolean guardarProductos() {
        ProductoPersistible pp = new ProductoPersistible(ProductoPersistible.RUTA_POR_DEFECTO);
        pp.setProductos(inventario.getProductos());
        return pp.exportar();
    }

    private void guardarFactura(Factura factura) {
        if (factura == null) {
            return;
        }
        try {
            FacturaPersistible fp = new FacturaPersistible("datos/facturas.txt", factura);
            fp.guardarConExcepcion();
        } catch (FacturaVaciaException | PersistenciaException e) {
            ultimaFactura += "\nAviso al guardar factura: " + e.getMessage();
        }
    }

    // ---------- USUARIOS / SESIÓN ----------
    public boolean autenticarUsuario(String correo, String contrasena) {
        return usuarios.autenticar(correo, contrasena);
    }

    public boolean existeUsuario(String correo) {
        return usuarios.existeUsuario(correo);
    }

    public boolean registrarUsuario(String nombre, String correo, String contrasena) {
        return usuarios.registrarUsuario(nombre, correo, contrasena);
    }

    public boolean cambiarContrasenaUsuario(String correo, String nuevaContrasena) {
        return usuarios.cambiarContrasena(correo, nuevaContrasena);
    }

    public String obtenerNombreUsuario(String correo) {
        return usuarios.obtenerNombre(correo);
    }

    public boolean eliminarUsuario(String correo) {
        return usuarios.eliminarUsuario(correo);
    }

    public java.util.List<String> obtenerCorreosUsuarios() {
        return usuarios.obtenerCorreos();
    }

    public String toString() {
        return "Tienda [próxima factura #" + consecutivoFactura + "]";
    }
}