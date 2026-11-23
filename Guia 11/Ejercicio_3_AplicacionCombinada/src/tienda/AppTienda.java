package tienda;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class AppTienda {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MarcoTienda marco = new MarcoTienda();
            marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            marco.pack();
            marco.setLocationRelativeTo(null);
            marco.setVisible(true);
        });
    }
}
