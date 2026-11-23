package strategy;

// 15% de descuento si se compran 5 o más unidades
public class DescuentoPorCantidad implements Promocion {

    @Override
    public double calcularPrecioFinal(double precioUnitario, int cantidad) {
        double total = precioUnitario * cantidad;
        if (cantidad >= 5) {
            total = total * 0.85;
        }
        return total;
    }

    @Override
    public String getNombre() {
        return "15% desde 5 unidades";
    }
}
