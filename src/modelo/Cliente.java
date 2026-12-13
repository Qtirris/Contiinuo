package modelo;

public class Cliente {
    private String nombre;
    private String telefono;

    public Cliente(String nombre, String telefono){
        // Se añaden condiciones para evitar que se registren nombre o telefonos vacios y con espacios.
        if (nombre == null || nombre.trim().equals("")){
            throw new IllegalArgumentException("Nombre inválido");
        }

        if ( telefono == null || telefono.trim().equals("")){
            throw new IllegalArgumentException("Telefono Invalido");
        }

        if (nombre.contains(";") || telefono.contains(";") || nombre.contains("\n") || telefono.contains("\n")
        || nombre.contains("\r") || telefono.contains("\r")){
            throw new IllegalArgumentException("Caracter no permitido");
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

    @Override
    //Se retornan los datos en un formato especifico para luego guardarlo, para luego guardarlo en un archivo .txt
    public String toString(){
        return nombre + ";" + telefono;
    }
}
