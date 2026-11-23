package tienda;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

// Observador: guarda una línea por cada notificación del carrito
public class RegistroEventos extends JPanel implements ObservadorCarrito {

    private final JTextArea area = new JTextArea(12, 24);

    public RegistroEventos() {
        super(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Notificaciones (Observer)"));
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(220, 200));
        add(scroll, BorderLayout.CENTER);
    }

    @Override
    public void carritoActualizado(Carrito carrito, String evento) {
        String hora = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        area.append(hora + "  " + evento + "\n");
        area.setCaretPosition(area.getDocument().getLength());
    }
}
