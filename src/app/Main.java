
import interfaz.VentanaLogin;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import servicio.Tienda;

public class Main {

    public static void main(String[] args) {

        Thread.setDefaultUncaughtExceptionHandler((hilo, error) -> {
            error.printStackTrace();
            SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(
                null,
                "Ocurrió un error inesperado:\n" + error.getMessage(),
                "Error inesperado",
                JOptionPane.ERROR_MESSAGE
            ));
        });

        // Establecer el aspecto visual del sistema
        try {
            UIManager.setLookAndFeel(
                UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception e) {
            // Se usa el LookAndFeel por defecto si falla
        }

        Tienda tienda = new Tienda();
        String avisoCarga = tienda.cargarDatos();

        // Iniciar toda la interfaz gráfica
        SwingUtilities.invokeLater(() -> {
            if (avisoCarga != null && !avisoCarga.isEmpty()) {
                JOptionPane.showMessageDialog(
                    null,
                    avisoCarga,
                    "Aviso al cargar datos",
                    JOptionPane.WARNING_MESSAGE
                );
            }
            VentanaLogin login = new VentanaLogin(tienda);
            login.setVisible(true);
        });
    }
}