package estrategia;

import java.util.Locale;
import excepciones.DatoInvalidoException;

// PATRÓN STRATEGY: descuento personalizable. El usuario elige (en tiempo de ejecución):
//   - si el descuento es un PORCENTAJE o un MONTO fijo,
//   - el valor del descuento,
//   - y para cuántas personas se aplica.
// Regla (supuesto del grupo, se puede cambiar aquí): el descuento se aplica POR PERSONA
// y nunca puede superar el subtotal (el total no queda negativo).
public class OtrosDescuentos implements EstrategiaDescuento {
    public static final int MAX_PERSONAS = 100;

    private final boolean esPorcentaje;
    private final double valor;
    private final int personas;

    // Aquí se validan los datos: si algo está mal, lanza DatoInvalidoException.
    public OtrosDescuentos(boolean esPorcentaje, double valor, int personas) {
        if (Double.isNaN(valor) || Double.isInfinite(valor)) {
            throw new DatoInvalidoException("El descuento debe ser un número válido");
        }
        if (valor < 0) {
            throw new DatoInvalidoException("El descuento no puede ser negativo");
        }
        if (esPorcentaje && valor > 100) {
            throw new DatoInvalidoException("El porcentaje no puede ser mayor que 100");
        }
        if (personas < 1 || personas > MAX_PERSONAS) {
            throw new DatoInvalidoException("La cantidad de personas debe estar entre 1 y " + MAX_PERSONAS);
        }
        this.esPorcentaje = esPorcentaje;
        this.valor = valor;
        this.personas = personas;
    }

    public double calcularDescuento(double subtotal) {
        double porPersona = esPorcentaje ? subtotal * valor / 100 : valor;
        double total = porPersona * personas;
        return Math.min(total, subtotal); // nunca más que el subtotal
    }

    public String getNombre() {
        String tipo = esPorcentaje
                ? String.format(Locale.US, "%.2f%%", valor)
                : String.format(Locale.US, "monto %.2f", valor);
        return "Otros descuentos (" + tipo + " x " + personas + " persona(s))";
    }

    @Override
    public String toString() { return getNombre(); }
}
