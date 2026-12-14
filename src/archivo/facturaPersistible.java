package archivo;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import modelo.*;
import excepciones.*;
public class facturaPersistible implements percistible{
  private static final String SEP = "|";
  private final path route;
  private String ultimoError = null;
  private Factura factura;
  public facturaPersistible(String nombreArchivo, Factura f) throws FacturaVaciaException{
      if(f==null){throw new FacturaVaciaException("No se puede guardar una factura vacia");}
    this.nombreArchivo = nombreArchivo; this.factura = f;
  }
 public FacturaPersistible(String nombreArchivo) {
        this.ruta = Path.of(nombreArchivo);
 }
  public void setFactura(Factura factura) { this.factura = factura; }
  public Factura getFactura(){return factura;}
  public String getUltimoError() { return ultimoError; }

  
  public void guardarConExcepcion() throws PersistenciaException {
        ultimoError = "";
        if (factura == null) {
            ultimoError = "No hay una factura para guardar (use setFactura).";
            throw new PersistenciaException(ultimoError);
        }
        try (PrintWriter marquez = new PrintWriter(new FileWriter(ruta, true))) {
            marquez.println(factura.getNombreCliente().replace("|", "/") + "|"
                    + factura.getTelefono().replace("|", "/") + "|"
                    + factura.getMedioDePago().replace("|", "/") + "|"
                    + factura.getNumero() + "|"
                    + factura.getTotal() + "|"
                    + factura.getGanancia() + "|"
                    + factura.getDetalle().replace("\n", "\\n"));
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
        if (!new File(ruta).exists()) {
            ultimoError = "El archivo " + ruta + " no existe.";
            throw new PersistenciaException(ultimoError);
        }
        String ultima = null;
        try (BufferedReader lee = new BufferedReader(new FileReader(ruta))) {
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
        String[] p = ultima.split("\\|", -1);
        if (p.length != 7) {
            ultimoError = "La última línea está dañada: faltan campos.";
            throw new PersistenciaException(ultimoError);
        }
        try {
            factura = new Factura(p[0], p[1], p[2],
                    Integer.parseInt(p[3]), Integer.parseInt(p[4]),
                    Integer.parseInt(p[5]), p[6].replace("\\n", "\n"));
        } catch (NumberFormatException e) {
            ultimoError = "La última línea está dañada: número inválido.";
            throw new PersistenciaException(ultimoError, e);
        }
    }


    public void importarConExcepcion() throws PersistenciaException {
        ultimoError = "";
        try (PrintWriter pw = new PrintWriter(new FileWriter(ruta, false))) {
            for (Factura f : Factura.getRegistro()) {
                pw.println(f.getNombreCliente().replace("|", "/") + "|"
                        + f.getTelefono().replace("|", "/") + "|"
                        + f.getMedioDePago().replace("|", "/") + "|"
                        + f.getNumero() + "|"
                        + f.getTotal() + "|"
                        + f.getGanancia() + "|"
                        + f.getDetalle().replace("\n", "\\n"));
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

   
    public void exportarConExcepcion() throws PersistenciaException {
        ultimoError = "";
        if (!new File(ruta).exists()) {
            return; 
        List<Factura> leidas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            int numero = 0;
            while ((linea = br.readLine()) != null) {
                numero++;
                if (linea.isBlank()) continue;
                String[] p = linea.split("\\|", -1);
                if (p.length != 7) {
                    ultimoError = "Línea " + numero + " dañada: faltan campos.";
                    throw new PersistenciaException(ultimoError);
                }
                try {
                    leidas.add(new Factura(p[0], p[1], p[2],
                            Integer.parseInt(p[3]), Integer.parseInt(p[4]),
                            Integer.parseInt(p[5]), p[6].replace("\\n", "\n")));
                } catch (NumberFormatException e) {
                    ultimoError = "Línea " + numero + " dañada: número inválido.";
                    throw new PersistenciaException(ultimoError, e);
                }
            }
        } catch (IOException e) {
            ultimoError = "No se pudo leer el archivo " + ruta;
            throw new PersistenciaException(ultimoError, e);
        }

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

}
