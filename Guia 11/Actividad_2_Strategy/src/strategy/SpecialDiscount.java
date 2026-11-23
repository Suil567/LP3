package strategy;

public class SpecialDiscount implements DiscountStrategy {

    @Override
    public double applyDiscount(double price) {
        return price * 0.8; // 20% de descuento.
    }
}
