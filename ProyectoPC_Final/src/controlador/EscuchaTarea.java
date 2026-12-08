package controlador;

// Así el controlador le avisa a la vista cómo va una tarea lenta (guardar, cargar, exportar).
// Los tres métodos se ejecutan en el hilo de la interfaz (EDT), por lo que la vista puede
// actualizar sus componentes directamente.
public interface EscuchaTarea {
    void alAvanzar(int porcentaje);   // 0 a 100 (para la barra de progreso)
    void alMensaje(String texto);     // texto de estado, ej. "Guardando datos..."
    void alTerminar(String error);    // error == null significa que salió bien
}
