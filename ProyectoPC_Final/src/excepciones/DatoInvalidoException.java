package excepciones;

// Nuestro error propio. Al ser RuntimeException no obliga a poner try/catch en todos lados.
@SuppressWarnings("serial")
public class DatoInvalidoException extends RuntimeException {
    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
