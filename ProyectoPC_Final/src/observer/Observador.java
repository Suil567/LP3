package observer;

// PATRÓN OBSERVER: cualquiera que quiera enterarse de cambios (una tabla, un panel...)
// implementa esta interfaz. El modelo solo conoce esto, nunca una ventana concreta.
public interface Observador {
    void actualizar();
}
