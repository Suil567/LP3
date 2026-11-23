package strategy;

// Contexto: un producto con la promoción que se le aplica (se puede cambiar en cualquier momento)
public class ProductoPromo {

    private final String nombre;
    private final double precio;
    private Promocion promocion;

    public ProductoPromo(String nombre, double precio, Promocion promocion) {
        this.nombre = nombre;
        this.precio = precio;
        this.promocion = promocion;
    }

    public void setPromocion(Promocion promocion) {
        this.promocion = promocion;
    }

    public double precioFinal(int cantidad) {
        return promocion.calcularPrecioFinal(precio, cantidad);
    }

    public String resumen(int cantidad) {
        return String.format(java.util.Locale.US, "%-10s x%d  precio S/ %7.2f  promoción: %-20s total S/ %7.2f",
                nombre, cantidad, precio, promocion.getNombre(), precioFinal(cantidad));
    }
}
