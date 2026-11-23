package strategy;

public class TenPercentDiscount implements DiscountStrategy {

    @Override
    public double applyDiscount(double price) {
        return price * 0.9; // 10% de descuento.
    }
}
