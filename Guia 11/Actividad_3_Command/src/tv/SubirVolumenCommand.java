package tv;

// Comando concreto: encapsula la operación subirVolumen() del televisor
public class SubirVolumenCommand implements Comando {

    private final Televisor televisor;

    public SubirVolumenCommand(Televisor televisor) {
        this.televisor = televisor;
    }

    @Override
    public void ejecutar() {
        televisor.subirVolumen();
    }
}
