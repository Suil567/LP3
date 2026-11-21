package reproductor;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class AppReproductor {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MarcoReproductor marco = new MarcoReproductor();
            marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            marco.setSize(420, 190);
            marco.setLocationRelativeTo(null);
            marco.setVisible(true);
        });
    }
}
