package temperaturas;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class MarcoTemperaturas extends JFrame {

    private static final String[] DIAS = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

    private final JTextField[] campos = new JTextField[7];
    private final JButton btnMostrar = new JButton("Mostrar Gráfico");
    private final PanelGrafico panelGrafico = new PanelGrafico();

    public MarcoTemperaturas() {
        super("Temperatura semanal");

        // Siete etiquetas y siete campos de texto (uno por día)
        JPanel panelCampos = new JPanel(new GridLayout(2, 7, 6, 4));
        for (int i = 0; i < 7; i++) {
            JLabel etiqueta = new JLabel(DIAS[i], SwingConstants.CENTER);
            panelCampos.add(etiqueta);
        }
        for (int i = 0; i < 7; i++) {
            campos[i] = new JTextField(5);
            campos[i].setHorizontalAlignment(SwingConstants.CENTER);
            panelCampos.add(campos[i]);
        }

        JPanel panelEntrada = new JPanel(new BorderLayout(0, 8));
        panelEntrada.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(8, 8, 8, 8),
                BorderFactory.createTitledBorder("Temperatura de cada día (°C)")));
        panelEntrada.add(panelCampos, BorderLayout.CENTER);
        panelEntrada.add(btnMostrar, BorderLayout.SOUTH);

        add(panelEntrada, BorderLayout.NORTH);
        add(panelGrafico, BorderLayout.CENTER);

        btnMostrar.addActionListener(new ManejadorMostrar());
    }

    // Clase interna que maneja el clic del botón "Mostrar Gráfico"
    private class ManejadorMostrar implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent evento) {
            mostrarGrafico();
        }
    }

    private void mostrarGrafico() {
        double[] datos = new double[7];
        for (int i = 0; i < 7; i++) {
            String texto = campos[i].getText().trim().replace(',', '.');
            try {
                datos[i] = Double.parseDouble(texto);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Ingrese una temperatura válida para el " + DIAS[i].toLowerCase() + ".",
                        "Dato no válido", JOptionPane.ERROR_MESSAGE);
                campos[i].requestFocus();
                return;
            }
            if (datos[i] < -60 || datos[i] > 60) {
                JOptionPane.showMessageDialog(this,
                        "La temperatura del " + DIAS[i].toLowerCase() + " debe estar entre -60 y 60 °C.",
                        "Dato fuera de rango", JOptionPane.ERROR_MESSAGE);
                campos[i].requestFocus();
                return;
            }
        }
        panelGrafico.setTemperaturas(datos);
    }
}
