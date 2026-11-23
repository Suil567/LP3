package descuentos;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class AppDescuentos {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MarcoDescuentos marco = new MarcoDescuentos();
            marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            marco.setSize(520, 470);
            marco.setLocationRelativeTo(null);
            marco.setVisible(true);
        });
    }
}
