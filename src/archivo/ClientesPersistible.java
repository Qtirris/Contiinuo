package archivo;

import modelo.Persistible;

public class ClientesPersistible implements Persistible{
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
