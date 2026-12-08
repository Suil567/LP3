package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JTabbedPane;
import javax.swing.KeyStroke;
import javax.swing.filechooser.FileNameExtensionFilter;
import controlador.ControladorPC;
import controlador.EscuchaTarea;
import excepciones.DatoInvalidoException;
import modelo.Usuario;

// VISTA: ventana principal (JFrame). Tiene el menú (con atajos), las pestañas (JTabbedPane)
// y la barra de estado con la barra de progreso. NO tiene reglas de negocio: cada acción
// se la pasa al controlador y lo único que hace con un error es mostrarlo (JOptionPane).
@SuppressWarnings("serial")
public class VentanaPrincipal extends JFrame {
    private final ControladorPC controlador;
    private final JTabbedPane pestanas = new JTabbedPane();
    private final PanelCatalogo panelCatalogo;
    private final PanelConfiguracion panelConfiguracion;
    private final PanelCotizacion panelCotizacion;

    private final JLabel etiquetaEstado = new JLabel("Listo");
    private final JProgressBar barra = new JProgressBar(0, 100);
    private JMenuItem itemDeshacer;
    private JMenuItem itemRehacer;

    // El controlador nos avisa cómo va una tarea lenta (guardar, cargar, exportar)
    private final EscuchaTarea escuchaTarea = new EscuchaTarea() {
        @Override
        public void alAvanzar(int porcentaje) {
            barra.setValue(porcentaje);
        }

        @Override
        public void alMensaje(String texto) {
            etiquetaEstado.setText(texto);
        }

        @Override
        public void alTerminar(String error) {
            barra.setVisible(false);
            if (error == null) {
                etiquetaEstado.setText("Listo");
            } else {
                etiquetaEstado.setText("Ocurrió un error");
                mostrarAviso(error);
            }
            refrescarTodo();
        }
    };

