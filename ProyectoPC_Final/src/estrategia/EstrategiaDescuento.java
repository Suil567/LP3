package estrategia;

// Todas las formas de descontar cumplen este "contrato".
public interface EstrategiaDescuento {
    double calcularDescuento(double subtotal); // cuánto se descuenta
    String getNombre();                        // para mostrar en un JComboBox
}
