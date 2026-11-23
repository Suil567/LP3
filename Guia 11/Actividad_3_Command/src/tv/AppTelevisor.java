package tv;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class AppTelevisor {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaControlRemoto ventana = new VentanaControlRemoto();
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.pack();
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
