package vista;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import controlador.ControladorPC;
import excepciones.DatoInvalidoException;
import observer.Observador;

// Pestaña 3: elegir el descuento (Strategy), ver la cotización y exportarla a un archivo.
// También es un Observador: se actualiza sola cuando cambia la configuración o el descuento.
@SuppressWarnings("serial")
public class PanelCotizacion extends JPanel implements Observador {
    private static final String OPCION_OTROS = "Otros descuentos (personalizado)...";

    private final ControladorPC controlador;
    private final VentanaPrincipal ventana;
    private final JComboBox<String> comboDescuentos = new JComboBox<>();
    private final JTextArea areaCotizacion = new JTextArea();
    private final JLabel lblDescuentoActivo = new JLabel();
    private final JLabel lblSubtotal = new JLabel();
    private final JLabel lblDescuento = new JLabel();
    private final JLabel lblTotal = new JLabel();

    public PanelCotizacion(ControladorPC controlador, VentanaPrincipal ventana) {
        this.controlador = controlador;
        this.ventana = ventana;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- arriba: elegir el descuento ---
        DefaultComboBoxModel<String> opciones = new DefaultComboBoxModel<>();
        for (String nombre : controlador.getNombresEstrategias()) {
            opciones.addElement(nombre);
        }
        opciones.addElement(OPCION_OTROS);
        comboDescuentos.setModel(opciones);
        JButton btnAplicar = new JButton("Aplicar descuento");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT));
        arriba.add(new JLabel("Tipo de descuento:"));
        arriba.add(comboDescuentos);
        arriba.add(btnAplicar);
        arriba.add(lblDescuentoActivo);

        // --- centro: texto de la cotización ---
        areaCotizacion.setEditable(false);
        areaCotizacion.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        // --- abajo: totales + botón exportar ---
        lblTotal.setFont(lblTotal.getFont().deriveFont(Font.BOLD, 18f));
        JPanel totales = new JPanel(new GridLayout(3, 2, 10, 4));
        totales.setBorder(BorderFactory.createTitledBorder("Totales"));
        totales.add(new JLabel("Subtotal:"));
        totales.add(lblSubtotal);
        totales.add(new JLabel("Descuento:"));
        totales.add(lblDescuento);
        totales.add(new JLabel("TOTAL A PAGAR:"));
        totales.add(lblTotal);
        JButton btnExportar = new JButton("Exportar cotización...");
        JPanel abajo = new JPanel(new BorderLayout(10, 0));
        abajo.add(totales, BorderLayout.CENTER);
        abajo.add(btnExportar, BorderLayout.EAST);

        add(arriba, BorderLayout.NORTH);
        add(new JScrollPane(areaCotizacion), BorderLayout.CENTER);
        add(abajo, BorderLayout.SOUTH);

        btnAplicar.addActionListener(e -> aplicarDescuento());
        btnExportar.addActionListener(e -> ventana.accionExportar());

        controlador.observarConfiguracion(this); // alta como observador
        actualizar();
    }

    private void aplicarDescuento() {
        int indice = comboDescuentos.getSelectedIndex();
        try {
            if (OPCION_OTROS.equals(comboDescuentos.getSelectedItem())) {
                // OtrosDescuentos: el usuario escribe los datos en una ventana
                new DialogoDescuento(ventana, controlador).setVisible(true);
            } else {
                controlador.elegirEstrategia(indice);
            }
        } catch (DatoInvalidoException ex) {
            ventana.mostrarAviso(ex.getMessage());
        }
    }

    @Override
    public void actualizar() {
        areaCotizacion.setText(controlador.generarTextoCotizacion());
        areaCotizacion.setCaretPosition(0);
        lblDescuentoActivo.setText("Activo: " + controlador.getNombreEstrategia());
        lblSubtotal.setText(Formato.dinero(controlador.getSubtotal()));
        lblDescuento.setText(Formato.dinero(controlador.getDescuento()));
        lblTotal.setText(Formato.dinero(controlador.getTotal()));
    }

    public void desconectar() {
        controlador.dejarDeObservarConfiguracion(this); // baja como observador
    }
}
