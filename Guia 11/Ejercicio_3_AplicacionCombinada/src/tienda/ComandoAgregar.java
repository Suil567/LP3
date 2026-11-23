package tienda;

public class ComandoAgregar implements Comando {

    private final Carrito carrito;
    private final Producto producto;

    public ComandoAgregar(Carrito carrito, Producto producto) {
        this.carrito = carrito;
        this.producto = producto;
    }

    @Override
    public void ejecutar() {
        carrito.agregar(producto);
    }

    @Override
    public void deshacer() {
        carrito.quitar(carrito.ultimaPosicion());
    }

    @Override
    public String getDescripcion() {
        return "Agregar " + producto.getNombre();
    }
}
