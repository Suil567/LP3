package descuentos;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// 30% de descuento por cada par de productos iguales
public class DescuentoPorcentual implements EstrategiaDescuento {

    @Override
    public double calcularDescuento(List<Producto> carrito) {
        // Se cuenta cuántas unidades hay de cada producto (iguales = mismo nombre)
        Map<String, Integer> cantidades = new LinkedHashMap<>();
        Map<String, Double> precios = new LinkedHashMap<>();
        for (Producto p : carrito) {
            cantidades.merge(p.getNombre(), 1, Integer::sum);
            precios.put(p.getNombre(), p.getPrecio());
        }

        double descuento = 0;
        for (String nombre : cantidades.keySet()) {
            int pares = cantidades.get(nombre) / 2;
            descuento += pares * 2 * precios.get(nombre) * 0.30;
        }
        return descuento;
    }

    @Override
    public String getNombre() {
        return "Descuento porcentual (2 iguales: 30%)";
    }
}
