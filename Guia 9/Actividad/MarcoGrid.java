package esquemas;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;

public class MarcoGrid extends JFrame {

    public MarcoGrid(String titulo) {
        super(titulo);
        setLayout(new GridLayout(3, 2)); // 3 filas y 2 columnas

        for (int i = 1; i <= 6; i++) {
            add(new JButton("Boton " + i));
        }
    }
}
