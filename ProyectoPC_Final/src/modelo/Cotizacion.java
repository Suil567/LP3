package modelo;

import java.util.List;
import java.util.Locale;
import estrategia.EstrategiaDescuento;

// Presupuesto de una configuración. El descuento depende de la estrategia elegida (Strategy).
public class Cotizacion {
    private final Configuracion configuracion;
    private EstrategiaDescuento estrategia;

    public Cotizacion(Configuracion configuracion, EstrategiaDescuento estrategia) {
        this.configuracion = configuracion;
        this.estrategia = estrategia;
    }

    // Se puede cambiar mientras el programa corre.
    public void setEstrategia(EstrategiaDescuento estrategia) { this.estrategia = estrategia; }

    public double getSubtotal() { return configuracion.calcularSubtotal(); }

    public double getDescuento() { return estrategia.calcularDescuento(getSubtotal()); }

    public double getTotal() { return getSubtotal() - getDescuento(); }

    public String getNombreEstrategia() { return estrategia.getNombre(); }

    // Texto de la cotización (se muestra en pantalla y se puede exportar a un archivo).
    public String generarResumen() {
        StringBuilder sb = new StringBuilder();
        sb.append("COTIZACIÓN DE PC\n");
        sb.append("Configuración: ").append(configuracion.getNombre()).append("\n");
        sb.append("Usuario: ").append(configuracion.getUsuario().getNombre()).append("\n");
        sb.append("----------------------------------------\n");
        for (Componente c : configuracion.getComponentes()) {
            sb.append(String.format(Locale.US, "- %s (%s): %.2f%n", c.getNombre(), c.getTipo(), c.getPrecio()));
        }
        sb.append("----------------------------------------\n");
        sb.append(String.format(Locale.US, "Subtotal: %.2f%n", getSubtotal()));
        sb.append(String.format(Locale.US, "Descuento (%s): %.2f%n", getNombreEstrategia(), getDescuento()));
        sb.append(String.format(Locale.US, "TOTAL: %.2f%n", getTotal()));
        sb.append("Consumo estimado: ").append(configuracion.calcularConsumo()).append(" W\n");
        List<String> problemas = configuracion.verificarCompatibilidad();
        if (problemas.isEmpty()) {
            sb.append("Compatibilidad: todo compatible\n");
        } else {
            sb.append("Compatibilidad: HAY PROBLEMAS\n");
            for (String p : problemas) {
                sb.append("  * ").append(p).append("\n");
            }
        }
        return sb.toString();
    }
}
