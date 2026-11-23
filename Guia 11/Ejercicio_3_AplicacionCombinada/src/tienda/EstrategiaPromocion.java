package tienda;

import java.util.List;

// PATRÓN STRATEGY: interfaz común de las promociones
public interface EstrategiaPromocion {

    double calcularDescuento(List<Producto> productos);

    String getNombre();
}
