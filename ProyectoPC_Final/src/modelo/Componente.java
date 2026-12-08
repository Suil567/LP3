package modelo;

import excepciones.DatoInvalidoException;

// Una pieza de hardware del catálogo.
public class Componente {
    private String nombre;
    private final TipoComponente tipo; // el tipo no cambia una vez creado
    private double precio;
    private int consumoW;   // vatios que gasta (la fuente pone 0)
    private String socket;  // solo procesador y placa (ej. "AM5"); en los demás va ""
    private int potenciaW;  // solo la fuente: vatios que entrega; en los demás 0

    public Componente(String nombre, TipoComponente tipo, double precio,
                      int consumoW, String socket, int potenciaW) {
        if (tipo == null) {
            throw new DatoInvalidoException("Debes elegir el tipo de componente");
        }
        this.tipo = tipo;
        guardarDatos(nombre, precio, consumoW, socket, potenciaW);
    }

    // Para "modificar información de los componentes".
    public void modificar(String nombre, double precio, int consumoW, String socket, int potenciaW) {
        guardarDatos(nombre, precio, consumoW, socket, potenciaW);
    }

    // Primero revisa TODO y solo si está bien guarda los datos (si falla, no cambia nada).
    private void guardarDatos(String nombre, double precio, int consumoW, String socket, int potenciaW) {
        String nombreLimpio = Validacion.textoSeguro("El nombre", nombre);
        String socketLimpio = (socket == null) ? "" : socket.trim();

        if (Double.isNaN(precio) || Double.isInfinite(precio) || precio <= 0) {
            throw new DatoInvalidoException("El precio debe ser mayor que 0");
        }
        if (consumoW < 0) {
            throw new DatoInvalidoException("El consumo no puede ser negativo");
        }
        if (potenciaW < 0) {
            throw new DatoInvalidoException("La potencia no puede ser negativa");
        }
        if (socketLimpio.contains(";") || socketLimpio.contains("|")) {
            throw new DatoInvalidoException("El socket no puede contener los caracteres ; ni |");
        }
        if ((tipo == TipoComponente.PROCESADOR || tipo == TipoComponente.PLACA_MADRE) && socketLimpio.isEmpty()) {
            throw new DatoInvalidoException("El procesador y la placa madre necesitan un socket (ej. AM5)");
        }
        if (tipo == TipoComponente.FUENTE && potenciaW <= 0) {
            throw new DatoInvalidoException("La fuente necesita una potencia mayor que 0");
        }

        this.nombre = nombreLimpio;
        this.precio = precio;
        this.consumoW = consumoW;
        this.socket = socketLimpio;
        this.potenciaW = potenciaW;
    }

    public String getNombre() { return nombre; }
    public TipoComponente getTipo() { return tipo; }
    public double getPrecio() { return precio; }
    public int getConsumoW() { return consumoW; }
    public String getSocket() { return socket; }
    public int getPotenciaW() { return potenciaW; }

    @Override
    public String toString() { return nombre; }
}
