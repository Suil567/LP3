package tienda;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

// Observador: muestra los productos y los totales cada vez que el carrito cambia
public class VistaCarrito extends JPanel implements ObservadorCarrito {

    private final DefaultListModel<String> modelo = new DefaultListModel<>();
    private final JList<String> lista = new JList<>(modelo);
    private final JLabel lblSubtotal = new JLabel();
    private final JLabel lblDescuento = new JLabel();
    private final JLabel lblTotal = new JLabel();

    public VistaCarrito() {
        super(new BorderLayout(0, 6));
        setBorder(BorderFactory.createTitledBorder("Carrito"));

        JPanel totales = new JPanel(new GridLayout(3, 1));
        totales.add(lblSubtotal);
        totales.add(lblDescuento);
        totales.add(lblTotal);

        add(new JScrollPane(lista), BorderLayout.CENTER);
        add(totales, BorderLayout.SOUTH);
    }

    public int getPosicionSeleccionada() {
        return lista.getSelectedIndex();
    }

    @Override
    public void carritoActualizado(Carrito carrito, String evento) {
        modelo.clear();
        for (Producto p : carrito.getProductos()) {
            modelo.addElement(p.toString());
        }
        lblSubtotal.setText(String.format(Locale.US, "Subtotal:  S/ %.2f", carrito.getSubtotal()));
        lblDescuento.setText(String.format(Locale.US, "Descuento: S/ %.2f", carrito.getDescuento()));
        lblTotal.setText(String.format(Locale.US, "Total:  S/ %.2f", carrito.getTotal()));
    }
}
