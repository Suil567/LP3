package descuentos;

import java.util.List;

public class SinDescuento implements EstrategiaDescuento {

    @Override
    public double calcularDescuento(List<Producto> carrito) {
        return 0;
    }

    @Override
    public String getNombre() {
        return "Sin descuento";
    }
}
