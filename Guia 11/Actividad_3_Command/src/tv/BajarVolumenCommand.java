package tv;

// Comando concreto: encapsula la operación bajarVolumen() del televisor
public class BajarVolumenCommand implements Comando {

    private final Televisor televisor;

    public BajarVolumenCommand(Televisor televisor) {
        this.televisor = televisor;
    }

    @Override
    public void ejecutar() {
        televisor.bajarVolumen();
    }
}
