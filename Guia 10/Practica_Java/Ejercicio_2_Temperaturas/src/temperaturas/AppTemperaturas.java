package temperaturas;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class AppTemperaturas {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MarcoTemperaturas marco = new MarcoTemperaturas();
            marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            marco.pack();
            marco.setLocationRelativeTo(null);
            marco.setVisible(true);
        });
    }
}
