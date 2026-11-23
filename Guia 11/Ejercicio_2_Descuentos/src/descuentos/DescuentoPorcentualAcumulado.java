package descuentos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Desde 3 productos: 50% de descuento sobre el producto más barato (uno por cada grupo de 3)
public class DescuentoPorcentualAcumulado implements EstrategiaDescuento {

    @Override
    public double calcularDescuento(List<Producto> carrito) {
        int grupos = carrito.size() / 3;
        if (grupos == 0) {
            return 0;
        }
        List<Double> precios = new ArrayList<>();
        for (Producto p : carrito) {
            precios.add(p.getPrecio());
        }
        Collections.sort(precios); // de menor a mayor

        double descuento = 0;
        for (int i = 0; i < grupos; i++) {
            descuento += precios.get(i) * 0.50;
        }
        return descuento;
    }

    @Override
    public String getNombre() {
        return "Descuento porcentual acumulado (desde 3: 50% al más barato)";
    }
}
