package notificaciones;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class AppNotificaciones {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MarcoNotificaciones marco = new MarcoNotificaciones();
            marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            marco.pack();
            marco.setLocationRelativeTo(null);
            marco.setVisible(true);
        });
    }
}
