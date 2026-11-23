package tienda;

import java.util.List;

// 10% de descuento sobre el subtotal
public class DiezPorCiento implements EstrategiaPromocion {

    @Override
    public double calcularDescuento(List<Producto> productos) {
        double subtotal = 0;
        for (Producto p : productos) {
            subtotal += p.getPrecio();
        }
        return subtotal * 0.10;
    }

    @Override
    public String getNombre() {
        return "10% de descuento";
    }

    @Override
    public String toString() {
        return getNombre();
    }
}
