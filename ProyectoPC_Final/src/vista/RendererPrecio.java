package vista;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

// RENDERER personalizado: dibuja los precios alineados a la derecha, con 2 decimales,
// y resalta en rojo y negrita los componentes caros (1000 o más).
@SuppressWarnings("serial")
public class RendererPrecio extends DefaultTableCellRenderer {
    public RendererPrecio() {
        setHorizontalAlignment(SwingConstants.RIGHT);
    }

    @Override
    public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionada,
                                                   boolean foco, int fila, int columna) {
        super.getTableCellRendererComponent(tabla, valor, seleccionada, foco, fila, columna);
        if (valor instanceof Double) {
            double precio = (Double) valor;
            setText(Formato.dinero(precio));
            boolean caro = precio >= 1000;
            setFont(getFont().deriveFont(caro ? Font.BOLD : Font.PLAIN));
            if (!seleccionada) {
                setForeground(caro ? new Color(180, 0, 0) : tabla.getForeground());
            }
        }
        return this;
    }
}
