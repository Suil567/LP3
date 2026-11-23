package tienda;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Desde 3 productos: 50% de descuento sobre el más barato (uno por cada grupo de 3)
public class TresOMasMitad implements EstrategiaPromocion {

    @Override
    public double calcularDescuento(List<Producto> productos) {
        int grupos = productos.size() / 3;
        List<Double> precios = new ArrayList<>();
        for (Producto p : productos) {
            precios.add(p.getPrecio());
        }
        Collections.sort(precios);

        double descuento = 0;
        for (int i = 0; i < grupos; i++) {
            descuento += precios.get(i) * 0.50;
        }
        return descuento;
    }

    @Override
    public String getNombre() {
        return "Desde 3 productos: 50% al más barato";
    }

    @Override
    public String toString() {
        return getNombre();
    }
}
