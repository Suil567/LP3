package tienda;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// PATRÓN OBSERVER (Subject) y contexto del PATRÓN STRATEGY
public class Carrito {

    private final List<Producto> productos = new ArrayList<>();
    private final List<ObservadorCarrito> observadores = new ArrayList<>();
    private EstrategiaPromocion estrategia;

    public Carrito(EstrategiaPromocion estrategiaInicial) {
        this.estrategia = estrategiaInicial;
    }

    // ----- Observer -----
    public void suscribir(ObservadorCarrito observador) {
        observadores.add(observador);
    }

    public void desuscribir(ObservadorCarrito observador) {
        observadores.remove(observador);
    }

    private void notificar(String evento) {
        for (ObservadorCarrito observador : observadores) {
            observador.carritoActualizado(this, evento);
        }
    }

    // ----- Operaciones sobre el carrito -----
    public void agregar(Producto producto) {
        productos.add(producto);
        notificar("Se agregó " + producto.getNombre());
    }

    public void insertar(int posicion, Producto producto) {
        productos.add(posicion, producto);
        notificar("Se restauró " + producto.getNombre());
    }

    public Producto quitar(int posicion) {
        Producto quitado = productos.remove(posicion);
        notificar("Se quitó " + quitado.getNombre());
        return quitado;
    }

    public int ultimaPosicion() {
        return productos.size() - 1;
    }

    // ----- Strategy -----
    public void setEstrategia(EstrategiaPromocion estrategia) {
        this.estrategia = estrategia;
        notificar("Promoción: " + estrategia.getNombre());
    }

    public EstrategiaPromocion getEstrategia() {
        return estrategia;
    }

    public List<Producto> getProductos() {
        return Collections.unmodifiableList(productos);
    }

    public double getSubtotal() {
        double suma = 0;
        for (Producto p : productos) {
            suma += p.getPrecio();
        }
        return suma;
    }

    public double getDescuento() {
        return estrategia.calcularDescuento(productos);
    }

    public double getTotal() {
        return getSubtotal() - getDescuento();
    }
}
