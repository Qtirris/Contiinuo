package modelo;

public interface Persistible {

    public boolean guardar(); //Guarda una sola cosa (Producto, factura, etc)

    public boolean cargar(); //Carga una sola cosa (Producto, factura, etc)

    public boolean importar(); //Guarda todo el conjunto

    public boolean exportar(); //Carga todo el conjunto
    
}