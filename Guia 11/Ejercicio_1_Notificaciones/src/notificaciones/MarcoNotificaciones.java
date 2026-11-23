package notificaciones;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class MarcoNotificaciones extends JFrame {

    private final CentroNotificaciones centro = new CentroNotificaciones();
    private final List<PanelUsuario> paneles = new ArrayList<>();

    private final JComboBox<String> cboTipo = new JComboBox<>(new String[] {"Promoción", "Actualización de producto"});
    private final JTextField txtTitulo = new JTextField(14);
    private final JTextField txtMensaje = new JTextField(24);
    private final JButton btnPublicar = new JButton("Publicar notificación");

    private final JTextField txtNuevoUsuario = new JTextField(10);
    private final JButton btnAgregar = new JButton("Agregar usuario");

    private final JPanel panelUsuarios = new JPanel(new GridLayout(1, 0, 8, 8));
    private final JLabel lblEstado = new JLabel();

    public MarcoNotificaciones() {
        super("Sistema de notificaciones (patrón Observer)");

        // Panel superior: datos de la notificación a publicar
        JPanel panelPublicar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelPublicar.setBorder(BorderFactory.createTitledBorder("Nueva notificación"));
        panelPublicar.add(new JLabel("Tipo:"));
        panelPublicar.add(cboTipo);
        panelPublicar.add(new JLabel("Título:"));
        panelPublicar.add(txtTitulo);
        panelPublicar.add(new JLabel("Mensaje:"));
        panelPublicar.add(txtMensaje);
        panelPublicar.add(btnPublicar);

        // Panel inferior: agregar usuarios y estado
        JPanel panelInferior = new JPanel(new BorderLayout());
        JPanel panelNuevo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelNuevo.add(new JLabel("Nuevo usuario:"));
        panelNuevo.add(txtNuevoUsuario);
        panelNuevo.add(btnAgregar);
        lblEstado.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        panelInferior.add(panelNuevo, BorderLayout.WEST);
        panelInferior.add(lblEstado, BorderLayout.EAST);

        panelUsuarios.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));

        add(panelPublicar, BorderLayout.NORTH);
        add(panelUsuarios, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);

        btnPublicar.addActionListener(e -> publicar());
        btnAgregar.addActionListener(e -> agregarUsuario(txtNuevoUsuario.getText().trim()));

        // Usuarios iniciales (todos quedan suscritos)
        agregarUsuario("Ana");
        agregarUsuario("Luis");
        agregarUsuario("Carlos");
    }

    private void agregarUsuario(String nombre) {
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escriba el nombre del usuario.", "Dato incompleto",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        Usuario usuario = new Usuario(nombre);
        centro.suscribir(usuario);
        PanelUsuario panel = new PanelUsuario(usuario, centro, this::actualizarEstado);
        paneles.add(panel);
        panelUsuarios.add(panel);
        txtNuevoUsuario.setText("");
        actualizarEstado();
        pack();
    }

    private void publicar() {
        String titulo = txtTitulo.getText().trim();
        String mensaje = txtMensaje.getText().trim();
        if (titulo.isEmpty() || mensaje.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escriba el título y el mensaje de la notificación.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        // El sujeto notifica automáticamente a todos los suscritos
        centro.publicar(new Notificacion((String) cboTipo.getSelectedItem(), titulo, mensaje));
        for (PanelUsuario panel : paneles) {
            panel.refrescar();
        }
        txtTitulo.setText("");
        txtMensaje.setText("");
    }

    private void actualizarEstado() {
        lblEstado.setText("Suscriptores: " + centro.cantidadSuscriptores() + " de " + paneles.size() + " usuarios");
    }
}
