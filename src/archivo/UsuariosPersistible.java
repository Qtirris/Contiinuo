package archivo;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import modelo.Persistible;

/**
 * Gestiona la persistencia y validación de credenciales de usuarios en datos/usuarios.txt usando HashMap.
 */
public class UsuariosPersistible implements Persistible {

    private static final String RUTA_USUARIOS = "datos/usuarios.txt";
    private static final String SEPARADOR = ";";
    public static final String CORREO_ADMIN_DEFECTO = "admin@contiinuo.com";
    public static final String CLAVE_ADMIN_DEFECTO = "admin1234";

    private final Path archivo;
    private final HashMap<String, String> credenciales;
    private final HashMap<String, String> nombres;
    private String ultimoError = "";
    private String correoBuscado = "";

    public UsuariosPersistible() {
        this(RUTA_USUARIOS);
    }

    public UsuariosPersistible(String ruta) {
        this.archivo = Path.of(ruta);
        this.credenciales = new HashMap<>();
        this.nombres = new HashMap<>();
        cargarOInicializar();
    }

    private void cargarOInicializar() {
        importar();
        if (credenciales.isEmpty()) {
            String admin = claveNormalizada(CORREO_ADMIN_DEFECTO);
            credenciales.put(admin, CLAVE_ADMIN_DEFECTO);
            nombres.put(admin, "Luis Ferney Rodriguez Sanabria");
            exportar();
        }
    }

    private String claveNormalizada(String correo) {
        return correo == null ? "" : correo.trim().toLowerCase();
    }

    private String limpiar(String texto) {
        if (texto == null) {
            return "";
        }
        return texto.replace(SEPARADOR, ",").replace("\r", " ").replace("\n", " ").trim();
    }

    public String getUltimoError() {
        return ultimoError;
    }

    public void setCorreoBuscado(String correo) {
        this.correoBuscado = claveNormalizada(correo);
    }

    public HashMap<String, String> getCredenciales() {
        return new HashMap<>(credenciales);
    }

    @Override
    public boolean guardar() {
        return exportar();
    }

    @Override
    public boolean cargar() {
        if (correoBuscado.isEmpty()) {
            ultimoError = "No se indicó el correo a buscar.";
            return false;
        }
        importar();
        return credenciales.containsKey(correoBuscado);
    }

    @Override
    public boolean importar() {
        ultimoError = "";
        credenciales.clear();
        nombres.clear();
        if (!Files.exists(archivo)) {
            return true;
        }
        try {
            List<String> lineas = Files.readAllLines(archivo, StandardCharsets.UTF_8);
            for (String linea : lineas) {
                if (linea.isBlank() || linea.startsWith("#")) {
                    continue;
                }
                String[] partes = linea.split(SEPARADOR, -1);
                if (partes.length >= 2) {
                    String correo = claveNormalizada(partes[0]);
                    String contrasena = partes[1];
                    String nombre = partes.length >= 3 ? partes[2].trim() : "Administrador";
                    if (!correo.isEmpty() && !contrasena.isEmpty()) {
                        credenciales.put(correo, contrasena);
                        nombres.put(correo, nombre.isEmpty() ? "Administrador" : nombre);
                    }
                }
            }
            return true;
        } catch (IOException e) {
            ultimoError = "No se pudo leer " + archivo + ": " + e.getMessage();
            return false;
        }
    }

    @Override
    public boolean exportar() {
        ultimoError = "";
        try {
            Path padre = archivo.toAbsolutePath().getParent();
            if (padre != null) {
                Files.createDirectories(padre);
            }
            List<String> lineas = new ArrayList<>();
            lineas.add("# correo;contrasena;nombre");
            for (String correo : credenciales.keySet()) {
                String clave = credenciales.get(correo);
                String nombre = nombres.getOrDefault(correo, "Administrador");
                lineas.add(limpiar(correo) + SEPARADOR + limpiar(clave) + SEPARADOR + limpiar(nombre));
            }
            Files.write(archivo, lineas, StandardCharsets.UTF_8);
            return true;
        } catch (IOException e) {
            ultimoError = "No se pudo guardar " + archivo + ": " + e.getMessage();
            return false;
        }
    }

    public boolean autenticar(String correo, String contrasena) {
        String clave = claveNormalizada(correo);
        if (clave.isEmpty() || contrasena == null) {
            return false;
        }
        String guardada = credenciales.get(clave);
        return guardada != null && guardada.equals(contrasena);
    }

    public boolean existeUsuario(String correo) {
        String clave = claveNormalizada(correo);
        return !clave.isEmpty() && credenciales.containsKey(clave);
    }

    public boolean registrarUsuario(String nombre, String correo, String contrasena) {
        String clave = claveNormalizada(correo);
        if (clave.isEmpty() || contrasena == null || contrasena.isEmpty() || existeUsuario(clave)) {
            return false;
        }
        credenciales.put(clave, contrasena);
        String nombreFinal = (nombre != null && !nombre.trim().isEmpty()) ? nombre.trim() : "Administrador";
        nombres.put(clave, nombreFinal);
        return exportar();
    }

    public boolean cambiarContrasena(String correo, String nuevaContrasena) {
        String clave = claveNormalizada(correo);
        if (!existeUsuario(clave) || nuevaContrasena == null || nuevaContrasena.isEmpty()) {
            return false;
        }
        credenciales.put(clave, nuevaContrasena);
        return exportar();
    }

    public String obtenerNombre(String correo) {
        String clave = claveNormalizada(correo);
        return nombres.getOrDefault(clave, "Administrador");
    }

    public boolean eliminarUsuario(String correo) {
        String clave = claveNormalizada(correo);
        if (clave.isEmpty() || !credenciales.containsKey(clave)) {
            return false;
        }
        credenciales.remove(clave);
        nombres.remove(clave);
        return exportar();
    }

    public List<String> obtenerCorreos() {
        return new ArrayList<>(credenciales.keySet());
    }
}
