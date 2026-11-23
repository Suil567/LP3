package strategy;

public class SinPromocion implements Promocion {

    @Override
    public double calcularPrecioFinal(double precioUnitario, int cantidad) {
        return precioUnitario * cantidad;
    }

    @Override
    public String getNombre() {
        return "Sin promoción";
    }
}
