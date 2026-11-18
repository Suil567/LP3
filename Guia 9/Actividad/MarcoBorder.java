package esquemas;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;

public class MarcoBorder extends JFrame {

    public MarcoBorder(String titulo) {
        super(titulo);
        setLayout(new BorderLayout()); // 5 regiones

        add(new JButton("NORTH"), BorderLayout.NORTH);
        add(new JButton("SOUTH"), BorderLayout.SOUTH);
        add(new JButton("EAST"), BorderLayout.EAST);
        add(new JButton("WEST"), BorderLayout.WEST);
        add(new JButton("CENTER"), BorderLayout.CENTER);
    }
}
