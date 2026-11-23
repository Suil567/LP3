package tienda;

public class ComandoCambiarPromocion implements Comando {

    private final Carrito carrito;
    private final EstrategiaPromocion nueva;
    private EstrategiaPromocion anterior;

    public ComandoCambiarPromocion(Carrito carrito, EstrategiaPromocion nueva) {
        this.carrito = carrito;
        this.nueva = nueva;
    }

    @Override
    public void ejecutar() {
        anterior = carrito.getEstrategia();
        carrito.setEstrategia(nueva);
    }

    @Override
    public void deshacer() {
        carrito.setEstrategia(anterior);
    }

    @Override
    public String getDescripcion() {
        return "Cambiar promoción";
    }
}
