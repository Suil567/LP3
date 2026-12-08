package vista;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import controlador.ControladorPC;
import modelo.Componente;
import observer.Observador;

// TableModel PROPIO de la tabla del catálogo. La JTable le pregunta a este modelo qué mostrar.
// También es un Observador: cuando el catálogo cambia, se vuelve a cargar solo.
@SuppressWarnings("serial")
public class TablaCatalogoModelo extends AbstractTableModel implements Observador {
    private static final String[] COLUMNAS = {"Nombre", "Tipo", "Precio", "Consumo (W)", "Socket", "Potencia (W)"};

    private final ControladorPC controlador;
    private String filtro = "";
    private List<Componente> filas;

    public TablaCatalogoModelo(ControladorPC controlador) {
        this.controlador = controlador;
        this.filas = controlador.buscarComponentes(filtro);
    }

    public void setFiltro(String texto) {
        this.filtro = texto;
        actualizar();
    }

    public Componente getComponente(int fila) { return filas.get(fila); }

    // Observer: el catálogo cambió, volvemos a pedir los datos
    @Override
    public void actualizar() {
        filas = controlador.buscarComponentes(filtro);
        fireTableDataChanged();
    }

    @Override public int getRowCount() { return filas.size(); }
    @Override public int getColumnCount() { return COLUMNAS.length; }
    @Override public String getColumnName(int columna) { return COLUMNAS[columna]; }

    // Decir el tipo de cada columna permite que el ordenamiento de números sea correcto
    @Override
    public Class<?> getColumnClass(int columna) {
        if (columna == 2) return Double.class;
        if (columna == 3 || columna == 5) return Integer.class;
        return String.class;
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Componente c = filas.get(fila);
        switch (columna) {
            case 0: return c.getNombre();
            case 1: return c.getTipo().toString();
            case 2: return c.getPrecio();
            case 3: return c.getConsumoW();
            case 4: return c.getSocket();
            default: return c.getPotenciaW();
        }
    }
}
