package vista;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import controlador.ControladorPC;
import excepciones.DatoInvalidoException;
import modelo.Componente;
import modelo.Configuracion;
import modelo.Usuario;
import observer.Observador;

// Pestaña 2: armar una configuración (elegir usuario, elegir/crear configuración,
// agregar y quitar componentes, deshacer y rehacer).
@SuppressWarnings("serial")
public class PanelConfiguracion extends JPanel {
    private final ControladorPC controlador;
    private final VentanaPrincipal ventana;

    private final JComboBox<Usuario> comboUsuarios = new JComboBox<>();
    private final JComboBox<Configuracion> comboConfiguraciones = new JComboBox<>();
    private boolean actualizandoCombos = false; // evita eventos mientras llenamos los combos

    private final DefaultListModel<Componente> modeloLista = new DefaultListModel<>();
    private final JList<Componente> listaDisponibles = new JList<>(modeloLista);
    private final TablaConfiguracionModelo modeloTabla;
    private final JTable tabla;
    private final PanelResumen panelResumen;
    private final JButton btnDeshacer = new JButton("Deshacer");
    private final JButton btnRehacer = new JButton("Rehacer");

    // Observador de la lista de disponibles (se actualiza sola si cambia el catálogo)
    private final Observador observadorLista = () -> recargarLista();

