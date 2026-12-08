package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import controlador.ControladorPC;
import excepciones.DatoInvalidoException;

// Ventana (diálogo) para registrar un usuario.
@SuppressWarnings("serial")
public class DialogoUsuario extends JDialog {
    private final JTextField txtNombre = new JTextField(18);
    private final JCheckBox chkEstudiante = new JCheckBox("Es estudiante");

    public DialogoUsuario(JFrame dueno, ControladorPC controlador) {
        super(dueno, "Registrar usuario", true);

        JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 8));
        formulario.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        formulario.add(new JLabel("Nombre:"));
        formulario.add(txtNombre);
        formulario.add(new JLabel(""));
        formulario.add(chkEstudiante);

        JButton btnAceptar = new JButton("Registrar");
        JButton btnCancelar = new JButton("Cancelar");
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.add(btnAceptar);
        botones.add(btnCancelar);

        btnAceptar.addActionListener(e -> {
            try {
                controlador.registrarUsuario(txtNombre.getText(), chkEstudiante.isSelected());
                dispose();
            } catch (DatoInvalidoException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Dato inválido", JOptionPane.WARNING_MESSAGE);
            }
        });
        btnCancelar.addActionListener(e -> dispose());

        setLayout(new BorderLayout());
        add(formulario, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(btnAceptar);
        pack();
        setLocationRelativeTo(dueno);
    }
}
