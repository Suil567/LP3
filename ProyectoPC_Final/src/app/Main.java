package app;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import controlador.ControladorPC;
import vista.VentanaPrincipal;

// Punto de entrada del programa: ejecuta esta clase (Run As > Java Application).
public class Main {
    public static void main(String[] args) {
        // Toda la interfaz se crea en el hilo de eventos (EDT) con invokeLater
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); // aspecto del sistema
            } catch (Exception e) {
                // si falla, se usa el aspecto por defecto de Java
            }
            ControladorPC controlador = new ControladorPC();
            new VentanaPrincipal(controlador).setVisible(true);
        });
    }
}
