package tienda;

// PATRÓN OBSERVER: interfaz de los observadores del carrito
public interface ObservadorCarrito {
    void carritoActualizado(Carrito carrito, String evento);
}
