package tv;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class VentanaControlRemoto extends JFrame {

    private final Televisor televisor = new Televisor();
    private final ControlRemoto control = new ControlRemoto();
    private final PanelTelevisor panelTv = new PanelTelevisor(televisor);
    private final JLabel lblMensaje = new JLabel(televisor.getMensaje(), SwingConstants.CENTER);

    private final JButton btnPower = new JButton("Encender / Apagar");
    private final JButton btnVolMas = new JButton("Volumen +");
    private final JButton btnVolMenos = new JButton("Volumen -");
    private final JButton btnCanalMas = new JButton("Canal +");
    private final JButton btnCanalMenos = new JButton("Canal -");

    public VentanaControlRemoto() {
        super("Control remoto de televisor (patrón Command)");

        // Se asigna un comando a cada botón del control
        control.asignar(0, new EncenderApagarCommand(televisor));
        control.asignar(1, new SubirVolumenCommand(televisor));
        control.asignar(2, new BajarVolumenCommand(televisor));
        control.asignar(3, new CanalSiguienteCommand(televisor));
        control.asignar(4, new CanalAnteriorCommand(televisor));

        JPanel panelControl = new JPanel(new GridLayout(5, 1, 6, 6));
        panelControl.setBorder(BorderFactory.createTitledBorder("Control remoto"));
        JButton[] botones = {btnPower, btnVolMas, btnVolMenos, btnCanalMas, btnCanalMenos};
        for (int i = 0; i < botones.length; i++) {
            botones[i].addActionListener(new ManejadorBoton(i));
            panelControl.add(botones[i]);
        }

        lblMensaje.setBorder(BorderFactory.createEmptyBorder(6, 6, 8, 6));

        add(panelTv, BorderLayout.CENTER);
        add(panelControl, BorderLayout.EAST);
        add(lblMensaje, BorderLayout.SOUTH);
    }

    // Cada botón de la ventana le pide al control remoto que ejecute su comando
    private class ManejadorBoton implements ActionListener {

        private final int posicion;

        ManejadorBoton(int posicion) {
            this.posicion = posicion;
        }

        @Override
        public void actionPerformed(ActionEvent evento) {
            control.presionar(posicion);
            lblMensaje.setText(televisor.getMensaje());
            panelTv.repaint();
        }
    }
}
