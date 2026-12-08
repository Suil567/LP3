package modelo;

import java.util.ArrayList;
import java.util.List;
import excepciones.DatoInvalidoException;
import observer.Sujeto;

// Una PC armada: un usuario + varios componentes.
// Solo tiene reglas del negocio. El Observer vive en el paquete "observer":
// aquí solo llamamos a avisar() cuando algo cambia.
public class Configuracion extends Sujeto {
    private final String nombre;
    private final Usuario usuario;
    private final List<Componente> componentes = new ArrayList<>();

    public Configuracion(String nombre, Usuario usuario) {
        this.nombre = Validacion.textoSeguro("El nombre de la configuración", nombre);
        if (usuario == null) {
            throw new DatoInvalidoException("La configuración necesita un usuario");
        }
        this.usuario = usuario;
    }

    public void agregar(Componente c) {
        componentes.add(c);
        avisar();
    }

    public void quitar(Componente c) {
        if (componentes.remove(c)) {
            avisar();
        }
    }

    public double calcularSubtotal() {
        double suma = 0;
        for (Componente c : componentes) {
            suma += c.getPrecio();
        }
        return suma;
    }

    public int calcularConsumo() {
        int suma = 0;
        for (Componente c : componentes) {
            suma += c.getConsumoW();
        }
        return suma;
    }

    // Devuelve la lista de problemas encontrados. Lista vacía = todo compatible.
    public List<String> verificarCompatibilidad() {
        List<String> problemas = new ArrayList<>();
        String socketCpu = null;
        String socketPlaca = null;
        int potenciaFuente = 0;

        for (Componente c : componentes) {
            if (c.getTipo() == TipoComponente.PROCESADOR) socketCpu = c.getSocket();
            if (c.getTipo() == TipoComponente.PLACA_MADRE) socketPlaca = c.getSocket();
            if (c.getTipo() == TipoComponente.FUENTE) potenciaFuente = c.getPotenciaW();
        }

        // Regla 1: el procesador y la placa deben tener el mismo socket.
        if (socketCpu != null && socketPlaca != null && !socketCpu.equals(socketPlaca)) {
            problemas.add("El procesador (" + socketCpu + ") no encaja en la placa (" + socketPlaca + ")");
        }
        // Regla 2: la fuente debe aguantar el consumo total.
        if (potenciaFuente > 0 && calcularConsumo() > potenciaFuente) {
            problemas.add("La fuente (" + potenciaFuente + " W) es insuficiente para " + calcularConsumo() + " W");
        }
        return problemas;
    }

    public String getNombre() { return nombre; }
    public Usuario getUsuario() { return usuario; }
    public List<Componente> getComponentes() { return new ArrayList<>(componentes); }

    @Override
    public String toString() { return nombre + " (" + usuario.getNombre() + ")"; } // para el JComboBox
}
