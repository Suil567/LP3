package tienda;

public class ComandoQuitar implements Comando {

    private final Carrito carrito;
    private final int posicion;
    private Producto quitado;

    public ComandoQuitar(Carrito carrito, int posicion) {
        this.carrito = carrito;
        this.posicion = posicion;
    }

    @Override
    public void ejecutar() {
        quitado = carrito.quitar(posicion);
    }

    @Override
    public void deshacer() {
        carrito.insertar(posicion, quitado);
    }

    @Override
    public String getDescripcion() {
        return "Quitar producto";
    }
}
