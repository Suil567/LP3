package strategy;

// 2x1: por cada dos unidades se paga solo una
public class DosPorUno implements Promocion {

    @Override
    public double calcularPrecioFinal(double precioUnitario, int cantidad) {
        int unidadesPagadas = cantidad / 2 + cantidad % 2;
        return precioUnitario * unidadesPagadas;
    }

    @Override
    public String getNombre() {
        return "2x1";
    }
}
