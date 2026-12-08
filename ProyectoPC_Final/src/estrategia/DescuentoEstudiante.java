package estrategia;

public class DescuentoEstudiante implements EstrategiaDescuento {
    public double calcularDescuento(double subtotal) { return subtotal * 0.10; } // 10 %
    public String getNombre() { return "Descuento estudiante (10%)"; }
    @Override
    public String toString() { return getNombre(); }
}
