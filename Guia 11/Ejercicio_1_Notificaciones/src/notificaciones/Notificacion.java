package notificaciones;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

// Mensaje que se envía a los usuarios suscritos
public class Notificacion {

    private final String tipo;
    private final String titulo;
    private final String mensaje;
    private final String hora;

    public Notificacion(String tipo, String titulo, String mensaje) {
        this.tipo = tipo;
        this.titulo = titulo;
        this.mensaje = mensaje;
        this.hora = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }

    public String getTipo() {
        return tipo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getHora() {
        return hora;
    }

    @Override
    public String toString() {
        return "[" + hora + "] " + tipo + ": " + titulo + "\n    " + mensaje;
    }
}
