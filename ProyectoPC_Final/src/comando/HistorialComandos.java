package comando;

import java.util.ArrayDeque;
import java.util.Deque;

// Dos pilas: lo hecho (para deshacer) y lo deshecho (para rehacer).
public class HistorialComandos {
    private Deque<Comando> hechos = new ArrayDeque<>();
    private Deque<Comando> deshechos = new ArrayDeque<>();

    public void ejecutar(Comando c) {
        c.ejecutar();
        hechos.push(c);
        deshechos.clear(); // una acción nueva borra el "rehacer"
    }

    public void deshacer() {
        if (!hechos.isEmpty()) {
            Comando c = hechos.pop();
            c.deshacer();
            deshechos.push(c);
        }
    }

    public void rehacer() {
        if (!deshechos.isEmpty()) {
            Comando c = deshechos.pop();
            c.ejecutar();
            hechos.push(c);
        }
    }

    // Sirven para activar/desactivar los botones o ítems del menú.
    public boolean puedeDeshacer() { return !hechos.isEmpty(); }
    public boolean puedeRehacer() { return !deshechos.isEmpty(); }
}
