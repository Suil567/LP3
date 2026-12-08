package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import controlador.ControladorPC;
import excepciones.DatoInvalidoException;

// Ventana (diálogo) de la estrategia "OtrosDescuentos": aquí el usuario escribe,
// en tiempo de ejecución, el tipo de descuento, su valor y para cuántas personas es.
// La validación la hace el modelo (OtrosDescuentos); este diálogo solo muestra el mensaje.
@SuppressWarnings("serial")
public class DialogoDescuento extends JDialog {
    private final JRadioButton rbPorcentaje = new JRadioButton("Porcentaje (%)", true);
    private final JRadioButton rbMonto = new JRadioButton("Monto fijo");
    private final JTextField txtValor = new JTextField(10);
    private final JTextField txtPersonas = new JTextField("1", 10);

    public DialogoDescuento(JFrame dueno, ControladorPC controlador) {
        super(dueno, "Otros descuentos (personalizado)", true);

        ButtonGroup grupo = new ButtonGroup(); // solo uno de los dos puede estar marcado
        grupo.add(rbPorcentaje);
        grupo.add(rbMonto);
        JPanel tipos = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        tipos.add(rbPorcentaje);
        tipos.add(rbMonto);

        JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 8));
        formulario.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));
        formulario.add(new JLabel("Tipo de descuento:"));
        formulario.add(tipos);
        formulario.add(new JLabel("Valor del descuento:"));
        formulario.add(txtValor);
        formulario.add(new JLabel("Cantidad de personas:"));
        formulario.add(txtPersonas);

        JLabel ayuda = new JLabel("<html>El descuento se aplica a cada persona<br>y nunca supera el subtotal.</html>");
        ayuda.setBorder(BorderFactory.createEmptyBorder(10, 15, 0, 15));

        JButton btnAplicar = new JButton("Aplicar");
        JButton btnCancelar = new JButton("Cancelar");
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.add(btnAplicar);
        botones.add(btnCancelar);

        btnAplicar.addActionListener(e -> {
            try {
                controlador.crearDescuentoPersonalizado(rbPorcentaje.isSelected(),
                        txtValor.getText(), txtPersonas.getText());
                dispose();
            } catch (DatoInvalidoException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Dato inválido", JOptionPane.WARNING_MESSAGE);
            }
        });
        btnCancelar.addActionListener(e -> dispose());

        setLayout(new BorderLayout());
        add(ayuda, BorderLayout.NORTH);
        add(formulario, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(btnAplicar);
        pack();
        setLocationRelativeTo(dueno);
    }
}
