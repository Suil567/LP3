package vista;

import java.util.Locale;

// Pequeña ayuda para mostrar números siempre con punto y 2 decimales.
@SuppressWarnings("serial")
public class Formato {
    public static String dinero(double valor) {
        return String.format(Locale.US, "%.2f", valor);
    }
}
