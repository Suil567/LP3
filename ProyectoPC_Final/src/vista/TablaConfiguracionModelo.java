package vista;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import controlador.ControladorPC;
import modelo.Componente;
import observer.Observador;

// TableModel de los componentes de la configuración actual. También es Observador.
@SuppressWarnings("serial")
public class TablaConfiguracionModelo extends AbstractTableModel implements Observador {
    private static final String[] COLUMNAS = {"Tipo", "Nombre", "Precio", "Consumo (W)"};

    private final ControladorPC controlador;
    private List<Componente> filas;

    public TablaConfiguracionModelo(ControladorPC controlador) {
        this.controlador = controlador;
        this.filas = controlador.getComponentesConfiguracion();
    }

    public Componente getComponente(int fila) { return filas.get(fila); }

    @Override
    public void actualizar() {
        filas = controlador.getComponentesConfiguracion();
        fireTableDataChanged();
    }

    @Override public int getRowCount() { return filas.size(); }
    @Override public int getColumnCount() { return COLUMNAS.length; }
    @Override public String getColumnName(int columna) { return COLUMNAS[columna]; }

    @Override
    public Class<?> getColumnClass(int columna) {
        if (columna == 2) return Double.class;
        if (columna == 3) return Integer.class;
        return String.class;
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Componente c = filas.get(fila);
        switch (columna) {
            case 0: return c.getTipo().toString();
            case 1: return c.getNombre();
            case 2: return c.getPrecio();
            default: return c.getConsumoW();
        }
    }
}
