package strategy;

// 3. Contexto que usa la estrategia
public class PriceCalculator {

    private DiscountStrategy discountStrategy;

    // Permite cambiar la estrategia en tiempo de ejecución
    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double calculatePrice(double price) {
        return discountStrategy.applyDiscount(price);
    }
}
