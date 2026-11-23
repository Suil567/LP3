package notificaciones;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.JCheckBox;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

// Vista de un usuario: casilla para suscribirse/desuscribirse y su bandeja de notificaciones
public class PanelUsuario extends JPanel {

    private final Usuario usuario;
    private final JCheckBox chkSuscrito = new JCheckBox("Suscrito", true);
    private final JTextArea bandeja = new JTextArea(10, 22);

    public PanelUsuario(Usuario usuario, CentroNotificaciones centro, Runnable alCambiarSuscripcion) {
        this.usuario = usuario;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder(usuario.getNombre()));

        bandeja.setEditable(false);
        bandeja.setLineWrap(true);
        bandeja.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(bandeja);
        scroll.setPreferredSize(new Dimension(230, 200));

        add(chkSuscrito, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // Suscripción dinámica: al marcar o desmarcar se llama a suscribir() o desuscribir()
        chkSuscrito.addActionListener(e -> {
            if (chkSuscrito.isSelected()) {
                centro.suscribir(usuario);
            } else {
                centro.desuscribir(usuario);
            }
            alCambiarSuscripcion.run();
        });
    }

    public void refrescar() {
        StringBuilder sb = new StringBuilder();
        for (Notificacion n : usuario.getRecibidas()) {
            sb.append(n).append("\n");
        }
        bandeja.setText(sb.toString());
        bandeja.setCaretPosition(bandeja.getDocument().getLength());
    }
}
