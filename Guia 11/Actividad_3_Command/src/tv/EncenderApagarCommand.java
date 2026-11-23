package tv;

// Comando concreto: encapsula la operación alternarEncendido() del televisor
public class EncenderApagarCommand implements Comando {

    private final Televisor televisor;

    public EncenderApagarCommand(Televisor televisor) {
        this.televisor = televisor;
    }

    @Override
    public void ejecutar() {
        televisor.alternarEncendido();
    }
}
