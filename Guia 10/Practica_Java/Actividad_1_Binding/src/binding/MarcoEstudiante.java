package binding;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class MarcoEstudiante extends JFrame {

    private final Estudiante modelo;

    private final JTextField txtCodigo = new JTextField(18);
    private final JTextField txtNombre = new JTextField(18);
    private final JTextField txtCarrera = new JTextField(18);
    private final JTextField txtCiclo = new JTextField(18);

    private final JCheckBox chkAuto = new JCheckBox("Sincronizar automáticamente al escribir");
    private final JTextArea areaModelo = new JTextArea(5, 28);

    private final JButton btnModelo = new JButton("Actualizar Modelo");
    private final JButton btnVista = new JButton("Actualizar Vista");
    private final JButton btnOtro = new JButton("Cargar otro estudiante");

    // Datos de ejemplo para probar el sentido modelo -> vista
    private final Estudiante[] ejemplos = {
        new Estudiante("2025000549", "Fabrizio Andre Meza Moscoso", "Ingeniería de Sistemas", 3),
        new Estudiante("2025000717", "Luis Javier Vera Urday", "Ingeniería de Sistemas", 3),
        new Estudiante("2025000123", "Ana Torres Quispe", "Ingeniería Industrial", 5)
    };
    private int indiceEjemplo = 0;

    // Evita que los cambios hechos por el programa se tomen como cambios del usuario
    private boolean actualizandoVista = false;

    public MarcoEstudiante(Estudiante modelo) {
        super("Binding manual - Estudiante");
        this.modelo = modelo;

        // Panel de campos: etiqueta + campo de texto en cada fila
        JPanel panelCampos = new JPanel(new GridLayout(5, 2, 6, 6));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        panelCampos.add(new JLabel("Código:"));
        panelCampos.add(txtCodigo);
        panelCampos.add(new JLabel("Nombre:"));
        panelCampos.add(txtNombre);
        panelCampos.add(new JLabel("Carrera:"));
        panelCampos.add(txtCarrera);
        panelCampos.add(new JLabel("Ciclo (1 a 10):"));
        panelCampos.add(txtCiclo);
        panelCampos.add(new JLabel(""));
        panelCampos.add(chkAuto);

        // Área que muestra el estado actual del modelo
        areaModelo.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaModelo);
        scroll.setBorder(BorderFactory.createTitledBorder("Estado actual del modelo"));

        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        panelBotones.add(btnModelo);
        panelBotones.add(btnVista);
        panelBotones.add(btnOtro);

        add(panelCampos, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        // Interfaces de escucha asociadas a los controles
        ManejadorBotones manejador = new ManejadorBotones();
        btnModelo.addActionListener(manejador);
        btnVista.addActionListener(manejador);
        btnOtro.addActionListener(manejador);

        ManejadorTexto manejadorTexto = new ManejadorTexto();
        txtCodigo.getDocument().addDocumentListener(manejadorTexto);
        txtNombre.getDocument().addDocumentListener(manejadorTexto);
        txtCarrera.getDocument().addDocumentListener(manejadorTexto);
        txtCiclo.getDocument().addDocumentListener(manejadorTexto);

        modeloAVista();
    }

    // Modelo -> Vista: se leen los get del modelo y se colocan en los campos
    private void modeloAVista() {
        actualizandoVista = true;
        txtCodigo.setText(modelo.getCodigo());
        txtNombre.setText(modelo.getNombre());
        txtCarrera.setText(modelo.getCarrera());
        txtCiclo.setText(String.valueOf(modelo.getCiclo()));
        actualizandoVista = false;
        areaModelo.setText(modelo.toString());
    }

    // Vista -> Modelo: se leen los campos, se validan y se llaman los set del modelo
    private boolean vistaAModelo(boolean mostrarErrores) {
        String codigo = txtCodigo.getText().trim();
        String nombre = txtNombre.getText().trim();
        String carrera = txtCarrera.getText().trim();

        if (codigo.isEmpty() || nombre.isEmpty() || carrera.isEmpty()) {
            if (mostrarErrores) {
                JOptionPane.showMessageDialog(this, "Complete el código, el nombre y la carrera.",
                        "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            }
            return false;
        }

        int ciclo;
        try {
            ciclo = Integer.parseInt(txtCiclo.getText().trim());
        } catch (NumberFormatException ex) {
            if (mostrarErrores) {
                JOptionPane.showMessageDialog(this, "El ciclo debe ser un número entero.",
                        "Ciclo no válido", JOptionPane.ERROR_MESSAGE);
            }
            return false;
        }
        if (ciclo < 1 || ciclo > 10) {
            if (mostrarErrores) {
                JOptionPane.showMessageDialog(this, "El ciclo debe estar entre 1 y 10.",
                        "Ciclo no válido", JOptionPane.ERROR_MESSAGE);
            }
            return false;
        }

        modelo.setCodigo(codigo);
        modelo.setNombre(nombre);
        modelo.setCarrera(carrera);
        modelo.setCiclo(ciclo);
        areaModelo.setText(modelo.toString());
        return true;
    }

    // Cambia los datos del modelo desde el programa y la vista los refleja
    private void cargarOtroEstudiante() {
        indiceEjemplo = (indiceEjemplo + 1) % ejemplos.length;
        Estudiante e = ejemplos[indiceEjemplo];
        modelo.setCodigo(e.getCodigo());
        modelo.setNombre(e.getNombre());
        modelo.setCarrera(e.getCarrera());
        modelo.setCiclo(e.getCiclo());
        modeloAVista();
    }

    // Clase interna que maneja los clics de los botones
    private class ManejadorBotones implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent evento) {
            if (evento.getSource() == btnModelo) {
                vistaAModelo(true);
            } else if (evento.getSource() == btnVista) {
                modeloAVista();
            } else {
                cargarOtroEstudiante();
            }
        }
    }

    // Clase interna que escucha los cambios de texto (solo actúa si la casilla está marcada)
    private class ManejadorTexto implements DocumentListener {
        @Override
        public void insertUpdate(DocumentEvent e) {
            sincronizar();
        }

        @Override
        public void removeUpdate(DocumentEvent e) {
            sincronizar();
        }

        @Override
        public void changedUpdate(DocumentEvent e) {
            sincronizar();
        }

        private void sincronizar() {
            if (chkAuto.isSelected() && !actualizandoVista) {
                vistaAModelo(false);
            }
        }
    }
}
