package producto;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class MarcoProducto extends JFrame {

    private final Producto producto;

    private final JTextField txtNombre = new JTextField(18);
    private final JTextField txtPrecio = new JTextField(18);
    private final JTextField txtStock = new JTextField(18);
    private final JTextField txtCategoria = new JTextField(18);
    private final JButton btnActualizar = new JButton("Actualizar Producto");
    private final JLabel lblInfo = new JLabel();

    public MarcoProducto(Producto producto) {
        super("Gestión de producto");
        this.producto = producto;

        // Campos de texto con sus etiquetas
        JPanel panelCampos = new JPanel(new GridLayout(4, 2, 8, 8));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(12, 12, 6, 12));
        panelCampos.add(new JLabel("Nombre del producto:"));
        panelCampos.add(txtNombre);
        panelCampos.add(new JLabel("Precio (S/):"));
        panelCampos.add(txtPrecio);
        panelCampos.add(new JLabel("Cantidad en stock:"));
        panelCampos.add(txtStock);
        panelCampos.add(new JLabel("Categoría:"));
        panelCampos.add(txtCategoria);

        // Botón
        JPanel panelBoton = new JPanel(new FlowLayout());
        panelBoton.add(btnActualizar);

        // Etiqueta con la información del modelo
        JPanel panelInfo = new JPanel(new BorderLayout());
        panelInfo.setBorder(BorderFactory.createTitledBorder("Producto actualizado (modelo)"));
        panelInfo.add(lblInfo, BorderLayout.CENTER);

        add(panelCampos, BorderLayout.NORTH);
        add(panelBoton, BorderLayout.CENTER);
        add(panelInfo, BorderLayout.SOUTH);

        btnActualizar.addActionListener(new ManejadorActualizar());

        // Al iniciar, la vista muestra los datos que ya tiene el modelo
        txtNombre.setText(producto.getNombre());
        txtPrecio.setText(String.valueOf(producto.getPrecio()));
        txtStock.setText(String.valueOf(producto.getCantidadStock()));
        txtCategoria.setText(producto.getCategoria());
        mostrarProducto();
    }

    // Clase interna que maneja el clic del botón
    private class ManejadorActualizar implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent evento) {
            actualizarProducto();
        }
    }

    // Vista -> Modelo: valida los datos, actualiza el objeto Producto y refresca la etiqueta
    private void actualizarProducto() {
        String nombre = txtNombre.getText().trim();
        String categoria = txtCategoria.getText().trim();
        if (nombre.isEmpty() || categoria.isEmpty()) {
            mostrarError("Ingrese el nombre y la categoría del producto.");
            return;
        }

        double precio;
        try {
            precio = Double.parseDouble(txtPrecio.getText().trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            mostrarError("El precio debe ser un número (por ejemplo 12.50).");
            return;
        }
        if (precio < 0) {
            mostrarError("El precio no puede ser negativo.");
            return;
        }

        int stock;
        try {
            stock = Integer.parseInt(txtStock.getText().trim());
        } catch (NumberFormatException ex) {
            mostrarError("La cantidad en stock debe ser un número entero.");
            return;
        }
        if (stock < 0) {
            mostrarError("La cantidad en stock no puede ser negativa.");
            return;
        }

        producto.setNombre(nombre);
        producto.setPrecio(precio);
        producto.setCantidadStock(stock);
        producto.setCategoria(categoria);
        mostrarProducto();
    }

    // Modelo -> Vista: muestra los datos del producto de forma estructurada
    private void mostrarProducto() {
        lblInfo.setText("<html><div style='padding:4px'>"
                + "<b>Nombre:</b> " + producto.getNombre() + "<br>"
                + "<b>Precio:</b> S/ " + String.format(Locale.US, "%.2f", producto.getPrecio()) + "<br>"
                + "<b>Stock:</b> " + producto.getCantidadStock() + " unidades<br>"
                + "<b>Categoría:</b> " + producto.getCategoria()
                + "</div></html>");
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Datos no válidos", JOptionPane.ERROR_MESSAGE);
    }
}
