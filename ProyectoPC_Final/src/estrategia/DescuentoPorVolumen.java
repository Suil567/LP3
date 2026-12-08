package estrategia;

public class DescuentoPorVolumen implements EstrategiaDescuento {
    public double calcularDescuento(double subtotal) {
        if (subtotal > 3000) {
            return subtotal * 0.05; // 5 % si la compra es grande
        }
        return 0;
    }
    public String getNombre() { return "Descuento por volumen (5% desde 3000)"; }
    @Override
    public String toString() { return getNombre(); }
}
