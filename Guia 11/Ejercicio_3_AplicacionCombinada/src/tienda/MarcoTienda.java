package tienda;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;

// Aplicación que combina los tres patrones:
//  - Observer: VistaCarrito y RegistroEventos observan al Carrito.
//  - Strategy: la promoción elegida en el combo calcula el descuento.
//  - Command: cada acción es un Comando guardado en el Historial (deshacer / rehacer).
public class MarcoTienda extends JFrame {

    // Las promociones disponibles; la primera es la que usa el carrito al iniciar
    private final EstrategiaPromocion[] promociones = {new SinPromocion(), new DiezPorCiento(), new TresOMasMitad()};

    private final Carrito carrito = new Carrito(promociones[0]);
    private final Historial historial = new Historial();

    private final Producto[] catalogo = {
        new Producto("Laptop", 2500.00), new Producto("Monitor", 800.00), new Producto("Teclado", 120.00),
        new Producto("Audífonos", 150.00), new Producto("Mouse", 50.00)
    };
    private final JList<Producto> lstCatalogo = new JList<>(catalogo);
    private final JComboBox<EstrategiaPromocion> cboPromocion = new JComboBox<>(promociones);

    private final VistaCarrito vistaCarrito = new VistaCarrito();
    private final RegistroEventos registro = new RegistroEventos();

    private final JButton btnAgregar = new JButton("Agregar");
    private final JButton btnQuitar = new JButton("Quitar seleccionado");
    private final JButton btnDeshacer = new JButton("Deshacer");
    private final JButton btnRehacer = new JButton("Rehacer");

    private boolean sincronizando = false;

    public MarcoTienda() {
        super("Tienda: Observer + Strategy + Command");

        lstCatalogo.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        lstCatalogo.setSelectedIndex(0);
        JScrollPane scrollCatalogo = new JScrollPane(lstCatalogo);
        scrollCatalogo.setBorder(BorderFactory.createTitledBorder("Catálogo"));

        JPanel panelAcciones = new JPanel(new GridLayout(2, 1, 4, 4));
        panelAcciones.add(btnAgregar);
        panelAcciones.add(btnQuitar);

        JPanel izquierda = new JPanel(new BorderLayout(0, 6));
        izquierda.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 0));
        izquierda.add(scrollCatalogo, BorderLayout.CENTER);
        izquierda.add(panelAcciones, BorderLayout.SOUTH);

        JPanel centro = new JPanel(new BorderLayout());
        centro.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 0));
        centro.add(vistaCarrito, BorderLayout.CENTER);

        JPanel derecha = new JPanel(new BorderLayout());
        derecha.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));
        derecha.add(registro, BorderLayout.CENTER);

        JPanel panelPromocion = new JPanel(new BorderLayout());
        panelPromocion.setBorder(BorderFactory.createTitledBorder("Promoción (Strategy)"));
        panelPromocion.add(cboPromocion, BorderLayout.CENTER);

        JPanel panelHistorial = new JPanel(new FlowLayout());
        panelHistorial.add(btnDeshacer);
        panelHistorial.add(btnRehacer);

        JPanel inferior = new JPanel(new BorderLayout());
        inferior.setBorder(BorderFactory.createEmptyBorder(0, 6, 6, 6));
        inferior.add(panelPromocion, BorderLayout.CENTER);
        inferior.add(panelHistorial, BorderLayout.EAST);

        JPanel superior = new JPanel(new GridLayout(1, 3));
        superior.add(izquierda);
        superior.add(centro);
        superior.add(derecha);

        add(superior, BorderLayout.CENTER);
        add(inferior, BorderLayout.SOUTH);

        // OBSERVER: las vistas se suscriben al carrito
        carrito.suscribir(vistaCarrito);
        carrito.suscribir(registro);
        carrito.suscribir((c, evento) -> sincronizarControles());

        // COMMAND: los botones crean comandos y se los entregan al historial
        btnAgregar.addActionListener(e -> {
            Producto elegido = lstCatalogo.getSelectedValue();
            if (elegido != null) {
                ejecutar(new ComandoAgregar(carrito, elegido));
            }
        });
        btnQuitar.addActionListener(e -> {
            int posicion = vistaCarrito.getPosicionSeleccionada();
            if (posicion < 0) {
                JOptionPane.showMessageDialog(this, "Seleccione un producto del carrito.");
            } else {
                ejecutar(new ComandoQuitar(carrito, posicion));
            }
        });
        btnDeshacer.addActionListener(e -> {
            historial.deshacer();
            sincronizarControles();
        });
        btnRehacer.addActionListener(e -> {
            historial.rehacer();
            sincronizarControles();
        });

        // STRATEGY: al elegir otra promoción se cambia la estrategia del carrito mediante un comando
        cboPromocion.addActionListener(e -> {
            if (!sincronizando) {
                ejecutar(new ComandoCambiarPromocion(carrito, (EstrategiaPromocion) cboPromocion.getSelectedItem()));
            }
        });

        vistaCarrito.carritoActualizado(carrito, "Inicio");
        sincronizarControles();
    }

    // Entrega el comando al historial (que lo ejecuta y lo guarda) y actualiza los botones
    private void ejecutar(Comando comando) {
        historial.ejecutar(comando);
        sincronizarControles();
    }

    // Mantiene el combo y los botones de deshacer/rehacer acordes al estado actual
    private void sincronizarControles() {
        sincronizando = true;
        cboPromocion.setSelectedItem(carrito.getEstrategia());
        sincronizando = false;
        btnDeshacer.setEnabled(historial.puedeDeshacer());
        btnRehacer.setEnabled(historial.puedeRehacer());
    }
}
