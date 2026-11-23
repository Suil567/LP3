package notificaciones;

import java.util.ArrayList;
import java.util.List;

// Sujeto (Subject): mantiene la lista de suscriptores y les envía cada notificación
public class CentroNotificaciones {

    private final List<Observador> suscriptores = new ArrayList<>();

    public void suscribir(Observador observador) {
        if (!suscriptores.contains(observador)) {
            suscriptores.add(observador);
        }
    }

    public void desuscribir(Observador observador) {
        suscriptores.remove(observador);
    }

    public boolean estaSuscrito(Observador observador) {
        return suscriptores.contains(observador);
    }

    public int cantidadSuscriptores() {
        return suscriptores.size();
    }

    public void publicar(Notificacion notificacion) {
        for (Observador observador : suscriptores) {
            observador.actualizar(notificacion);
        }
    }
}
