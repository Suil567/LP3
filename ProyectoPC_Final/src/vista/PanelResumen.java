package vista;

import java.awt.Color;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import controlador.ControladorPC;
import observer.Observador;

// Segunda vista que observa a la configuración: muestra subtotal, consumo y compatibilidad.
// Solo MUESTRA lo que el controlador le dice (no calcula nada).
@SuppressWarnings("serial")
public class PanelResumen extends JPanel implements Observador {
    private final ControladorPC controlador;
    private final JLabel lblSubtotal = new JLabel();
    private final JLabel lblConsumo = new JLabel();
    private final JLabel lblCompatibilidad = new JLabel();

    public PanelResumen(ControladorPC controlador) {
        this.controlador = controlador;
        setLayout(new GridLayout(3, 2, 10, 6));
        setBorder(BorderFactory.createTitledBorder("Resumen de la configuración"));
        add(new JLabel("Subtotal:"));
        add(lblSubtotal);
        add(new JLabel("Consumo eléctrico estimado:"));
        add(lblConsumo);
        add(new JLabel("Compatibilidad:"));
        add(lblCompatibilidad);

        controlador.observarConfiguracion(this); // alta como observador
        actualizar();
    }

    @Override
    public void actualizar() {
        lblSubtotal.setText(Formato.dinero(controlador.getSubtotal()));
        lblConsumo.setText(controlador.getConsumo() + " W");
        List<String> problemas = controlador.getProblemas();
        if (problemas.isEmpty()) {
            lblCompatibilidad.setText("Todo compatible");
            lblCompatibilidad.setForeground(new Color(0, 130, 0));
        } else {
            lblCompatibilidad.setText("<html>" + String.join("<br>", problemas).replace("<", "&lt;") + "</html>");
            lblCompatibilidad.setForeground(Color.RED);
        }
    }

    public void desconectar() {
        controlador.dejarDeObservarConfiguracion(this); // baja como observador
    }
}
