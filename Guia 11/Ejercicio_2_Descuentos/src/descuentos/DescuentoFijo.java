package descuentos;

import java.util.List;

// Descuento fijo del 10% sobre el subtotal
public class DescuentoFijo implements EstrategiaDescuento {

    @Override
    public double calcularDescuento(List<Producto> carrito) {
        double subtotal = 0;
        for (Producto p : carrito) {
            subtotal += p.getPrecio();
        }
        return subtotal * 0.10;
    }

    @Override
    public String getNombre() {
        return "Descuento fijo (10%)";
    }
}
