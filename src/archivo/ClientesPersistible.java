package archivo;

import modelo.Persistible;
import modelo.Cliente;
import java.util.ArrayList;
import java.nio.file.Path;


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
    public boolean guardar() {
        return false;
    }

    @Override
    public boolean cargar() {
        return false;
    }

    @Override
    public boolean importar() {
        return false;
    }

    @Override
    public boolean exportar() {
        return false;
    }
}