    public PanelConfiguracion(ControladorPC controlador, VentanaPrincipal ventana) {
        this.controlador = controlador;
        this.ventana = ventana;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- arriba: usuario y configuración (GridLayout con dos filas de FlowLayout) ---
        JButton btnNuevoUsuario = new JButton("Registrar usuario...");
        btnNuevoUsuario.setToolTipText("Agrega un usuario nuevo (también en el menú Datos > Registrar usuario, Ctrl+U)");
        JButton btnNuevaConfig = new JButton("Crear configuración para este usuario...");
        JPanel filaUsuario = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filaUsuario.add(new JLabel("Usuario:"));
        filaUsuario.add(comboUsuarios);
        filaUsuario.add(btnNuevoUsuario);
        filaUsuario.add(btnNuevaConfig);
        JPanel filaConfig = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filaConfig.add(new JLabel("Configuración actual:"));
        filaConfig.add(comboConfiguraciones);
        JPanel arriba = new JPanel(new GridLayout(2, 1));
        arriba.add(filaUsuario);
        arriba.add(filaConfig);

        // --- centro: lista de disponibles (JList) y tabla de la configuración (JTable) ---
        listaDisponibles.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaDisponibles.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> lista, Object valor, int indice,
                                                          boolean seleccionado, boolean foco) {
                super.getListCellRendererComponent(lista, valor, indice, seleccionado, foco);
                Componente c = (Componente) valor;
                setText(c.getNombre() + "  [" + c.getTipo() + "]  " + Formato.dinero(c.getPrecio()));
                return this;
            }
        });
        controlador.observarCatalogo(observadorLista); // alta como observador
        recargarLista();

        JButton btnAgregar = new JButton("Agregar a la configuración  →");
        JPanel izquierda = new JPanel(new BorderLayout(5, 5));
        izquierda.setBorder(BorderFactory.createTitledBorder("Componentes disponibles"));
        izquierda.add(new JScrollPane(listaDisponibles), BorderLayout.CENTER);
        izquierda.add(btnAgregar, BorderLayout.SOUTH);

        modeloTabla = new TablaConfiguracionModelo(controlador);
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setAutoCreateRowSorter(true);
        tabla.setRowHeight(24);
        tabla.getColumnModel().getColumn(2).setCellRenderer(new RendererPrecio());
        controlador.observarConfiguracion(modeloTabla); // alta como observador

        JButton btnQuitar = new JButton("←  Quitar seleccionado");
        JPanel derecha = new JPanel(new BorderLayout(5, 5));
        derecha.setBorder(BorderFactory.createTitledBorder("Componentes de la configuración"));
        derecha.add(new JScrollPane(tabla), BorderLayout.CENTER);
        derecha.add(btnQuitar, BorderLayout.SOUTH);

        JPanel centro = new JPanel(new GridLayout(1, 2, 10, 0));
        centro.add(izquierda);
        centro.add(derecha);

        // --- abajo: resumen + deshacer/rehacer ---
        panelResumen = new PanelResumen(controlador);
        JPanel botonesHistorial = new JPanel(new GridLayout(2, 1, 5, 5));
        botonesHistorial.add(btnDeshacer);
        botonesHistorial.add(btnRehacer);
        JPanel abajo = new JPanel(new BorderLayout(10, 0));
        abajo.add(panelResumen, BorderLayout.CENTER);
        abajo.add(botonesHistorial, BorderLayout.EAST);

        add(arriba, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
        add(abajo, BorderLayout.SOUTH);

        // --- eventos ---
        btnNuevoUsuario.addActionListener(e -> ventana.accionNuevoUsuario());
        btnNuevaConfig.addActionListener(e -> ventana.accionNuevaConfiguracion());
        comboConfiguraciones.addActionListener(e -> {
            if (!actualizandoCombos) {
                controlador.cambiarConfiguracion((Configuracion) comboConfiguraciones.getSelectedItem());
                ventana.actualizarEstadoHistorial();
            }
        });
        btnAgregar.addActionListener(e -> agregarSeleccionado());
        btnQuitar.addActionListener(e -> quitarSeleccionado());
        btnDeshacer.addActionListener(e -> ventana.accionDeshacer());
        btnRehacer.addActionListener(e -> ventana.accionRehacer());

        refrescarCombos();
        actualizarBotonesHistorial();
    }

    private void agregarSeleccionado() {
        try {
            controlador.agregarAConfiguracion(listaDisponibles.getSelectedValue());
        } catch (DatoInvalidoException ex) {
            ventana.mostrarAviso(ex.getMessage());
        }
        ventana.actualizarEstadoHistorial();
    }

    private void quitarSeleccionado() {
        try {
            int fila = tabla.getSelectedRow();
            Componente c = (fila < 0) ? null : modeloTabla.getComponente(tabla.convertRowIndexToModel(fila));
            controlador.quitarDeConfiguracion(c);
        } catch (DatoInvalidoException ex) {
            ventana.mostrarAviso(ex.getMessage());
        }
        ventana.actualizarEstadoHistorial();
    }

    private void recargarLista() {
        modeloLista.clear();
        for (Componente c : controlador.getComponentes()) {
            modeloLista.addElement(c);
        }
    }

    // Vuelve a llenar los combos de usuarios y configuraciones
    public void refrescarCombos() {
        actualizandoCombos = true;
        Usuario usuarioPrevio = (Usuario) comboUsuarios.getSelectedItem();
        comboUsuarios.setModel(new DefaultComboBoxModel<>(controlador.getUsuarios().toArray(new Usuario[0])));
        if (usuarioPrevio != null) {
            comboUsuarios.setSelectedItem(usuarioPrevio);
        }
        comboConfiguraciones.setModel(
                new DefaultComboBoxModel<>(controlador.getConfiguraciones().toArray(new Configuracion[0])));
        comboConfiguraciones.setSelectedItem(controlador.getConfiguracionActual());
        actualizandoCombos = false;
    }

    // Deja marcado al último usuario de la lista (el que se acaba de registrar)
    public void seleccionarUltimoUsuario() {
        int cantidad = comboUsuarios.getItemCount();
        if (cantidad > 0) {
            comboUsuarios.setSelectedIndex(cantidad - 1);
        }
    }

    public Usuario getUsuarioSeleccionado() {
        return (Usuario) comboUsuarios.getSelectedItem();
    }

    public void actualizarBotonesHistorial() {
        btnDeshacer.setEnabled(controlador.puedeDeshacer());
        btnRehacer.setEnabled(controlador.puedeRehacer());
    }

    public void desconectar() {
        controlador.dejarDeObservarCatalogo(observadorLista);
        controlador.dejarDeObservarConfiguracion(modeloTabla);
        panelResumen.desconectar();
    }
}
