package observer;

// Sujeto del sistema de notificaciones: una tienda que avisa a sus clientes suscritos
public class TiendaOnline extends Subject {

    private final String nombre;

    public TiendaOnline(String nombre) {
        this.nombre = nombre;
    }

    public void lanzarPromocion(String producto, int descuento) {
        notifyObservers("[" + nombre + "] Promoción: " + producto + " con " + descuento + "% de descuento");
    }

    public void reponerStock(String producto) {
        notifyObservers("[" + nombre + "] " + producto + " volvió a estar en stock");
    }

    public void actualizarProducto(String producto, String version) {
        notifyObservers("[" + nombre + "] Actualización: " + producto + " ahora es la versión " + version);
    }
}
