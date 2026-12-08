package observer;

import java.util.ArrayList;
import java.util.List;

// PATRÓN OBSERVER: clase base de lo que "avisa" (Catalogo y Configuracion heredan de aquí).
// Guarda la lista de observadores y sabe darlos de alta, de baja y avisarles.
public class Sujeto {
    private final List<Observador> observadores = new ArrayList<>();

    // Alta: el observador empieza a recibir avisos
    public void agregarObservador(Observador o) {
        if (o != null && !observadores.contains(o)) {
            observadores.add(o);
        }
    }

    // Baja: el observador deja de recibir avisos
    public void quitarObservador(Observador o) {
        observadores.remove(o);
    }

    // Avisa a todos. Recorremos una copia por si algún observador se da de baja mientras se avisa.
    protected void avisar() {
        for (Observador o : new ArrayList<>(observadores)) {
            o.actualizar();
        }
    }
}
