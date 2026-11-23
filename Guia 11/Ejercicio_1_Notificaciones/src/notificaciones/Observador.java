package notificaciones;

// Interfaz Observer: todo el que quiera recibir notificaciones la implementa
public interface Observador {
    void actualizar(Notificacion notificacion);
}
