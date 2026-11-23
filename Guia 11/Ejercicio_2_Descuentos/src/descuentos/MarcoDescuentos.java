package descuentos;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;

public class MarcoDescuentos extends JFrame {

    private final CalculadoraDePrecios calculadora = new CalculadoraDePrecios();
    private final List<Producto> carrito = new ArrayList<>();

    private final Producto[] catalogo = {
        new Producto("Laptop", 2500.00), new Producto("Monitor", 800.00), new Producto("Teclado", 120.00),
        new Producto("Audífonos", 150.00), new Producto("Mouse", 50.00)
    };

    private final JList<Producto> lstCatalogo = new JList<>(catalogo);
    private final DefaultListModel<String> modeloCarrito = new DefaultListModel<>();
    private final JList<String> lstCarrito = new JList<>(modeloCarrito);

    // Menú interactivo para elegir la estrategia
    private final JComboBox<EstrategiaDescuento> cboEstrategia = new JComboBox<>(new EstrategiaDescuento[] {
        new SinDescuento(), new DescuentoFijo(), new DescuentoPorcentual(), new DescuentoPorcentualAcumulado()
    });

    private final JButton btnAgregar = new JButton("Agregar al carrito");
    private final JButton btnVaciar = new JButton("Vaciar carrito");
    private final JLabel lblSubtotal = new JLabel();
    private final JLabel lblDescuento = new JLabel();
    private final JLabel lblTotal = new JLabel();

    public MarcoDescuentos() {
        super("Estrategias de descuento (patrón Strategy)");

        // El combo muestra el nombre de cada estrategia
        cboEstrategia.setRenderer((lista, valor, indice, seleccionado, foco) -> {
            JLabel etiqueta = new JLabel(valor.getNombre());
            etiqueta.setOpaque(true);
            etiqueta.setBorder(BorderFactory.createEmptyBorder(2, 4, 2, 4));
            if (seleccionado) {
                etiqueta.setBackground(lista.getSelectionBackground());
                etiqueta.setForeground(lista.getSelectionForeground());
            }
            return etiqueta;
        });

        lstCatalogo.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        lstCatalogo.setSelectedIndex(0);

        JScrollPane scrollCatalogo = new JScrollPane(lstCatalogo);
        scrollCatalogo.setBorder(BorderFactory.createTitledBorder("Catálogo"));
        JScrollPane scrollCarrito = new JScrollPane(lstCarrito);
        scrollCarrito.setBorder(BorderFactory.createTitledBorder("Carrito"));

        JPanel panelListas = new JPanel(new GridLayout(1, 2, 8, 8));
        panelListas.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));
        panelListas.add(scrollCatalogo);
        panelListas.add(scrollCarrito);

        JPanel panelEstrategia = new JPanel(new BorderLayout(6, 0));
        panelEstrategia.setBorder(BorderFactory.createTitledBorder("Estrategia de descuento"));
        panelEstrategia.add(cboEstrategia, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());
        panelBotones.add(btnAgregar);
        panelBotones.add(btnVaciar);

        JPanel panelResultado = new JPanel(new GridLayout(3, 1));
        panelResultado.setBorder(BorderFactory.createTitledBorder("Resumen"));
        panelResultado.add(lblSubtotal);
        panelResultado.add(lblDescuento);
        panelResultado.add(lblTotal);

        JPanel panelSur = new JPanel(new BorderLayout());
        panelSur.setBorder(BorderFactory.createEmptyBorder(0, 8, 8, 8));
        panelSur.add(panelEstrategia, BorderLayout.NORTH);
        panelSur.add(panelBotones, BorderLayout.CENTER);
        panelSur.add(panelResultado, BorderLayout.SOUTH);

        add(panelListas, BorderLayout.CENTER);
        add(panelSur, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> agregar());
        btnVaciar.addActionListener(e -> {
            carrito.clear();
            actualizar();
        });
        // Al cambiar la estrategia, el precio se recalcula al instante
        cboEstrategia.addActionListener(e -> actualizar());

        actualizar();
    }

    private void agregar() {
        Producto elegido = lstCatalogo.getSelectedValue();
        if (elegido == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto del catálogo.");
            return;
        }
        carrito.add(elegido);
        actualizar();
    }

    private void actualizar() {
        calculadora.setEstrategia((EstrategiaDescuento) cboEstrategia.getSelectedItem());

        modeloCarrito.clear();
        for (Producto p : carrito) {
            modeloCarrito.addElement(p.toString());
        }
        lblSubtotal.setText(String.format(Locale.US, "Subtotal:  S/ %.2f", calculadora.calcularSubtotal(carrito)));
        lblDescuento.setText(String.format(Locale.US, "Descuento: S/ %.2f", calculadora.calcularDescuento(carrito)));
        lblTotal.setText(String.format(Locale.US, "Total a pagar:  S/ %.2f", calculadora.calcularTotal(carrito)));
    }
}
