package esquemas;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;

public class MarcoFlow extends JFrame {

    public MarcoFlow(String titulo) {
        super(titulo);
        setLayout(new FlowLayout()); // de izquierda a derecha, salta de linea

        for (int i = 1; i <= 7; i++) {
            add(new JButton("Boton " + i));
        }
    }
}
