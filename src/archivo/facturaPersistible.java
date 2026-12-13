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
  private String nombreArchivo;
  private Factura factura;
  private int contaFacturas=0;
  public facturaPersistible(String nombreArchivo, Factura f) throws FacturaVaciaException{
      if(f==null){throw new FacturaVaciaException("No se puede guardar una factura vacia");}
    this.nombreArchivo = nombreArchivo; this.factura = f;
  }
  @Override
  public boolean guardar() throws PersistenciaException {
  try(PrintWriter marquez = new PrintWriter(new FileWriter(nombreArchivo, true))){
      // por gabriel garcia marquez que es un escritor, originalidad ja
      for(int i = contaFacturas;i<registro.size();i++){
            marquez.println("FACTURA #" + (i + 1));
            marquez.println("Cliente: " + registro.get(i).getNombreCliente());
            marquez.println("Telefono: " + registro.get(i).getTelefono());
            marquez.println("Forma de pago: " + registro.get(i).getMedioDePago());
            marquez.println(registro.get(i).getDetalle());
            marquez.println("Total: $" + registro.get(i).getTotal());
            marquez.println("Ganancia: $" + registro.get(i).getGanancia());
            marquez.println("=".repeat(80));
            marquez.println();
            
      }
    if(marquez.checkError()){throw new PersistibleException("Error al guardar el archivo") ;}
    marquez.close();
    contaFacturas= registro.size();
    return true;
    }
  catch (IOException e){
    throw new PersistibleException("No se pudo abrir el archivo" + nombreArchivo,e);
    }
  }
}
