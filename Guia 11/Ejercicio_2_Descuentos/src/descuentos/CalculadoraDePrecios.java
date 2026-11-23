package descuentos;

import java.util.List;

// Contexto: aplica la estrategia seleccionada (se puede cambiar en cualquier momento)
public class CalculadoraDePrecios {

    private EstrategiaDescuento estrategia = new SinDescuento();

    public void setEstrategia(EstrategiaDescuento estrategia) {
        this.estrategia = estrategia;
    }

    public double calcularSubtotal(List<Producto> carrito) {
        double subtotal = 0;
        for (Producto p : carrito) {
            subtotal += p.getPrecio();
        }
        return subtotal;
    }

    public double calcularDescuento(List<Producto> carrito) {
        return estrategia.calcularDescuento(carrito);
    }

    public double calcularTotal(List<Producto> carrito) {
        return calcularSubtotal(carrito) - calcularDescuento(carrito);
    }
}
