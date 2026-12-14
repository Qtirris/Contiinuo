package archivo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import excepciones.*;
import modelo.*;

public class FacturaPersistible implements Persistible {
    private static final String SEP = "|";
    private final Path ruta;
    private String ultimoError = "";
    private Factura factura;

    public FacturaPersistible(String nombreArchivo, Factura f) throws FacturaVaciaException {
        if (f == null) {
            throw new FacturaVaciaException("No se puede guardar una factura vacia");
        }
        this.ruta = Path.of(nombreArchivo);
        this.factura = f;
    }

    public FacturaPersistible(String nombreArchivo) {
        this.ruta = Path.of(nombreArchivo);
    }

    public void setFactura(Factura factura) { this.factura = factura; }
    public Factura getFactura() { return factura; }
    public String getUltimoError() { return ultimoError; }

    public void guardarConExcepcion() throws PersistenciaException {
        ultimoError = "";
        if (factura == null) {
            ultimoError = "No hay una factura para guardar (use setFactura).";
            throw new PersistenciaException(ultimoError);
        }
        asegurarDirectorioPadre();
        try (PrintWriter marquez = new PrintWriter(new FileWriter(ruta.toFile(), true))) {
            marquez.println(formatearLinea(factura));
            if (marquez.checkError()) {
                ultimoError = "Error al escribir en el archivo " + ruta;
                throw new PersistenciaException(ultimoError);
            }
        } catch (IOException e) {
            ultimoError = "No se pudo abrir el archivo " + ruta;
            throw new PersistenciaException(ultimoError, e);
        }
    }

    public void cargarConExcepcion() throws PersistenciaException {
        ultimoError = "";
        if (!Files.exists(ruta)) {
            ultimoError = "El archivo " + ruta + " no existe.";
            throw new PersistenciaException(ultimoError);
        }
        String ultima = null;
        try (BufferedReader lee = new BufferedReader(new FileReader(ruta.toFile()))) {
            String linea;
            while ((linea = lee.readLine()) != null) {
                if (!linea.isBlank()) ultima = linea;
            }
        } catch (IOException e) {
            ultimoError = "No se pudo leer el archivo " + ruta;
            throw new PersistenciaException(ultimoError, e);
        }
        if (ultima == null) {
            ultimoError = "El archivo no tiene facturas guardadas.";
            throw new PersistenciaException(ultimoError);
        }
        factura = parsearFactura(ultima, "La última línea está dañada");
    }

    public void exportarConExcepcion() throws PersistenciaException {
        ultimoError = "";
        asegurarDirectorioPadre();
        try (PrintWriter pw = new PrintWriter(new FileWriter(ruta.toFile(), true))) {
            for (Factura f : Factura.getRegistro()) {
                if (f != null) {
                    pw.println(formatearLinea(f));
                }
            }
            if (pw.checkError()) {
                ultimoError = "Error al escribir en el archivo " + ruta;
                throw new PersistenciaException(ultimoError);
            }
        } catch (IOException e) {
            ultimoError = "No se pudo abrir el archivo " + ruta;
            throw new PersistenciaException(ultimoError, e);
        }
    }

    public void importarConExcepcion() throws PersistenciaException {
        ultimoError = "";
        if (!Files.exists(ruta)) {
            return;
        }
        List<Factura> leidas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ruta.toFile()))) {
            String linea;
            int numero = 0;
            while ((linea = br.readLine()) != null) {
                numero++;
                if (linea.isBlank()) continue;
                leidas.add(parsearFactura(linea, "Línea " + numero + " dañada"));
            }
        } catch (IOException e) {
            ultimoError = "No se pudo leer el archivo " + ruta;
            throw new PersistenciaException(ultimoError, e);
        }

        Factura.terminarDia();
        for (Factura f : leidas) {
            Factura.guardar(f);
        }
    }

    @Override
    public boolean guardar() {
        try { guardarConExcepcion(); return true; }
        catch (PersistenciaException e) { return false; }
    }

    @Override
    public boolean cargar() {
        try { cargarConExcepcion(); return true; }
        catch (PersistenciaException e) { return false; }
    }

    @Override
    public boolean importar() {
        try { importarConExcepcion(); return true; }
        catch (PersistenciaException e) { return false; }
    }

    @Override
    public boolean exportar() {
        try { exportarConExcepcion(); return true; }
        catch (PersistenciaException e) { return false; }
    }

    private void asegurarDirectorioPadre() throws PersistenciaException {
        Path padre = ruta.toAbsolutePath().getParent();
        if (padre != null) {
            try {
                Files.createDirectories(padre);
            } catch (IOException e) {
                ultimoError = "No se pudo crear el directorio para " + ruta;
                throw new PersistenciaException(ultimoError, e);
            }
        }
    }

    private String formatearLinea(Factura f) {
        String detalle = (f.getDetalle() == null) ? "" : f.getDetalle().replace("\r", "").replace("\n", "\\n");
        return limpiar(f.getNombreCliente()) + SEP
                + limpiar(f.getTelefono()) + SEP
                + limpiar(f.getMedioDePago()) + SEP
                + f.getNumero() + SEP
                + f.getTotal() + SEP
                + f.getGanancia() + SEP
                + detalle;
    }

    private String limpiar(String texto) {
        if (texto == null) return "";
        return texto.replace(SEP, "/").replace("\r", " ").replace("\n", " ");
    }

    private Factura parsearFactura(String linea, String prefijoError) throws PersistenciaException {
        String[] p = linea.split("\\" + SEP, -1);
        if (p.length != 7) {
            ultimoError = prefijoError + ": faltan campos.";
            throw new PersistenciaException(ultimoError);
        }
        try {
            int numero = Integer.parseInt(p[3].trim());
            int total = Integer.parseInt(p[4].trim());
            int ganancia = Integer.parseInt(p[5].trim());

            // Factura no tiene constructor de 7 parámetros ni setDetalle(),
            // por lo que el campo p[6] (detalle) no puede restaurarse sin modificar Factura.java.
            Factura f = new Factura(p[0], p[1], p[2]);
            f.setNumero(numero);
            f.setTotal(total);
            f.setGanancia(ganancia, 1);
            return f;
        } catch (NumberFormatException e) {
            ultimoError = prefijoError + ": número inválido.";
            throw new PersistenciaException(ultimoError, e);
        }
    }
}
