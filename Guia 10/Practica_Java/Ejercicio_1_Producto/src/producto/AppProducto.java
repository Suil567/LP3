package producto;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class AppProducto {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Producto producto = new Producto("Cuaderno A4", 8.50, 40, "Útiles escolares");
            MarcoProducto marco = new MarcoProducto(producto);
            marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            marco.pack();
            marco.setLocationRelativeTo(null);
            marco.setVisible(true);
        });
    }
}
