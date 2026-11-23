package tv;

// Comando concreto: encapsula la operación canalAnterior() del televisor
public class CanalAnteriorCommand implements Comando {

    private final Televisor televisor;

    public CanalAnteriorCommand(Televisor televisor) {
        this.televisor = televisor;
    }

    @Override
    public void ejecutar() {
        televisor.canalAnterior();
    }
}
