package interfaz;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class main {

public static void main(String[] args) {

    // Establecer el aspecto visual del sistema
    try {
        UIManager.setLookAndFeel(
            UIManager.getSystemLookAndFeelClassName()
        );
    } catch (Exception e) {
        System.err.println("No se pudo establecer el diseño visual.");
    }

    // Iniciar toda la interfaz gráfica
    SwingUtilities.invokeLater(() -> {

        VentanaLogin login = new VentanaLogin();
        login.setVisible(true);

    });
}

}