package descuentos;

import java.util.List;

// Interfaz Strategy: cada estrategia calcula cuánto se descuenta del carrito
public interface EstrategiaDescuento {

    double calcularDescuento(List<Producto> carrito);

    String getNombre();
}
