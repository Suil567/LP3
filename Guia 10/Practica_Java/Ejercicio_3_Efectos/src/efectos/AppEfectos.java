package efectos;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class AppEfectos {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MarcoEfectos marco = new MarcoEfectos();
            marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            marco.setSize(480, 170);
            marco.setLocationRelativeTo(null);
            marco.setVisible(true);
        });
    }
}
