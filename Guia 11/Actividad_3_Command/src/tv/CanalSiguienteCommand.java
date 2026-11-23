package tv;

// Comando concreto: encapsula la operación canalSiguiente() del televisor
public class CanalSiguienteCommand implements Comando {

    private final Televisor televisor;

    public CanalSiguienteCommand(Televisor televisor) {
        this.televisor = televisor;
    }

    @Override
    public void ejecutar() {
        televisor.canalSiguiente();
    }
}
