package modelo;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;


public class Factura{
  private static ArrayList<Factura> registro = new ArrayList<>();
  private String nombreCliente;
  private int numeroProductos=0;
  private String telefono;
  private int total=0;
  private int ganancia=0;
  private String medioDePago;
  private String detalle="";
  private static int contaFacturas =0;
// atributos de la claseeeeeee
  //cambiarlas de estaticas tipo string a tipo facturas, mirar a futuro..........o ya
  // el atributo detalle es para almacenar los productos en el metodo de agregaritem para que luego se impriman en la factura
  public Factura(String nombreCliente,String telefono,String medioDePago){
    this.nombreCliente = nombreCliente;
    this.medioDePago=medioDePago;
    this.telefono=telefono;
  }

  //getters y setters
  public static ArrayList<Factura> getRegistro(){return new ArrayList<>(Registro);}
  public String getNombreCliente(){return this.nombreCliente;}
  public String getTelefono(){return this.telefono;}
  public void setNumero(int nuevoNumero){this.numeroProductos=nuevoNumero;}
  public int getNumero(){return this.numeroProductos;}
  public void setTotal(int nuevoTotal){this.total+=nuevoTotal;}
  public int getTotal(){return this.total;}
  public void setGanancia(int gananciaProducto,int cantidad){this.ganancia+=gananciaProducto*cantidad;}
  public int getGanancia(){return this.ganancia;}
  public String getMedioDePago(){return this.medioDePago;}
  public String getDetalle(){return this.detalle;}

  public void agregarItem(Producto punto,int canti, int precioVenta){//me acorde de vectores :v
    if (punto == null) {
        throw new IllegalArgumentException("Producto inválido.");
    }

    if (canti <= 0) {
        throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
    }

    if (canti > punto.getStock()) {
        throw new IllegalArgumentException("No hay suficiente stock disponible.");
    }

    if (precioVenta < 0) {
         throw new IllegalArgumentException("Precio inválido.");
    }

    int totalProducto = precioVenta * canti;

    int gananciaProducto = punto.calcularGanancia(precioVenta) * canti;

    detalle += "-" + punto.getNombre()
            + " ---- (" + canti + ")"
            + " $ " + precioVenta + " c/u ---->"
            + " $" + totalProducto + "\n";

    numeroProductos += canti;
    total += totalProducto;

    setGanancia(punto.calcularGanancia(precioVenta), canti);

    punto.registrarVenta(canti);

    punto.registrarGanancia(gananciaProducto);
  } 

  public String imprimir(){
    /*
    System.out.println("Cliente: " + this.nombreCliente);
    System.out.println("Telefono: " + this.telefono);
    System.out.println("Forma de pago: " + this.medioDePago);
    System.out.println(this.detalle);
    System.out.println("Total a pagar: $"+ this.total);
    */
    return "Cliente: " + nombreCliente + "\nTelefono: " + telefono + "\nForma de pago: "+ medioDePago + "\n" + detalle + "\nTotal a pagar: $"+ this.total ;
  }
  //se utiliza para poder llamar al atributo de la subclase seleccionado 
  public static int cantidadRegistros(){
        return registro.size();
    }
  public static void guardar(Factura r){
      registro.add(r);
        
    }
  public static void terminarDia(){
    registro.clear();
    vaciarArchivo("registro.txt");
    contaFacturas=0;
  }
  public static Factura getposition(int eleccion){return registro.get(eleccion - 1);}
public String guardaArchivo(){
  try(PrintWriter marquez = new PrintWriter(new FileWriter("registro.txt", true))){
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
    if(marquez.checkError()){return "Error al escribir en el archivo";}
    marquez.close();
    contaFacturas= registro.size();
    return "Archivos guardados correctamente";
    }
  catch (IOException e){
    return "Error al guardar el archivo";
    }
  }
public static String vaciarArchivo(String nombre){
  try{
  PrintWriter eliminador = new PrintWriter(nombre);
  eliminador.close();
  return "el archivo se elimino exitosamente";
  }
catch(IOException e){
  return "error al borrar el archivo";
}
  
  }
}
