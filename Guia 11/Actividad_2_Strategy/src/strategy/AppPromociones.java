package strategy;

// Sistema de cálculo con diferentes estrategias de promociones de productos
public class AppPromociones {

    public static void main(String[] args) {
        ProductoPromo polo = new ProductoPromo("Polo", 40.0, new DosPorUno());
        ProductoPromo gorra = new ProductoPromo("Gorra", 25.0, new DescuentoPorCantidad());
        ProductoPromo mochila = new ProductoPromo("Mochila", 120.0, new CuponFijo());
        ProductoPromo botella = new ProductoPromo("Botella", 15.0, new SinPromocion());

        System.out.println("Carrito inicial:");
        System.out.println(polo.resumen(3));
        System.out.println(gorra.resumen(6));
        System.out.println(mochila.resumen(1));
        System.out.println(botella.resumen(2));

        // La estrategia se cambia en tiempo de ejecución
        System.out.println("\nSe cambian las promociones en tiempo de ejecución:");
        polo.setPromocion(new SinPromocion());
        gorra.setPromocion(new DosPorUno());
        System.out.println(polo.resumen(3));
        System.out.println(gorra.resumen(6));
    }
}
