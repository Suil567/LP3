package tv;

// Invocador: guarda un comando por botón y lo ejecuta al presionar, sin conocer los detalles
public class ControlRemoto {

    private final Comando[] botones = new Comando[5];

    public void asignar(int posicion, Comando comando) {
        botones[posicion] = comando;
    }

    public void presionar(int posicion) {
        if (botones[posicion] != null) {
            botones[posicion].ejecutar();
        }
    }
}
