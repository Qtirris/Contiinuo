package archivo;

import modelo.Persistible;
import modelo.Cliente;
import java.util.ArrayList;
import java.nio.file.Path;
import java.nio.file.Files;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.StandardCopyOption;

public class ClientesPersistible implements Persistible{
    private final Path archivo = Path.of("datos/clientes.txt");

    private Cliente cliente;
    private String telefonoBuscado;
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private String ultimoError = "";

    public void setCliente(Cliente cliente){
        this.cliente=cliente;
    }

    public Cliente getCliente(){
        return cliente;
    }

    public void setTelefonoBuscado(String telefono){
        this.telefonoBuscado = telefono;
    }

    public String getUltimoError(){
        return ultimoError;
    }

    public ArrayList<Cliente> getClientes(){
        return new ArrayList<>(clientes);
    }

    public void setClientes(ArrayList<Cliente> clientes){
        this.clientes=new ArrayList<>(clientes);
    }

    @Override
    public boolean importar(){

        ultimoError = "";
        ArrayList<Cliente> lista = new ArrayList<>();

        try {
            if (Files.notExists(archivo)){
                clientes = lista;
                return true;
            }

            for (String linea : Files.readAllLines(
                    archivo, StandardCharsets.UTF_8)){

                if (linea.trim().equals("")){
                    continue;
                }

                String[] datos = linea.split(";", -1);

                if (datos.length != 2){
                    ultimoError = "Datos de cliente invalidos";
                    return false;
                }

                Cliente c = new Cliente(datos[0], datos[1]);
                lista.add(c);
            }

            clientes = lista;
            return true;

        } catch (IOException | IllegalArgumentException e){
            ultimoError = e.getMessage();
            return false;
        }
    }
    @Override
    public boolean exportar() {

        ultimoError = "";
        ArrayList<String> lineas = new ArrayList<>();

        for (Cliente c : clientes) {
            if (c == null) {
                ultimoError = "Cliente invalido";
                return false;
            }

            lineas.add(c.toString());
        }

        try {
            Files.createDirectories(Path.of("datos"));

            Path temporal = Path.of("datos/clientes.tmp");

            Files.write(temporal, lineas, StandardCharsets.UTF_8);

            Files.move(temporal, archivo,
                    StandardCopyOption.REPLACE_EXISTING);

            return true;

        } catch (IOException e) {
            ultimoError = e.getMessage();
            return false;
        }
    }
    @Override
    public boolean guardar(){

        if (cliente == null){
            ultimoError = "No hay un cliente para guardar";
            return false;
        }

        if (!importar()){
            return false;
        }

        for (int i = 0; i < clientes.size(); i++){

            if (clientes.get(i).getTelefono()
                    .equals(cliente.getTelefono())){

                clientes.set(i, cliente);
                return exportar();
            }
        }

        clientes.add(cliente);
        return exportar();
    }

    @Override
    public boolean cargar(){

        cliente = null;

        if (!importar()){
            return false;
        }

        for (Cliente c : clientes){

            if (c.getTelefono().equals(telefonoBuscado)){
                cliente = c;
                return true;
            }
        }

        ultimoError = "Cliente no encontrado";
        return false;
    }




}
