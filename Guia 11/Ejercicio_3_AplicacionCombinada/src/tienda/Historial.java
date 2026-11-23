package tienda;

import java.util.ArrayDeque;
import java.util.Deque;

// Invocador del PATRÓN COMMAND: ejecuta comandos y guarda el historial para deshacer y rehacer
public class Historial {

    private final Deque<Comando> pilaDeshacer = new ArrayDeque<>();
    private final Deque<Comando> pilaRehacer = new ArrayDeque<>();

    public void ejecutar(Comando comando) {
        comando.ejecutar();
        pilaDeshacer.push(comando);
        pilaRehacer.clear(); // una acción nueva borra lo que se podía rehacer
    }

    public void deshacer() {
        if (!pilaDeshacer.isEmpty()) {
            Comando comando = pilaDeshacer.pop();
            comando.deshacer();
            pilaRehacer.push(comando);
        }
    }

    public void rehacer() {
        if (!pilaRehacer.isEmpty()) {
            Comando comando = pilaRehacer.pop();
            comando.ejecutar();
            pilaDeshacer.push(comando);
        }
    }

    public boolean puedeDeshacer() {
        return !pilaDeshacer.isEmpty();
    }

    public boolean puedeRehacer() {
        return !pilaRehacer.isEmpty();
    }
}
