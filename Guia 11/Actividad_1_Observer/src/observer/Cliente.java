package observer;

// Observador: un cliente que recibe las notificaciones de la tienda
public class Cliente implements Observer {

    private final String nombre;
    private int recibidas = 0;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void update(String message) {
        recibidas++;
        System.out.println("  -> " + nombre + " (notificación " + recibidas + "): " + message);
    }

    public String getNombre() {
        return nombre;
    }
}
