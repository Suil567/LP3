package tv;

// Receptor: el televisor, que realiza el trabajo real
public class Televisor {

    public static final int VOLUMEN_MAXIMO = 20;
    public static final int CANAL_MAXIMO = 20;

    private boolean encendido = false;
    private int volumen = 8;
    private int canal = 1;
    private String mensaje = "Televisor apagado";

    public void alternarEncendido() {
        encendido = !encendido;
        mensaje = encendido ? "Televisor encendido" : "Televisor apagado";
    }

    public void subirVolumen() {
        if (!encendido) {
            mensaje = "Primero encienda el televisor";
        } else if (volumen < VOLUMEN_MAXIMO) {
            volumen++;
            mensaje = "Volumen: " + volumen;
        } else {
            mensaje = "Volumen máximo";
        }
    }

    public void bajarVolumen() {
        if (!encendido) {
            mensaje = "Primero encienda el televisor";
        } else if (volumen > 0) {
            volumen--;
            mensaje = "Volumen: " + volumen;
        } else {
            mensaje = "Volumen en cero";
        }
    }

    public void canalSiguiente() {
        if (!encendido) {
            mensaje = "Primero encienda el televisor";
        } else {
            canal = (canal % CANAL_MAXIMO) + 1;
            mensaje = "Canal: " + canal;
        }
    }

    public void canalAnterior() {
        if (!encendido) {
            mensaje = "Primero encienda el televisor";
        } else {
            canal = (canal == 1) ? CANAL_MAXIMO : canal - 1;
            mensaje = "Canal: " + canal;
        }
    }

    public boolean isEncendido() {
        return encendido;
    }

    public int getVolumen() {
        return volumen;
    }

    public int getCanal() {
        return canal;
    }

    public String getMensaje() {
        return mensaje;
    }
}
