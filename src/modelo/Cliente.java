package modelo;

public class Cliente {
    private String nombre;
    private String telefono;

    public Cliente(String nombre, String telefono){
        // Se añaden condiciones para evitar que se registren nombre o telefonos vacios y con espacios.
        if (nombre == null || nombre.trim().equals(" ")){
            throw new IllegalArgumentException("Nombre inválido");
        }

        if ( telefono == null || telefono.trim().equals(" ")){
            throw new IllegalArgumentException("Telefono Invalido");
        }
        this.nombre=nombre.trim();
        this.telefono=telefono.trim();
    }

    public String getNombre(){
        return nombre;
    }

    public String getTelefono(){
        return telefono;
    }
}
