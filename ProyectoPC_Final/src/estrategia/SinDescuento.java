package estrategia;

public class SinDescuento implements EstrategiaDescuento {
    public double calcularDescuento(double subtotal) { return 0; }
    public String getNombre() { return "Sin descuento"; }
    @Override
    public String toString() { return getNombre(); }
}
