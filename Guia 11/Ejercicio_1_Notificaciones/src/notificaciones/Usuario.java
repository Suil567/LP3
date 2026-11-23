package notificaciones;

import java.util.ArrayList;
import java.util.List;

// Observador concreto: un usuario que guarda las notificaciones que recibe
public class Usuario implements Observador {

    private final String nombre;
    private final List<Notificacion> recibidas = new ArrayList<>();

    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(Notificacion notificacion) {
        recibidas.add(notificacion);
    }

    public String getNombre() {
        return nombre;
    }

    public List<Notificacion> getRecibidas() {
        return recibidas;
    }
}