    public VentanaPrincipal(ControladorPC controlador) {
        super("Configurador y Cotizador de PCs");
        this.controlador = controlador;

        panelCatalogo = new PanelCatalogo(controlador, this);
        panelConfiguracion = new PanelConfiguracion(controlador, this);
        panelCotizacion = new PanelCotizacion(controlador, this);
        pestanas.addTab("1. Catálogo", panelCatalogo);
        pestanas.addTab("2. Configuración", panelConfiguracion);
        pestanas.addTab("3. Cotización", panelCotizacion);

        barra.setStringPainted(true);
        barra.setVisible(false);
        JPanel barraEstado = new JPanel(new BorderLayout(10, 0));
        barraEstado.add(etiquetaEstado, BorderLayout.CENTER);
        barraEstado.add(barra, BorderLayout.EAST);

        setJMenuBar(crearMenu());
        setLayout(new BorderLayout());
        add(pestanas, BorderLayout.CENTER);
        add(barraEstado, BorderLayout.SOUTH);

        // Al cerrar, las vistas se dan de baja como observadores
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                cerrar();
            }
        });

        setSize(1050, 680);
        setLocationRelativeTo(null);
        actualizarEstadoHistorial();
    }

    // ===================== MENÚ CON ATAJOS =====================
    private JMenuBar crearMenu() {
        JMenuBar menuBar = new JMenuBar();

        JMenu archivo = new JMenu("Archivo");
        archivo.setMnemonic(KeyEvent.VK_A); // Alt+A abre el menú
        archivo.add(crearItem("Guardar datos...", KeyEvent.VK_G, KeyEvent.VK_S, e -> accionGuardar()));
        archivo.add(crearItem("Cargar datos...", KeyEvent.VK_C, KeyEvent.VK_O, e -> accionCargar()));
        archivo.add(crearItem("Exportar cotización...", KeyEvent.VK_E, KeyEvent.VK_E, e -> accionExportar()));
        archivo.addSeparator();
        archivo.add(crearItem("Salir", KeyEvent.VK_S, KeyEvent.VK_Q, e -> cerrar()));

        JMenu editar = new JMenu("Editar");
        editar.setMnemonic(KeyEvent.VK_E);
        itemDeshacer = crearItem("Deshacer", KeyEvent.VK_D, KeyEvent.VK_Z, e -> accionDeshacer());
        itemRehacer = crearItem("Rehacer", KeyEvent.VK_R, KeyEvent.VK_Y, e -> accionRehacer());
        editar.add(itemDeshacer);
        editar.add(itemRehacer);

        JMenu datos = new JMenu("Datos");
        datos.setMnemonic(KeyEvent.VK_D);
        datos.add(crearItem("Nuevo componente...", KeyEvent.VK_N, KeyEvent.VK_N, e -> accionNuevoComponente()));
        datos.add(crearItem("Registrar usuario...", KeyEvent.VK_U, KeyEvent.VK_U, e -> accionNuevoUsuario()));
        datos.add(crearItem("Nueva configuración...", KeyEvent.VK_C, KeyEvent.VK_K, e -> accionNuevaConfiguracion()));

        menuBar.add(archivo);
        menuBar.add(editar);
        menuBar.add(datos);
        return menuBar;
    }

    // Crea un ítem de menú con letra subrayada (mnemónico) y atajo Ctrl+tecla
    private JMenuItem crearItem(String texto, int mnemonico, int tecla, ActionListener accion) {
        JMenuItem item = new JMenuItem(texto, mnemonico);
        item.setAccelerator(KeyStroke.getKeyStroke(tecla, Toolkit.getDefaultToolkit().getMenuShortcutKeyMaskEx()));
        item.addActionListener(accion);
        return item;
    }

    // ===================== ACCIONES (las usan el menú y los botones) =====================
    public void accionNuevoComponente() {
        new DialogoComponente(this, controlador, null).setVisible(true);
    }

    public void accionNuevoUsuario() {
        int antes = controlador.getUsuarios().size();
        new DialogoUsuario(this, controlador).setVisible(true);
        refrescarTodo();
        if (controlador.getUsuarios().size() > antes) {
            // Se registró uno nuevo: lo dejamos elegido y llevamos al usuario a esa pestaña
            panelConfiguracion.seleccionarUltimoUsuario();
            pestanas.setSelectedComponent(panelConfiguracion);
            etiquetaEstado.setText("Usuario registrado. Ya puedes crear una configuración para él.");
        }
    }

    public void accionNuevaConfiguracion() {
        Usuario usuario = panelConfiguracion.getUsuarioSeleccionado();
        String nombre = JOptionPane.showInputDialog(this, "Nombre de la nueva configuración:",
                "Nueva configuración", JOptionPane.QUESTION_MESSAGE);
        if (nombre == null) {
            return; // el usuario canceló
        }
        try {
            controlador.crearConfiguracion(nombre, usuario);
            pestanas.setSelectedComponent(panelConfiguracion);
        } catch (DatoInvalidoException ex) {
            mostrarAviso(ex.getMessage());
        }
        refrescarTodo();
    }

    public void accionDeshacer() {
        controlador.deshacer();
        actualizarEstadoHistorial();
    }

    public void accionRehacer() {
        controlador.rehacer();
        actualizarEstadoHistorial();
    }

    private void accionGuardar() {
        JFileChooser selector = crearSelector("datos_pc.txt");
        if (selector.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File archivo = selector.getSelectedFile();
            if (archivo.exists() && JOptionPane.showConfirmDialog(this,
                    "El archivo ya existe. ¿Quieres reemplazarlo?", "Confirmar",
                    JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
                return;
            }
            iniciarBarra();
            controlador.guardarDatos(archivo, escuchaTarea);
        }
    }

    private void accionCargar() {
        JFileChooser selector = crearSelector("datos_pc.txt");
        if (selector.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            iniciarBarra();
            controlador.cargarDatos(selector.getSelectedFile(), escuchaTarea);
        }
    }

    public void accionExportar() {
        JFileChooser selector = crearSelector("cotizacion.txt");
        if (selector.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                iniciarBarra();
                controlador.exportarCotizacion(selector.getSelectedFile(), escuchaTarea);
            } catch (DatoInvalidoException ex) {
                barra.setVisible(false);
                mostrarAviso(ex.getMessage());
            }
        }
    }

    private JFileChooser crearSelector(String nombreSugerido) {
        JFileChooser selector = new JFileChooser();
        selector.setFileFilter(new FileNameExtensionFilter("Archivos de texto (*.txt)", "txt"));
        selector.setSelectedFile(new File(nombreSugerido));
        return selector;
    }

    private void iniciarBarra() {
        barra.setValue(0);
        barra.setVisible(true);
    }

    // ===================== AYUDAS PARA LOS PANELES =====================
    public void mostrarAviso(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    // Activa o desactiva Deshacer/Rehacer (botones y menú) según el historial
    public void actualizarEstadoHistorial() {
        itemDeshacer.setEnabled(controlador.puedeDeshacer());
        itemRehacer.setEnabled(controlador.puedeRehacer());
        panelConfiguracion.actualizarBotonesHistorial();
    }

    public void refrescarTodo() {
        panelConfiguracion.refrescarCombos();
        actualizarEstadoHistorial();
    }

    private void cerrar() {
        panelCatalogo.desconectar();
        panelConfiguracion.desconectar();
        panelCotizacion.desconectar();
        dispose();
        System.exit(0);
    }
}
