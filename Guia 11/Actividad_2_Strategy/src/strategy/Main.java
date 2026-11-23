package strategy;

// Ejemplo de la guía
public class Main {

    public static void main(String[] args) {
        PriceCalculator calculator = new PriceCalculator();

        // Estrategia: Sin descuento
        calculator.setDiscountStrategy(new NoDiscount());
        System.out.println("Precio sin descuento: " + calculator.calculatePrice(100.0));

        // Estrategia: 10% de descuento
        calculator.setDiscountStrategy(new TenPercentDiscount());
        System.out.println("Precio con 10% de descuento: " + calculator.calculatePrice(100.0));

        // Estrategia: Descuento especial
        calculator.setDiscountStrategy(new SpecialDiscount());
        System.out.println("Precio con descuento especial: " + calculator.calculatePrice(100.0));
    }
}
