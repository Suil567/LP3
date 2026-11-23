package strategy;

// Cupón de S/ 10 de descuento sobre el total de la compra (nunca menor a 0)
public class CuponFijo implements Promocion {

    @Override
    public double calcularPrecioFinal(double precioUnitario, int cantidad) {
        return Math.max(0, precioUnitario * cantidad - 10);
    }

    @Override
    public String getNombre() {
        return "Cupón de S/ 10";
    }
}
