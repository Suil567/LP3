package pasajes;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class MarcoPasaje extends JFrame {

    private final JTextField txtNombre = new JTextField();
    private final JTextField txtDocumento = new JTextField();
    private final JTextField txtFecha = new JTextField();

    private final String[] ciudades = {"Arequipa", "Lima", "Cusco", "Tacna", "Puno"};
    private final JComboBox<String> cboOrigen = new JComboBox<>(ciudades);
    private final JComboBox<String> cboDestino = new JComboBox<>(ciudades);

    private final JRadioButton rbPiso1 = new JRadioButton("1er piso", true);
    private final JRadioButton rbPiso2 = new JRadioButton("2do piso");

    private final JCheckBox chkAudifonos = new JCheckBox("Audifonos");
    private final JCheckBox chkManta = new JCheckBox("Manta");
    private final JCheckBox chkRevistas = new JCheckBox("Revistas");

    private final String[] calidades = {"Economico", "Standard", "VIP"};
    private final JList<String> lstCalidad = new JList<>(calidades);

    private final JButton btnMostrar = new JButton("Mostrar resumen");
    private final JButton btnReiniciar = new JButton("Reiniciar");

    public MarcoPasaje() {
        super("Compra de pasajes");

        // Panel de pisos (botones de opcion)
        ButtonGroup grupo = new ButtonGroup();
        grupo.add(rbPiso1);
        grupo.add(rbPiso2);
        JPanel panelPiso = new JPanel(new FlowLayout());
        panelPiso.add(rbPiso1);
        panelPiso.add(rbPiso2);

        // Panel de servicios (casillas)
        JPanel panelServicios = new JPanel(new FlowLayout());
        panelServicios.add(chkAudifonos);
        panelServicios.add(chkManta);
        panelServicios.add(chkRevistas);

        lstCalidad.setSelectedIndex(0);

        // Panel central: etiqueta + componente en cada fila
        JPanel panelDatos = new JPanel(new GridLayout(8, 2));
        panelDatos.add(new JLabel("Nombre:"));
        panelDatos.add(txtNombre);
        panelDatos.add(new JLabel("Documento de identidad:"));
        panelDatos.add(txtDocumento);
        panelDatos.add(new JLabel("Fecha de viaje:"));
        panelDatos.add(txtFecha);
        panelDatos.add(new JLabel("Origen:"));
        panelDatos.add(cboOrigen);
        panelDatos.add(new JLabel("Destino:"));
        panelDatos.add(cboDestino);
        panelDatos.add(new JLabel("Piso:"));
        panelDatos.add(panelPiso);
        panelDatos.add(new JLabel("Servicios opcionales:"));
        panelDatos.add(panelServicios);
        panelDatos.add(new JLabel("Calidad de servicio:"));
        panelDatos.add(lstCalidad);

        // Panel de botones
        JPanel panelBotones = new JPanel(new GridLayout(1, 2));
        panelBotones.add(btnMostrar);
        panelBotones.add(btnReiniciar);

        add(panelDatos, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        // Registrar el manejador de eventos
        ManejadorBoton manejador = new ManejadorBoton();
        btnMostrar.addActionListener(manejador);
        btnReiniciar.addActionListener(manejador);
    }

    // Clase interna para manejar los botones
    private class ManejadorBoton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent evento) {
            if (evento.getSource() == btnMostrar) {
                mostrar();
            } else {
                reiniciar();
            }
        }
    }

    private void mostrar() {
        String piso = rbPiso1.isSelected() ? "1er piso" : "2do piso";

        String servicios = "";
        if (chkAudifonos.isSelected()) servicios += "Audifonos ";
        if (chkManta.isSelected()) servicios += "Manta ";
        if (chkRevistas.isSelected()) servicios += "Revistas ";
        if (servicios.equals("")) servicios = "Ninguno";

        String resumen = "Nombre: " + txtNombre.getText()
                + "\nDocumento: " + txtDocumento.getText()
                + "\nFecha de viaje: " + txtFecha.getText()
                + "\nOrigen: " + cboOrigen.getSelectedItem()
                + "\nDestino: " + cboDestino.getSelectedItem()
                + "\nPiso: " + piso
                + "\nServicios: " + servicios
                + "\nCalidad: " + lstCalidad.getSelectedValue();

        JOptionPane.showMessageDialog(null, resumen, "Resumen del pasaje",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void reiniciar() {
        txtNombre.setText("");
        txtDocumento.setText("");
        txtFecha.setText("");
        cboOrigen.setSelectedIndex(0);
        cboDestino.setSelectedIndex(0);
        rbPiso1.setSelected(true);
        chkAudifonos.setSelected(false);
        chkManta.setSelected(false);
        chkRevistas.setSelected(false);
        lstCalidad.setSelectedIndex(0);
    }
}
