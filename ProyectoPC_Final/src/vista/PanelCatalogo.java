package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import controlador.ControladorPC;
import modelo.Componente;

// Pestaña 1: catálogo de componentes (buscar, registrar y modificar).
@SuppressWarnings("serial")
public class PanelCatalogo extends JPanel {
    private final ControladorPC controlador;
    private final VentanaPrincipal ventana;
    private final TablaCatalogoModelo modeloTabla;
    private final JTable tabla;
    private final JTextField txtBuscar = new JTextField(20);

    public PanelCatalogo(ControladorPC controlador, VentanaPrincipal ventana) {
        this.controlador = controlador;
        this.ventana = ventana;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- arriba: búsqueda (FlowLayout) ---
        JButton btnBuscar = new JButton("Buscar");
        JButton btnLimpiar = new JButton("Limpiar");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT));
        arriba.add(new JLabel("Buscar por nombre:"));
        arriba.add(txtBuscar);
        arriba.add(btnBuscar);
        arriba.add(btnLimpiar);

        // --- centro: tabla con TableModel propio, renderer y ordenamiento ---
        modeloTabla = new TablaCatalogoModelo(controlador);
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setAutoCreateRowSorter(true); // clic en el encabezado = ordenar
        tabla.setRowHeight(24);
        tabla.getColumnModel().getColumn(2).setCellRenderer(new RendererPrecio());
        controlador.observarCatalogo(modeloTabla); // alta como observador

        // --- abajo: botones ---
        JButton btnNuevo = new JButton("Nuevo componente");
        JButton btnModificar = new JButton("Modificar seleccionado");
        JPanel abajo = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        abajo.add(btnNuevo);
        abajo.add(btnModificar);

        add(arriba, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(abajo, BorderLayout.SOUTH);

        // --- eventos (ActionListener) ---
        btnBuscar.addActionListener(e -> buscar());
        txtBuscar.addActionListener(e -> buscar()); // Enter en el campo
        btnLimpiar.addActionListener(e -> {
            txtBuscar.setText("");
            buscar();
        });
        btnNuevo.addActionListener(e -> ventana.accionNuevoComponente());
        btnModificar.addActionListener(e -> modificarSeleccionado());
    }

    private void buscar() {
        modeloTabla.setFiltro(txtBuscar.getText());
    }

    private void modificarSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            ventana.mostrarAviso("Selecciona primero un componente de la tabla");
            return;
        }
        // Si la tabla está ordenada, la fila que se ve no es la del modelo: hay que convertirla
        Componente c = modeloTabla.getComponente(tabla.convertRowIndexToModel(fila));
        new DialogoComponente(ventana, controlador, c).setVisible(true);
    }

    public void desconectar() {
        controlador.dejarDeObservarCatalogo(modeloTabla); // baja como observador
    }
}
