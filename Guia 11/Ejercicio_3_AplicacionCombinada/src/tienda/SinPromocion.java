package tienda;

import java.util.List;

public class SinPromocion implements EstrategiaPromocion {

    @Override
    public double calcularDescuento(List<Producto> productos) {
        return 0;
    }

    @Override
    public String getNombre() {
        return "Sin promoción";
    }

    @Override
    public String toString() {
        return getNombre();
    }
}
