package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import controlador.ControladorPC;
import excepciones.DatoInvalidoException;
import modelo.Componente;
import modelo.TipoComponente;

// Ventana (diálogo) para registrar un componente nuevo o modificar uno existente.
// No valida reglas: le pasa los textos al controlador y, si hay error, lo muestra.
@SuppressWarnings("serial")
public class DialogoComponente extends JDialog {
    private final JComboBox<TipoComponente> comboTipo = new JComboBox<>(TipoComponente.values());
    private final JTextField txtNombre = new JTextField(20);
    private final JTextField txtPrecio = new JTextField();
    private final JTextField txtConsumo = new JTextField("0");
    private final JTextField txtSocket = new JTextField();
    private final JTextField txtPotencia = new JTextField("0");

    // aModificar == null  ->  componente nuevo
    public DialogoComponente(JFrame dueno, ControladorPC controlador, Componente aModificar) {
        super(dueno, aModificar == null ? "Nuevo componente" : "Modificar componente", true);

        if (aModificar != null) {
            comboTipo.setSelectedItem(aModificar.getTipo());
            comboTipo.setEnabled(false); // el tipo no se puede cambiar
            txtNombre.setText(aModificar.getNombre());
            txtPrecio.setText(String.valueOf(aModificar.getPrecio()));
            txtConsumo.setText(String.valueOf(aModificar.getConsumoW()));
            txtSocket.setText(aModificar.getSocket());
            txtPotencia.setText(String.valueOf(aModificar.getPotenciaW()));
        }

        JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 8));
        formulario.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        formulario.add(new JLabel("Tipo:"));
        formulario.add(comboTipo);
        formulario.add(new JLabel("Nombre:"));
        formulario.add(txtNombre);
        formulario.add(new JLabel("Precio:"));
        formulario.add(txtPrecio);
        formulario.add(new JLabel("Consumo (W):"));
        formulario.add(txtConsumo);
        formulario.add(new JLabel("Socket (procesador y placa):"));
        formulario.add(txtSocket);
        formulario.add(new JLabel("Potencia (W) (solo fuente):"));
        formulario.add(txtPotencia);

        JButton btnAceptar = new JButton("Aceptar");
        JButton btnCancelar = new JButton("Cancelar");
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.add(btnAceptar);
        botones.add(btnCancelar);

        btnAceptar.addActionListener(e -> {
            try {
                if (aModificar == null) {
                    controlador.registrarComponente(txtNombre.getText(), (TipoComponente) comboTipo.getSelectedItem(),
                            txtPrecio.getText(), txtConsumo.getText(), txtSocket.getText(), txtPotencia.getText());
                } else {
                    controlador.modificarComponente(aModificar, txtNombre.getText(),
                            txtPrecio.getText(), txtConsumo.getText(), txtSocket.getText(), txtPotencia.getText());
                }
                dispose();
            } catch (DatoInvalidoException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Dato inválido", JOptionPane.WARNING_MESSAGE);
            }
        });
        btnCancelar.addActionListener(e -> dispose());

        setLayout(new BorderLayout());
        add(formulario, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(btnAceptar); // Enter = Aceptar
        pack();
        setLocationRelativeTo(dueno);
    }
}
